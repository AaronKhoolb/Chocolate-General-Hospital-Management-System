package backend.models.UserManagememt;

import backend.utility.FileHelper;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Manager class for billing operations
 */
public class BillingManager {
    
    public static class BillingRecord {
        public final int billId;
        public final int patientId;
        public final String patientName;
        public final String date;
        public final String description;
        public final double amount;
        public final String status; // "Pending", "Paid", "Overdue"
        public final String dueDate;
        public final String paymentDate;
        public final String reportId;
        
        public BillingRecord(int billId, int patientId, String patientName, String date,
                           String description, double amount, String status, String dueDate,
                           String paymentDate, String reportId) {
            this.billId = billId;
            this.patientId = patientId;
            this.patientName = patientName;
            this.date = date;
            this.description = description;
            this.amount = amount;
            this.status = status;
            this.dueDate = dueDate;
            this.paymentDate = paymentDate;
            this.reportId = reportId;
        }
        
        /**
         * Convert record to table row format
         */
        public Object[] toTableRow() {
            return new Object[]{ 
                billId, 
                date, 
                description, 
                String.format("RM %.2f", amount), 
                status, 
                dueDate,
                reportId
            };
        }
        
        /**
         * Convert record to file format string
         */
        public String toFileString() {
            return String.format("%d~%d~%s~%s~%s~%.2f~%s~%s~%s~%s",
                               billId, patientId, patientName, date, description,
                               amount, status, dueDate, paymentDate, reportId);
        }
    }
    
    /**
     * Load all billing records
     */
    public static List<BillingRecord> loadAllBills() {
        List<BillingRecord> bills = new ArrayList<>();
        String filePath = FileHelper.getBaseDirectory() + "user/Billing.txt";
        
        try {
            List<String> lines = FileHelper.readDataToList(filePath);
            
            for (String line : lines) {
                if (line.startsWith("Bill_ID~")) continue; // Skip header
                
                String[] parts = line.split("~");
                if (parts.length >= 10) {
                    int billId = Integer.parseInt(parts[0]);
                    int patientId = Integer.parseInt(parts[1]);
                    String patientName = parts[2];
                    String date = parts[3];
                    String description = parts[4];
                    double amount = Double.parseDouble(parts[5]);
                    String status = parts[6];
                    String dueDate = parts[7];
                    String paymentDate = parts[8];
                    String reportId = parts[9];
                    
                    bills.add(new BillingRecord(billId, patientId, patientName, date,
                                              description, amount, status, dueDate, paymentDate, reportId));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading billing records: " + e.getMessage());
        }
        
        return bills;
    }
    
    /**
     * Get bills for a specific patient
     */
    public static List<BillingRecord> getBillsForPatient(int patientId) {
        List<BillingRecord> allBills = loadAllBills();
        List<BillingRecord> patientBills = new ArrayList<>();
        
        for (BillingRecord bill : allBills) {
            if (bill.patientId == patientId) {
                patientBills.add(bill);
            }
        }
        
        return patientBills;
    }
    
    /**
     * Generate next bill ID
     */
    public static int generateNextBillId() {
        List<BillingRecord> bills = loadAllBills();
        int maxId = 0;
        
        for (BillingRecord bill : bills) {
            if (bill.billId > maxId) {
                maxId = bill.billId;
            }
        }
        
        return maxId + 1;
    }
    
    /**
     * Create a new bill from medical report
     */
    public static void createBillFromReport(int patientId, String patientName, 
                                          String reportId, String description, double amount) {
        int billId = generateNextBillId();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime dueDate = now.plusDays(30); // 30 days to pay
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String dateStr = now.format(formatter);
        String dueDateStr = dueDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        
        BillingRecord newBill = new BillingRecord(
            billId, patientId, patientName, dateStr, description, 
            amount, "Pending", dueDateStr, "", reportId
        );
        
        saveBill(newBill);
    }
    
    /**
     * Pay a bill
     */
    public static boolean payBill(int billId) {
        List<BillingRecord> bills = loadAllBills();
        boolean found = false;
        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String paymentDate = now.format(formatter);
        
        for (int i = 0; i < bills.size(); i++) {
            BillingRecord bill = bills.get(i);
            if (bill.billId == billId && "Pending".equals(bill.status)) {
                // Create new paid record
                bills.set(i, new BillingRecord(
                    bill.billId, bill.patientId, bill.patientName, bill.date,
                    bill.description, bill.amount, "Paid", bill.dueDate,
                    paymentDate, bill.reportId
                ));
                found = true;
                break;
            }
        }
        
        if (found) {
            saveAllBills(bills);
        }
        
        return found;
    }
    
    /**
     * Save a single bill
     */
    private static void saveBill(BillingRecord bill) {
        String filePath = FileHelper.getBaseDirectory() + "user/Billing.txt";
        
        // Check if file exists and has header
        List<String> existingLines = FileHelper.readDataToList(filePath);
        if (existingLines.isEmpty()) {
            // Add header if file is empty
            String header = "Bill_ID~Patient_ID~Patient_Name~Date~Description~Amount~Status~Due_Date~Payment_Date~Report_ID";
            FileHelper.appendStringToFile(filePath, header);
        }
        
        FileHelper.appendStringToFile(filePath, bill.toFileString());
    }
    
    /**
     * Save all bills (overwrites existing file)
     */
    private static void saveAllBills(List<BillingRecord> bills) {
        String filePath = FileHelper.getBaseDirectory() + "user/Billing.txt";
        
        List<String> lines = new ArrayList<>();
        lines.add("Bill_ID~Patient_ID~Patient_Name~Date~Description~Amount~Status~Due_Date~Payment_Date~Report_ID");
        
        for (BillingRecord bill : bills) {
            lines.add(bill.toFileString());
        }
        
        FileHelper.editAndOverwriteFile(filePath, lines);
    }
    
    /**
     * Get total amount owed by patient
     */
    public static double getTotalOwedByPatient(int patientId) {
        List<BillingRecord> bills = getBillsForPatient(patientId);
        double total = 0.0;
        
        for (BillingRecord bill : bills) {
            if ("Pending".equals(bill.status) || "Overdue".equals(bill.status)) {
                total += bill.amount;
            }
        }
        
        return total;
    }
    
    /**
     * Generate payment report for a patient
     */
    public static String generatePaymentReport(int patientId) {
        List<BillingRecord> bills = getBillsForPatient(patientId);
        StringBuilder report = new StringBuilder();
        
        report.append("PAYMENT REPORT\n");
        report.append("==============\n\n");
        
        double totalPaid = 0.0;
        double totalPending = 0.0;
        int paidCount = 0;
        int pendingCount = 0;
        
        for (BillingRecord bill : bills) {
            if ("Paid".equals(bill.status)) {
                totalPaid += bill.amount;
                paidCount++;
            } else if ("Pending".equals(bill.status) || "Overdue".equals(bill.status)) {
                totalPending += bill.amount;
                pendingCount++;
            }
        }
        
        report.append(String.format("Total Bills: %d\n", bills.size()));
        report.append(String.format("Paid Bills: %d (RM %.2f)\n", paidCount, totalPaid));
        report.append(String.format("Pending Bills: %d (RM %.2f)\n", pendingCount, totalPending));
        report.append(String.format("Total Amount: RM %.2f\n\n", totalPaid + totalPending));
        
        if (!bills.isEmpty()) {
            report.append("BILLING HISTORY:\n");
            report.append("================\n");
            for (BillingRecord bill : bills) {
                report.append(String.format("Bill ID: %d\n", bill.billId));
                report.append(String.format("Date: %s\n", bill.date));
                report.append(String.format("Description: %s\n", bill.description));
                report.append(String.format("Amount: RM %.2f\n", bill.amount));
                report.append(String.format("Status: %s\n", bill.status));
                if ("Paid".equals(bill.status)) {
                    report.append(String.format("Payment Date: %s\n", bill.paymentDate));
                } else {
                    report.append(String.format("Due Date: %s\n", bill.dueDate));
                }
                report.append("---\n");
            }
        }
        
        return report.toString();
    }
}
