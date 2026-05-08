/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.admin;

import backend.models.assistance.PrescriptionManager;
import backend.models.assistance.InventoryManager;
import backend.models.assistance.ActivityLogger;
import backend.utility.FileHelper;
import backend.models.SessionContext;
import backend.utility.IconHelper;
import java.util.List;

/**
 *
 * @author Aaron
 */
public class MedicalPrescriptionForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MedicalPrescriptionForm.class.getName());
    
    // Add instance variables to track form state
    private int prescriptionId;
    private String adminId;
    private String adminName;
    private boolean canDispense;
    private PrescriptionManager.PrescriptionRecord prescriptionRecord;

    /**
     * Creates new form prescription
     */
    public MedicalPrescriptionForm() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        
        lbl_logo.setIcon(IconHelper.resizeIcon(IconHelper.getLogoIcon(), 60, 60));
    }

    /**
     * Initialize the form with prescription data
     * @param prescriptionId The prescription ID to load
     * @param adminId Admin ID who is viewing/dispensing
     * @param adminName Admin name for logging
     * @param canDispense Whether user can dispense (false for view-only mode)
     */
    public void initializeForPrescription(int prescriptionId, String adminId, String adminName, boolean canDispense) {
        this.prescriptionId = prescriptionId;
        // Fallback to SessionContext if null/empty is passed
        this.adminId = (adminId != null && !adminId.trim().isEmpty()) ? adminId : backend.models.SessionContext.getUserId();
        this.adminName = (adminName != null && !adminName.trim().isEmpty()) ? adminName : backend.models.SessionContext.getUserName();
        this.canDispense = canDispense;
        
        // Load prescription data
        loadPrescriptionData();
        
        // Configure buttons based on mode
        if (!canDispense) {
            CANCEL.setVisible(false); // Hide cancel button
            btn_done.setText("Close");   // Change done button to close
        } else {
            CANCEL.setVisible(true);  // Show cancel button
            btn_done.setText("Done");    // Keep done text
        }
    }
    
    private void loadPrescriptionData() {
        // Load all prescriptions and find the one with matching ID
        List<PrescriptionManager.PrescriptionRecord> prescriptions = PrescriptionManager.loadAll();
        prescriptionRecord = null;
        
        for (PrescriptionManager.PrescriptionRecord record : prescriptions) {
            if (record.id == prescriptionId) {
                prescriptionRecord = record;
                break;
            }
        }
        
        if (prescriptionRecord == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Prescription not found!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }
        
        // Set prescription ID and date
        lbl_PrescriptionID.setText("Prescription ID: " + prescriptionId);
        lbl_Date.setText("Date: " + prescriptionRecord.date);
        
        // Load patient information
        loadPatientInfo(prescriptionRecord.patient);
        
        // Load prescription item table
        loadItemTable();
        
        // Load prescriber information (only if can dispense or already dispensed)
        if (canDispense || "DISPENSED".equals(prescriptionRecord.status)) {
            loadPrescriberInfo();
        }
    }
    
    private void loadPatientInfo(String patientName) {
        // Load patient data file and find matching patient
        List<String> patientLines = FileHelper.readAllLinesToList(FileHelper.getBaseDirectory() + "user/Patient.txt");
        if (patientLines == null || patientLines.size() <= 1) {
            lbl_PatientID.setText("Patient ID: N/A");
            lbl_PatientName.setText("Patient Name: " + patientName);
            lbl_DOB.setText("DOB: N/A");
            lbl_BloodType.setText("Blood Type: N/A");
            lbl_Allergies.setText("Allergies: N/A");
            lbl_PhoneNo.setText("Phone Number: N/A");
            lbl_Address.setText("Address: N/A");
            return;
        }
        
        // Search for patient by name (since prescription stores patient name)
        for (int i = 1; i < patientLines.size(); i++) {
            String line = patientLines.get(i);
            if (line == null || line.trim().isEmpty()) continue;
            
            String[] parts = line.split("~", -1);
            if (parts.length < 17) continue; // Ensure we have all fields
            
            String storedName = parts[3]; // Name field
            if (patientName.equals(storedName)) {
                // Found matching patient
                lbl_PatientID.setText("Patient ID: " + parts[0]);
                lbl_PatientName.setText("Patient Name: " + parts[3]);
                lbl_DOB.setText("DOB: " + parts[11]);
                lbl_BloodType.setText("Blood Type: " + parts[14]);
                lbl_Allergies.setText("Allergies: " + (parts[15].equals("-") ? "None" : parts[15]));
                lbl_PhoneNo.setText("Phone Number: " + parts[6]);
                lbl_Address.setText("Address: " + parts[7]);
                return;
            }
        }
        
        // If no match found, show what we have
        lbl_PatientID.setText("Patient ID: N/A");
        lbl_PatientName.setText("Patient Name: " + patientName);
        lbl_DOB.setText("DOB: N/A");
        lbl_BloodType.setText("Blood Type: N/A");
        lbl_Allergies.setText("Allergies: N/A");
        lbl_PhoneNo.setText("Phone Number: N/A");
        lbl_Address.setText("Address: N/A");
    }
    
    private void loadItemTable() {
        // Create table model for item information
        String[] columns = {"Item", "Category", "Dosage", "Quantity", "Instructions"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Add item data to table
        for (int i = 0; i < prescriptionRecord.items.size(); i++) {
            String item = i < prescriptionRecord.items.size() ? prescriptionRecord.items.get(i) : "";
            String category = i < prescriptionRecord.categories.size() ? prescriptionRecord.categories.get(i) : "";
            String dosage = i < prescriptionRecord.dosages.size() ? prescriptionRecord.dosages.get(i) : "";
            String quantity = i < prescriptionRecord.quantities.size() ? prescriptionRecord.quantities.get(i) : "";
            String instruction = i < prescriptionRecord.instructions.size() ? prescriptionRecord.instructions.get(i) : "";
            
            model.addRow(new Object[]{item, category, dosage, quantity, instruction});
        }
        
        tbl_medical.setModel(model);
        
        // Set column widths
        if (tbl_medical.getColumnModel().getColumnCount() >= 5) {
            tbl_medical.getColumnModel().getColumn(0).setPreferredWidth(180); // Item
            tbl_medical.getColumnModel().getColumn(1).setPreferredWidth(120); // Category
            tbl_medical.getColumnModel().getColumn(2).setPreferredWidth(120); // Dosage
            tbl_medical.getColumnModel().getColumn(3).setPreferredWidth(80);  // Quantity
            tbl_medical.getColumnModel().getColumn(4).setPreferredWidth(200); // Instructions
        }
    }
    
    private void loadPrescriberInfo() {
        // For PENDING prescriptions, use admin info from login session
        if ("PENDING".equals(prescriptionRecord.status)) {
            String effectiveAdminId = (this.adminId != null && !this.adminId.trim().isEmpty()) ? this.adminId : backend.models.SessionContext.getUserId();
            String effectiveAdminName = (this.adminName != null && !this.adminName.trim().isEmpty()) ? this.adminName : backend.models.SessionContext.getUserName();
            
            lbl_AdminID.setText("Admin ID: " + (effectiveAdminId != null ? effectiveAdminId : "N/A"));
            lbl_AdminName.setText("Admin Name: " + (effectiveAdminName != null ? effectiveAdminName : "N/A"));
            
            // Load admin phone number from Admin.txt
            List<String> adminLines = FileHelper.readAllLinesToList(FileHelper.getBaseDirectory() + "user/Admin.txt");
            if (adminLines != null && adminLines.size() > 1 && effectiveAdminId != null) {
                for (int i = 1; i < adminLines.size(); i++) {
                    String line = adminLines.get(i);
                    if (line == null || line.trim().isEmpty()) continue;
                    
                    String[] parts = line.split("~", -1);
                    if (parts.length < 13) continue; // Ensure we have all fields
                    
                    String storedId = parts[0]; // ID field
                    if (effectiveAdminId.equals(storedId)) {
                        lbl_PrescriberPhoneNo.setText("Phone Number: " + parts[6]);
                        return;
                    }
                }
            }
            // If no phone number found
            lbl_PrescriberPhoneNo.setText("Phone Number: N/A");
            return;
        }
        
        // For DISPENSED prescriptions, use the stored adminId from prescription record
        if (!"DISPENSED".equals(prescriptionRecord.status) || prescriptionRecord.adminId.equals("-")) {
            lbl_AdminID.setText("Admin ID: N/A");
            lbl_AdminName.setText("Admin Name: N/A");
            lbl_PrescriberPhoneNo.setText("Phone Number: N/A");
            return;
        }
        
        // Load admin data and find the dispensing admin
        List<String> adminLines = FileHelper.readAllLinesToList(FileHelper.getBaseDirectory() + "user/Admin.txt");
        if (adminLines == null || adminLines.size() <= 1) {
            lbl_AdminID.setText("Admin ID: " + prescriptionRecord.adminId);
            lbl_AdminName.setText("Admin Name: N/A");
            lbl_PrescriberPhoneNo.setText("Phone Number: N/A");
            return;
        }
        
        // Search for admin by ID
        for (int i = 1; i < adminLines.size(); i++) {
            String line = adminLines.get(i);
            if (line == null || line.trim().isEmpty()) continue;
            
            String[] parts = line.split("~", -1);
            if (parts.length < 13) continue; // Ensure we have all fields
            
            String storedId = parts[0]; // ID field
            if (prescriptionRecord.adminId.equals(storedId)) {
                lbl_AdminID.setText("Admin ID: " + parts[0]);
                lbl_AdminName.setText("Admin Name: " + parts[3]);
                lbl_PrescriberPhoneNo.setText("Phone Number: " + parts[6]);
                return;
            }
        }
        
        // If no match found
        lbl_AdminID.setText("Admin ID: " + prescriptionRecord.adminId);
        lbl_AdminName.setText("Admin Name: N/A");
        lbl_PrescriberPhoneNo.setText("Phone Number: N/A");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl_background = new javax.swing.JPanel();
        lbl_logo = new javax.swing.JLabel();
        lbl_hospital = new javax.swing.JLabel();
        lbl_title = new javax.swing.JLabel();
        lbl_PatientInformation = new javax.swing.JLabel();
        pnl_PateintInformation = new javax.swing.JPanel();
        lbl_PatientID = new javax.swing.JLabel();
        lbl_PatientName = new javax.swing.JLabel();
        lbl_DOB = new javax.swing.JLabel();
        lbl_PhoneNo = new javax.swing.JLabel();
        lbl_Address = new javax.swing.JLabel();
        lbl_BloodType = new javax.swing.JLabel();
        lbl_Allergies = new javax.swing.JLabel();
        lbl_Date = new javax.swing.JLabel();
        lbl_PrescriptionInformation = new javax.swing.JLabel();
        pnl_table = new javax.swing.JScrollPane();
        tbl_medical = new javax.swing.JTable();
        lbl_PrescriptionID = new javax.swing.JLabel();
        lbl_PrescriberInformation = new javax.swing.JLabel();
        pnl_PrescriberInfo = new javax.swing.JPanel();
        lbl_AdminID = new javax.swing.JLabel();
        lbl_AdminName = new javax.swing.JLabel();
        lbl_PrescriberPhoneNo = new javax.swing.JLabel();
        btn_done = new javax.swing.JButton();
        CANCEL = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(248, 252, 255));

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/logo/logo(300x290).png"))); // NOI18N

        lbl_hospital.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_hospital.setForeground(new java.awt.Color(43, 142, 228));
        lbl_hospital.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_hospital.setText("<html>CHOCOLATE GENERAL HOSPITAL</html>");
        lbl_hospital.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lbl_title.setText("Medical Prescription");

        lbl_PatientInformation.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_PatientInformation.setText("Patient Information");

        pnl_PateintInformation.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        pnl_PateintInformation.setOpaque(false);

        lbl_PatientID.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_PatientID.setText("Patient ID: ");

        lbl_PatientName.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_PatientName.setText("Patient Name: ");

        lbl_DOB.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_DOB.setText("DOB: ");

        lbl_PhoneNo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_PhoneNo.setText("Phone Number: ");

        lbl_Address.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Address.setText("Address: ");

        lbl_BloodType.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_BloodType.setText("Blood Type: ");

        lbl_Allergies.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Allergies.setText("Allergies: ");

        javax.swing.GroupLayout pnl_PateintInformationLayout = new javax.swing.GroupLayout(pnl_PateintInformation);
        pnl_PateintInformation.setLayout(pnl_PateintInformationLayout);
        pnl_PateintInformationLayout.setHorizontalGroup(
            pnl_PateintInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_PateintInformationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_PateintInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_PateintInformationLayout.createSequentialGroup()
                        .addGroup(pnl_PateintInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_PatientName)
                            .addComponent(lbl_PatientID))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnl_PateintInformationLayout.createSequentialGroup()
                        .addGroup(pnl_PateintInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_PateintInformationLayout.createSequentialGroup()
                                .addComponent(lbl_DOB, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(lbl_BloodType, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31)
                                .addComponent(lbl_Allergies, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lbl_PhoneNo)
                            .addComponent(lbl_Address))
                        .addGap(0, 60, Short.MAX_VALUE))))
        );
        pnl_PateintInformationLayout.setVerticalGroup(
            pnl_PateintInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_PateintInformationLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_PatientID)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_PatientName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnl_PateintInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_DOB)
                    .addComponent(lbl_BloodType)
                    .addComponent(lbl_Allergies))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_PhoneNo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_Address)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        lbl_Date.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Date.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_Date.setText("Date: ");

        lbl_PrescriptionInformation.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_PrescriptionInformation.setText("Prescription Information");

        pnl_table.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_table.setToolTipText("");
        pnl_table.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_table.putClientProperty("FlatLaf.style", "arc: 20;");

        tbl_medical.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tbl_medical.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // All cell not editable
            }
        }
    );
    tbl_medical.setRowSelectionAllowed(false);
    tbl_medical.setShowHorizontalLines(true);
    tbl_medical.setShowVerticalLines(true);
    tbl_medical.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_medical.setRowHeight(30);
    tbl_medical.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_medical.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_medical.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_medical.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // light gray
    pnl_table.setViewportView(tbl_medical);

    lbl_PrescriptionID.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_PrescriptionID.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_PrescriptionID.setText("Prescription ID: ");

    lbl_PrescriberInformation.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
    lbl_PrescriberInformation.setText("Prescriber Information");

    pnl_PrescriberInfo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
    pnl_PrescriberInfo.setOpaque(false);

    lbl_AdminID.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_AdminID.setText("Admin ID: ");

    lbl_AdminName.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_AdminName.setText("Admin Name: ");

    lbl_PrescriberPhoneNo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_PrescriberPhoneNo.setText("Phone Number: ");

    javax.swing.GroupLayout pnl_PrescriberInfoLayout = new javax.swing.GroupLayout(pnl_PrescriberInfo);
    pnl_PrescriberInfo.setLayout(pnl_PrescriberInfoLayout);
    pnl_PrescriberInfoLayout.setHorizontalGroup(
        pnl_PrescriberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_PrescriberInfoLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_PrescriberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnl_PrescriberInfoLayout.createSequentialGroup()
                    .addComponent(lbl_AdminID)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(pnl_PrescriberInfoLayout.createSequentialGroup()
                    .addComponent(lbl_AdminName, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                    .addComponent(lbl_PrescriberPhoneNo, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(51, 51, 51))))
    );
    pnl_PrescriberInfoLayout.setVerticalGroup(
        pnl_PrescriberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_PrescriberInfoLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_AdminID)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(pnl_PrescriberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbl_AdminName)
                .addComponent(lbl_PrescriberPhoneNo))
            .addContainerGap(17, Short.MAX_VALUE))
    );

    btn_done.setBackground(new java.awt.Color(64, 157, 255));
    btn_done.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_done.setForeground(new java.awt.Color(255, 255, 255));
    btn_done.setText("DISPENSE");
    btn_done.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_done.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_done.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_doneActionPerformed(evt);
        }
    });

    CANCEL.setBackground(new java.awt.Color(221, 113, 111));
    CANCEL.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    CANCEL.setForeground(new java.awt.Color(255, 255, 255));
    CANCEL.setText("Cancel");
    CANCEL.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    CANCEL.putClientProperty("FlatLaf.style", "arc: 30;");
    CANCEL.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            CANCELActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
    pnl_background.setLayout(pnl_backgroundLayout);
    pnl_backgroundLayout.setHorizontalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addGap(18, 18, 18)
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(pnl_backgroundLayout.createSequentialGroup()
                    .addComponent(lbl_title)
                    .addGap(231, 231, 231)
                    .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(lbl_hospital, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(pnl_backgroundLayout.createSequentialGroup()
                        .addComponent(lbl_PrescriptionID, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_Date, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbl_PatientInformation)
                        .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                                .addComponent(CANCEL, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_done, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(pnl_PateintInformation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(pnl_table, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbl_PrescriptionInformation, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbl_PrescriberInformation, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(pnl_PrescriberInfo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
            .addContainerGap(22, Short.MAX_VALUE))
    );
    pnl_backgroundLayout.setVerticalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnl_backgroundLayout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbl_hospital, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(pnl_backgroundLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lbl_title)))
            .addGap(26, 26, 26)
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbl_Date)
                .addComponent(lbl_PrescriptionID))
            .addGap(19, 19, 19)
            .addComponent(lbl_PatientInformation)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_PateintInformation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(lbl_PrescriptionInformation)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_table, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(lbl_PrescriberInformation)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_PrescriberInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btn_done, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(CANCEL, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(17, Short.MAX_VALUE))
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(pnl_background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(pnl_background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_doneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_doneActionPerformed
        if (!canDispense) {
            // Close mode - just close the form
            dispose();
            return;
        }
        
        // Dispense mode - perform dispensing logic
        if (prescriptionRecord == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "No prescription data loaded!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if already dispensed
        if ("DISPENSED".equals(prescriptionRecord.status)) {
            javax.swing.JOptionPane.showMessageDialog(this, "This prescription has already been dispensed!", "Warning", javax.swing.JOptionPane.WARNING_MESSAGE);
            dispose();
            return;
        }
        
        try {
            // Update inventory
            boolean inventoryUpdated = InventoryManager.decrementInventory(prescriptionRecord.items, prescriptionRecord.quantities, prescriptionRecord.categories);
            if (!inventoryUpdated) {
                javax.swing.JOptionPane.showMessageDialog(this, "Failed to update inventory. Please check stock levels.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Mark prescription as dispensed
            boolean prescriptionUpdated = PrescriptionManager.markDispensedById(prescriptionId, adminId);
            if (!prescriptionUpdated) {
                javax.swing.JOptionPane.showMessageDialog(this, "Failed to update prescription status!", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Log the action
            String itemList = String.join(", ", prescriptionRecord.items);
            ActivityLogger.logAdminAction(adminName, "Dispensed prescription ID " + prescriptionId + " containing: " + itemList);
            
            // Show success message
            javax.swing.JOptionPane.showMessageDialog(this, "Prescription dispensed successfully!", "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            
            // Close the form
            dispose();
            
        } catch (Exception e) {
            logger.severe("Error during dispensing: " + e.getMessage());
            javax.swing.JOptionPane.showMessageDialog(this, "An error occurred during dispensing: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_doneActionPerformed

    private void CANCELActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CANCELActionPerformed
        // Cancel button - just close the form
        dispose();
    }//GEN-LAST:event_CANCELActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MedicalPrescriptionForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CANCEL;
    private javax.swing.JButton btn_done;
    private javax.swing.JLabel lbl_Address;
    private javax.swing.JLabel lbl_AdminID;
    private javax.swing.JLabel lbl_AdminName;
    private javax.swing.JLabel lbl_Allergies;
    private javax.swing.JLabel lbl_BloodType;
    private javax.swing.JLabel lbl_DOB;
    private javax.swing.JLabel lbl_Date;
    private javax.swing.JLabel lbl_PatientID;
    private javax.swing.JLabel lbl_PatientInformation;
    private javax.swing.JLabel lbl_PatientName;
    private javax.swing.JLabel lbl_PhoneNo;
    private javax.swing.JLabel lbl_PrescriberInformation;
    private javax.swing.JLabel lbl_PrescriberPhoneNo;
    private javax.swing.JLabel lbl_PrescriptionID;
    private javax.swing.JLabel lbl_PrescriptionInformation;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JPanel pnl_PateintInformation;
    private javax.swing.JPanel pnl_PrescriberInfo;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JScrollPane pnl_table;
    private javax.swing.JTable tbl_medical;
    // End of variables declaration//GEN-END:variables
}
