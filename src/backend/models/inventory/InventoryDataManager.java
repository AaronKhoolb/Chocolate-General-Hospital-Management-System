package backend.models.inventory;

import backend.utility.FileHelper;
import backend.utility.DateTime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Inventory data loader, filter, and statistics helper.
 * Backed by src/assets/data/Inventory/Inventory.txt
 */
public class InventoryDataManager {

    private static final String FILE_PATH = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static class InventoryRecord {
        public final int id;
        public final String category;
        public final String item;
        public final String supplier; // not shown in table
        public final int quantity;
        public final double unitPrice;
        public final String expireDate; // yyyy-MM-dd
        public final String lastUpdated; // not shown
        public final int minStock;
        public final String picture; // not shown

        public InventoryRecord(int id, String category, String item, String supplier,
                               int quantity, double unitPrice, String expireDate,
                               String lastUpdated, int minStock, String picture) {
            this.id = id;
            this.category = category;
            this.item = item;
            this.supplier = supplier;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.expireDate = expireDate;
            this.lastUpdated = lastUpdated;
            this.minStock = minStock;
            this.picture = picture;
        }
    }

    public static List<InventoryRecord> loadAll() {
        List<String> lines = FileHelper.readDataToList(FILE_PATH); // skips header
        List<InventoryRecord> result = new ArrayList<>();
        if (lines == null) return result;
        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) continue;
            String[] p = line.split("~", -1);
            try {
                int id = safeParseInt(get(p,0));
                String category = get(p,1);
                String item = get(p,2);
                String supplier = get(p,3);
                int quantity = safeParseInt(get(p,4));
                double unitPrice = safeParseDouble(get(p,5));
                String expireDate = get(p,6);
                String lastUpdated = get(p,7);
                int minStock = safeParseInt(get(p,8));
                String picture = p.length > 9 ? p[9] : ""; // backward compatible
                result.add(new InventoryRecord(id, category, item, supplier, quantity, unitPrice, expireDate, lastUpdated, minStock, picture));
            } catch (Exception ignored) {
                // skip malformed rows
            }
        }
        // Stable order by ID ascending
        result.sort(Comparator.comparingInt(r -> r.id));
        return result;
    }

    public static String computeStatus(InventoryRecord r) {
        if (r == null) return "Available";
        if (r.quantity <= r.minStock) return "Low Stock";
        // Use DateTime utility to get current date string, then parse to LocalDate
        LocalDate today;
        try {
            String now = DateTime.getDT(); // yyyy-MM-dd HH:mm:ss
            String datePart = (now != null && now.length() >= 10) ? now.substring(0, 10) : LocalDate.now().toString();
            today = LocalDate.parse(datePart, DATE_FMT);
        } catch (Exception e) {
            today = LocalDate.now();
        }
        try {
            LocalDate exp = LocalDate.parse(r.expireDate, DATE_FMT);
            long days = ChronoUnit.DAYS.between(today, exp);
            if (days <= 7) return "Expiring Soon"; // includes expired and within 7 days
        } catch (Exception ignored) { }
        return "Available";
    }

    public static List<String> getUniqueCategories(List<InventoryRecord> list) {
        Set<String> set = new HashSet<>();
        for (InventoryRecord r : list) {
            if (r.category != null && !r.category.trim().isEmpty()) set.add(r.category.trim());
        }
        return set.stream().sorted(String::compareToIgnoreCase).collect(Collectors.toList());
    }

    public static List<InventoryRecord> filter(List<InventoryRecord> source, String search,
                                               String category, String status) {
        if (source == null) return new ArrayList<>();
        String s = search == null ? "" : search.trim().toLowerCase(Locale.ROOT);
        String cat = category == null ? "All" : category;
        String st = status == null ? "All" : status;
        List<InventoryRecord> list = new ArrayList<>();
        for (InventoryRecord r : source) {
            if (!"All".equalsIgnoreCase(cat) && (r.category == null || !r.category.equalsIgnoreCase(cat))) continue;
            String rs = computeStatus(r);
            if (!"All".equalsIgnoreCase(st) && !rs.equalsIgnoreCase(st)) continue;
            if (!s.isEmpty()) {
                String joined = (r.id + " " + nz(r.category) + " " + nz(r.item) + " " + r.quantity + " " +
                        String.format(Locale.ROOT, "%.2f", r.unitPrice) + " " + nz(r.expireDate) + " " + r.minStock +
                        " " + rs).toLowerCase(Locale.ROOT);
                if (!joined.contains(s)) continue;
            }
            list.add(r);
        }
        return list;
    }

    public static int countLowStock(List<InventoryRecord> list) {
        int c = 0;
        if (list == null) return c;
        for (InventoryRecord r : list) if ("Low Stock".equals(computeStatus(r))) c++;
        return c;
    }

    public static int countExpiringSoon(List<InventoryRecord> list) {
        int c = 0;
        if (list == null) return c;
        for (InventoryRecord r : list) if ("Expiring Soon".equals(computeStatus(r))) c++;
        return c;
    }

    public static double totalValue(List<InventoryRecord> list) {
        double sum = 0.0;
        if (list == null) return sum;
        for (InventoryRecord r : list) sum += r.quantity * r.unitPrice;
        return sum;
    }

    private static String get(String[] arr, int i) { return i < arr.length ? arr[i].trim() : ""; }
    private static int safeParseInt(String s) { try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; } }
    private static double safeParseDouble(String s) { try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0.0; } }
    private static String nz(String s) { return s == null ? "" : s; }
}