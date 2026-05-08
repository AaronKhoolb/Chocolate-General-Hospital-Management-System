package backend.models.UserManagememt;

import backend.utility.FileHelper;
import java.util.ArrayList;
import java.util.List;

/**
 * Manager class for medical report operations
 */
public class MedicalReportManager {
    
    public static class MedicalReportRecord {
        public final int patientId;
        public final int reportId;
        public final String doctorId;
        public final String date;
        public final String diagnosis;
        public final String symptoms;
        public final String treatment;
        public final String notes;
        public final String followUpDate;
        
        public MedicalReportRecord(int patientId, int reportId, String doctorId, String date,
                                 String diagnosis, String symptoms, String treatment, 
                                 String notes, String followUpDate) {
            this.patientId = patientId;
            this.reportId = reportId;
            this.doctorId = doctorId;
            this.date = date;
            this.diagnosis = diagnosis;
            this.symptoms = symptoms;
            this.treatment = treatment;
            this.notes = notes;
            this.followUpDate = followUpDate;
        }
        
        /**
         * Convert record to table row format
         */
        public Object[] toTableRow() {
            return new Object[]{ reportId, date, diagnosis, symptoms, treatment, notes, followUpDate };
        }
    }
    
    /**
     * Load all medical report records
     */
    public static List<MedicalReportRecord> loadAllReports() {
        List<MedicalReportRecord> reports = new ArrayList<>();
        String filePath = FileHelper.getBaseDirectory() + "user/MedicalReport.txt";
        
        try {
            List<String> lines = FileHelper.readDataToList(filePath);
            
            for (String line : lines) {
                String[] parts = line.split("~");
                if (parts.length >= 9) {
                    try {
                        int patientId = Integer.parseInt(parts[0].trim());
                        int reportId = Integer.parseInt(parts[1].trim());
                        String doctorId = parts[2].trim();
                        String date = parts[3].trim();
                        String diagnosis = parts[4].trim();
                        String symptoms = parts[5].trim();
                        String treatment = parts[6].trim();
                        String notes = parts[7].trim();
                        String followUpDate = parts[8].trim();
                        
                        reports.add(new MedicalReportRecord(patientId, reportId, doctorId, date,
                                                          diagnosis, symptoms, treatment, notes, followUpDate));
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing report line: " + line + " - " + e.getMessage());
                    }
                } else {
                    System.err.println("Skipping malformed report line: " + line + " (expected 9 parts, got " + parts.length + ")");
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading medical reports: " + e.getMessage());
        }
        
        return reports;
    }
    
    /**
     * Get reports for a specific patient
     */
    public static List<MedicalReportRecord> getReportsForPatient(int patientId) {
        List<MedicalReportRecord> allReports = loadAllReports();
        List<MedicalReportRecord> patientReports = new ArrayList<>();
        
        for (MedicalReportRecord report : allReports) {
            if (report.patientId == patientId) {
                patientReports.add(report);
            }
        }
        
        return patientReports;
    }
    
    /**
     * Generate next report ID
     */
    public static int generateNextReportId() {
        List<MedicalReportRecord> reports = loadAllReports();
        int maxId = 0;
        
        for (MedicalReportRecord report : reports) {
            if (report.reportId > maxId) {
                maxId = report.reportId;
            }
        }
        
        return maxId + 1;
    }
    
    /**
     * Save a new medical report
     */
    public static void saveMedicalReport(int patientId, String doctorId, String date,
                                       String diagnosis, String symptoms, String treatment,
                                       String notes, String followUpDate) {
        int reportId = generateNextReportId();
        String reportLine = String.format("%d~%d~%s~%s~%s~%s~%s~%s~%s",
                                         patientId, reportId, doctorId, date,
                                         diagnosis, symptoms, treatment, notes, followUpDate);
        
        String filePath = FileHelper.getBaseDirectory() + "user/MedicalReport.txt";
        FileHelper.appendStringToFile(filePath, reportLine);
    }
    
    /**
     * Get a specific medical report by report ID
     */
    public static MedicalReportRecord getReportById(int reportId) {
        List<MedicalReportRecord> reports = loadAllReports();
        for (MedicalReportRecord report : reports) {
            if (report.reportId == reportId) {
                return report;
            }
        }
        return null;
    }
    
    /**
     * Update an existing medical report
     */
    public static boolean updateMedicalReport(int reportId, String diagnosis, String symptoms, 
                                            String treatment, String notes, String followUpDate) {
        List<MedicalReportRecord> reports = loadAllReports();
        String filePath = FileHelper.getBaseDirectory() + "user/MedicalReport.txt";
        
        boolean reportFound = false;
        List<String> updatedLines = new ArrayList<>();
        
        for (MedicalReportRecord report : reports) {
            if (report.reportId == reportId) {
                // Update the report with new data, keeping original patient ID, doctor ID, and date
                String updatedLine = String.format("%d~%d~%s~%s~%s~%s~%s~%s~%s",
                                                  report.patientId, report.reportId, report.doctorId, 
                                                  report.date, diagnosis, symptoms, treatment, notes, followUpDate);
                updatedLines.add(updatedLine);
                reportFound = true;
            } else {
                // Keep the original report line
                String originalLine = String.format("%d~%d~%s~%s~%s~%s~%s~%s~%s",
                                                   report.patientId, report.reportId, report.doctorId,
                                                   report.date, report.diagnosis, report.symptoms, 
                                                   report.treatment, report.notes, report.followUpDate);
                updatedLines.add(originalLine);
            }
        }
        
        if (reportFound) {
            try {
                // Write all lines back to file
                FileHelper.editAndOverwriteFile(filePath, updatedLines);
                return true;
            } catch (Exception e) {
                System.err.println("Error updating medical report: " + e.getMessage());
                return false;
            }
        }
        
        return false;
    }
}
