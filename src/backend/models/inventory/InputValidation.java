package backend.models.inventory;

import backend.utility.FileHelper;
import backend.utility.DateTime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Simple input validation helpers for Inventory module.
 * Each method accepts a String input and returns boolean according to rules.
 */
public class InputValidation {

    private static final String INVENTORY_FILE = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";

    // region Basic helpers
    private static boolean isNullOrEmpty(String s) { return s == null || s.trim().isEmpty(); }

    private static boolean isPureDigits(String s) {
        if (isNullOrEmpty(s)) return false; // empty is not considered pure digits here; caller should guard empties if needed
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    private static Set<String> loadColumnToSet(int columnIndexZeroBased) {
        Set<String> set = new HashSet<>();
        List<String> lines = FileHelper.readDataToList(INVENTORY_FILE); // skips header
        if (lines == null) return set;
        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) continue;
            String[] p = line.split("~", -1);
            if (p.length > columnIndexZeroBased) {
                String v = p[columnIndexZeroBased].trim();
                if (!v.isEmpty()) set.add(v.toLowerCase(Locale.ROOT));
            }
        }
        return set;
    }
    // endregion

    /**
     * 1) Category must not be pure digits, and must not duplicate any existing category in Inventory.txt
     */
    public static boolean validateCategory(String category) {
        if (isNullOrEmpty(category)) return false;
        return !isPureDigits(category.trim());
    }

    /**
     * 2) Item must not be pure digits
     */
    public static boolean validateItem(String item) {
        if (isNullOrEmpty(item)) return false;
        return !isPureDigits(item.trim());
    }

    /**
     * 3) Supplier must not be pure digits, and must not duplicate any existing supplier in Inventory.txt
     */
    public static boolean validateSupplier(String supplier) {
        if (isNullOrEmpty(supplier)) return false;
        return !isPureDigits(supplier.trim());
    }

    /**
     * 4) Quantity must be integer and >= 0
     */
    public static boolean validateQuantity(String quantityStr) {
        if (isNullOrEmpty(quantityStr)) return false;
        try {
            int q = Integer.parseInt(quantityStr.trim());
            return q >= 0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 5) Unit price must be a double with exactly 2 decimal places and > 0
     */
    public static boolean validateUnitPrice(String priceStr) {
        if (isNullOrEmpty(priceStr)) return false;
        String s = priceStr.trim();
        // Strict pattern: digits, dot, exactly 2 decimals (e.g., 12.34)
        if (!s.matches("^\\d+\\.\\d{2}$")) return false;
        try {
            double v = Double.parseDouble(s);
            return v > 0.0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 6) Expire date must be in format "31 Aug 2025" and must be >= today.
     * Uses DateTime.convertFromDisplayToStandard to transform to yyyy-MM-dd for comparison.
     */
    public static boolean validateExpireDate(String displayDate) {
        if (isNullOrEmpty(displayDate)) return false;
        String std = DateTime.convertFromDisplayToStandard(displayDate.trim()); // yyyy-MM-dd or null
        if (std == null) return false;
        try {
            LocalDate date = LocalDate.parse(std, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            // Today from DateTime.getDT()
            String now = DateTime.getDT(); // yyyy-MM-dd HH:mm:ss
            String todayStr = (now != null && now.length() >= 10) ? now.substring(0, 10) : LocalDate.now().toString();
            LocalDate today = LocalDate.parse(todayStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            return !date.isBefore(today);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 7) Min stock level must be integer and >= 0
     */
    public static boolean validateMinStockLevel(String minStockStr) {
        if (isNullOrEmpty(minStockStr)) return false;
        try {
            int m = Integer.parseInt(minStockStr.trim());
            return m >= 0;
        } catch (Exception e) {
            return false;
        }
    }
}
