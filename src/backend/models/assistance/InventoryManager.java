package backend.models.assistance;

import backend.utility.FileHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Manager for inventory operations.
 * Handles inventory updates when prescriptions are dispensed.
 */
public class InventoryManager {

    private static final String FILE_PATH = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";

    /**
     * Decrements inventory quantities for the given items.
     * Backwards-compatible method: matches by item name only.
     * @param items List of item names
     * @param quantities List of quantities to decrement (corresponds to items)
     * @return true if all updates successful, false if any failures
     */
    public static boolean decrementInventory(List<String> items, List<String> quantities) {
        // Delegate to new overload without category matching
        return decrementInventory(items, quantities, null);
    }

    /**
     * Decrements inventory quantities for the given items, optionally matching by category when provided.
     * If categories list is provided and has a non-empty value at index j, the match requires BOTH item name and category to match.
     * If category is missing/empty for an item, match falls back to item name only.
     * Performs a pre-check to ensure all requested decrements are possible; if any item is missing or stock is insufficient,
     * no changes are written and the method returns false.
     * @param items List of item names
     * @param quantities List of quantities to decrement (corresponds to items)
     * @param categories Optional list of categories corresponding to each item (can be null or shorter than items)
     * @return true if all updates succeeded and were written, false otherwise
     */
    public static boolean decrementInventory(List<String> items, List<String> quantities, List<String> categories) {
        if (items == null || quantities == null || items.size() != quantities.size()) {
            return false;
        }

        List<String> lines = FileHelper.readAllLinesToList(FILE_PATH);
        if (lines == null || lines.size() <= 1) return false;

        int n = items.size();
        int[] matchedIdx = new int[n];
        for (int j = 0; j < n; j++) matchedIdx[j] = -1;

        // Match each requested item to a line index (by item name and optional category)
        for (int j = 0; j < n; j++) {
            String wantedItem = items.get(j) != null ? items.get(j).trim() : "";
            String wantedCategory = (categories != null && j < categories.size() && categories.get(j) != null)
                    ? categories.get(j).trim()
                    : "";
            if (wantedItem.isEmpty()) continue; // skip empty item names

            for (int i = 1; i < lines.size(); i++) { // skip header
                String line = lines.get(i);
                if (line == null || line.trim().isEmpty()) continue;

                String[] parts = line.split("~", -1);
                if (parts.length < 5) continue; // invalid row, skip

                String fileCategory = parts[1].trim(); // Categories column
                String itemName = parts[2].trim();     // Item column

                boolean itemMatches = itemName.equalsIgnoreCase(wantedItem);
                boolean categoryProvided = !wantedCategory.isEmpty();
                boolean categoryMatches = !categoryProvided || fileCategory.equalsIgnoreCase(wantedCategory);

                if (itemMatches && categoryMatches) {
                    matchedIdx[j] = i;
                    break;
                }
            }

            // If any requested item isn't found, fail early
            if (matchedIdx[j] == -1) {
                return false;
            }
        }

        // Sum required decrements per matched line index (to handle duplicates of the same item)
        int[] required = new int[lines.size()];
        boolean anyPositiveRequest = false;
        for (int j = 0; j < n; j++) {
            int dec = safeParseInt(quantities.get(j));
            if (dec > 0 && matchedIdx[j] >= 0) {
                required[matchedIdx[j]] += dec;
                anyPositiveRequest = true;
            }
        }
        if (!anyPositiveRequest) {
            return false; // nothing to update
        }

        // Pre-check availability: if any inventory line lacks sufficient quantity, abort without writing
        for (int i = 1; i < lines.size(); i++) {
            int req = required[i];
            if (req <= 0) continue;
            String line = lines.get(i);
            String[] parts = line.split("~", -1);
            if (parts.length < 5) return false; // corrupt row, abort
            int currentQuantity = safeParseInt(parts[4]); // Quantity column
            if (currentQuantity < req) {
                return false; // insufficient stock for this line
            }
        }

        // Apply decrements atomically and write once
        List<String> newLines = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (i == 0) { // header
                newLines.add(line);
                continue;
            }
            if (line == null || line.trim().isEmpty()) {
                newLines.add(line);
                continue;
            }

            String[] parts = line.split("~", -1);
            if (parts.length < 5) {
                newLines.add(line);
                continue;
            }

            int req = required[i];
            if (req > 0) {
                int currentQuantity = safeParseInt(parts[4]);
                int newQuantity = currentQuantity - req; // guaranteed non-negative by pre-check
                if (newQuantity < 0) newQuantity = 0; // extra safety
                parts[4] = String.valueOf(newQuantity);
                newLines.add(String.join("~", parts));
            } else {
                newLines.add(line);
            }
        }

        FileHelper.editAndOverwriteFile(FILE_PATH, newLines);
        return true;
    }

    private static int safeParseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }
}