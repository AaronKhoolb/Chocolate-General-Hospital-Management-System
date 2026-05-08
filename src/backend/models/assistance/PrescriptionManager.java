package backend.models.assistance;

import backend.utility.FileHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Manager and data model for Assistance prescriptions and dispensing.
 * Provides read/filter/update utilities backed by src/assets/data/Assistance/Prescription.txt
 */
public class PrescriptionManager {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_DISPENSED = "DISPENSED";

    private static final String FILE_PATH = FileHelper.getBaseDirectory() + "Assistance/Prescription.txt";

    public static class PrescriptionRecord {
        public final int id;
        public final String patient;
        public final String doctor;
        public final String date;
        public final String status;
        public final List<String> categories;
        public final List<String> items;
        public final List<String> quantities;
        public final List<String> dosages;
        public final List<String> instructions;
        public final String adminId; // "-" if pending / not set

        public PrescriptionRecord(int id,
                                  String patient,
                                  String doctor,
                                  String date,
                                  String status,
                                  List<String> categories,
                                  List<String> items,
                                  List<String> quantities,
                                  List<String> dosages,
                                  List<String> instructions,
                                  String adminId) {
            this.id = id;
            this.patient = patient;
            this.doctor = doctor;
            this.date = date;
            this.status = status;
            this.categories = categories != null ? categories : Collections.emptyList();
            this.items = items != null ? items : Collections.emptyList();
            this.quantities = quantities != null ? quantities : Collections.emptyList();
            this.dosages = dosages != null ? dosages : Collections.emptyList();
            this.instructions = instructions != null ? instructions : Collections.emptyList();
            this.adminId = adminId;
        }

        public int getItemsCount() {
            return items.size();
        }

        public Object[] toTableRow() {
            return new Object[]{ id, patient, doctor, date, getItemsCount(), status };
        }
    }

    // Load all prescription records from file
    public static List<PrescriptionRecord> loadAll() {
        List<String> lines = FileHelper.readAllLinesToList(FILE_PATH);
        List<PrescriptionRecord> result = new ArrayList<>();
        if (lines == null || lines.size() <= 1) return result; // empty or only header
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line == null) continue;
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("~", -1);
            // Expect at least 11 fields based on header in FileHelper
            if (parts.length < 11) continue;
            int id = safeParseInt(parts[0]);
            String patient = parts[1];
            String doctor = parts[2];
            String date = parts[3];
            String status = parts[4];
            List<String> categories = splitCommaList(parts[5]);
            List<String> items = splitCommaList(parts[6]);
            List<String> quantities = splitCommaList(parts[7]);
            List<String> dosages = splitCommaList(parts[8]);
            List<String> instructions = splitCommaList(parts[9]);
            String adminId = parts[10];

            result.add(new PrescriptionRecord(id, patient, doctor, date, status,
                    categories, items, quantities, dosages, instructions, adminId));
        }
        return result;
    }

    public static List<PrescriptionRecord> filter(List<PrescriptionRecord> all,
                                                  String query,
                                                  String statusFilter) {
        if (all == null || all.isEmpty()) return Collections.emptyList();
        String q = query != null ? query.trim().toLowerCase(Locale.ROOT) : "";
        String sf = statusFilter != null ? statusFilter.trim() : "All";
        return all.stream()
                .filter(r -> {
                    boolean statusOk = "All".equalsIgnoreCase(sf) || r.status.equalsIgnoreCase(sf);
                    if (!statusOk) return false;
                    if (q.isEmpty()) return true;
                    String joined = (r.id + " " + r.patient + " " + r.doctor + " " + r.date + " " + r.status + " "
                            + String.join(", ", r.categories) + " " + String.join(", ", r.items))
                            .toLowerCase(Locale.ROOT);
                    // also allow matching by items count
                    return joined.contains(q) || (Integer.toString(r.getItemsCount()).equals(q));
                })
                .collect(Collectors.toList());
    }

    public static int countTotal(List<PrescriptionRecord> all) {
        return all != null ? all.size() : 0;
    }

    public static int countPending(List<PrescriptionRecord> all) {
        if (all == null) return 0;
        int c = 0;
        for (PrescriptionRecord r : all) if (STATUS_PENDING.equalsIgnoreCase(r.status)) c++;
        return c;
    }

    // Mark a prescription as DISPENSED by its ID. If adminId is provided (non-null/non-empty), update Admin_ID field as well.
    public static boolean markDispensedById(int id, String adminId) {
        List<String> lines = FileHelper.readAllLinesToList(FILE_PATH);
        if (lines == null || lines.size() <= 1) return false;
        List<String> newLines = new ArrayList<>();
        boolean updated = false;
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
            if (parts.length < 11) {
                newLines.add(line);
                continue;
            }
            int rowId = safeParseInt(parts[0]);
            if (rowId == id) {
                parts[4] = STATUS_DISPENSED;
                if (adminId != null && !adminId.trim().isEmpty()) {
                    parts[10] = adminId.trim();
                }
                newLines.add(String.join("~", parts));
                updated = true;
            } else {
                newLines.add(line);
            }
        }
        if (updated) {
            FileHelper.editAndOverwriteFile(FILE_PATH, newLines);
        }
        return updated;
    }

    private static int safeParseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return -1; }
    }

    private static List<String> splitCommaList(String s) {
        if (s == null || s.trim().isEmpty() || "-".equals(s.trim())) return new ArrayList<>();
        // Split by comma, allowing arbitrary spaces around commas
        return Arrays.stream(s.split(","))
                .map(String::trim)
                .filter(str -> !str.isEmpty())
                .collect(Collectors.toList());
    }
}