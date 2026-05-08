/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.patient;

import backend.utility.FileHelper;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

/**
 *
 * @author Aaron
 */
public class view_report extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(view_report.class.getName());
    
    // User data fields
    private String userId;
    private String userName;
    private String profilePicturePath;

    /**
     * Creates new form AssistanceForm
     */
    public view_report() {
        initComponents();
        setLocationRelativeTo(null);
        loadMedicalReports();
    }
    
    /**
     * Set user ID
     * @param userId the user ID
     */
    public void setUserId(String userId) {
        this.userId = userId;
        loadMedicalReports(); // Refresh the table when user ID is set
    }
    
    /**
     * Set user name and update UI
     * @param userName the user name
     */
    public void setUserName(String userName) {
        this.userName = userName;
        if (lbl_name != null) {
            lbl_name.setText(userName);
        }
    }
    
    /**
     * Set profile picture and update UI
     * @param profilePicturePath the profile picture path
     */
    public void setProfilePicture(String profilePicturePath) {
        this.profilePicturePath = profilePicturePath;
        if (btn_profile != null && profilePicturePath != null) {
            try {
                // Extract filename from path if needed
                String fileName = profilePicturePath;
                if (profilePicturePath.contains("/") || profilePicturePath.contains("\\")) {
                    fileName = profilePicturePath.substring(profilePicturePath.lastIndexOf("/") + 1);
                    fileName = fileName.substring(fileName.lastIndexOf("\\") + 1);
                }
                
                // Use IconHelper.getPatientIcon for Patient dashboard
                javax.swing.ImageIcon profileIcon = backend.utility.IconHelper.getPatientIcon(fileName);
                javax.swing.ImageIcon resizedIcon = backend.utility.IconHelper.resizeIcon(profileIcon, 85, 85);
                btn_profile.setIcon(resizedIcon);
            } catch (Exception e) {
                logger.warning("Could not load profile picture: " + e.getMessage());
                // Use default patient icon if loading fails
                javax.swing.ImageIcon defaultIcon = backend.utility.IconHelper.getdefaultPatientIcon();
                if (defaultIcon != null) {
                    btn_profile.setIcon(backend.utility.IconHelper.resizeIcon(defaultIcon, 85, 85));
                }
            }
        }
    }
    
    /**
     * Get user ID
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }
    
    /**
     * Get user name
     * @return the user name
     */
    public String getUserName() {
        return userName;
    }
    
    /**
     * Load medical reports for the current patient
     */
    private void loadMedicalReports() {
        if (userId == null || userId.trim().isEmpty()) {
            return;
        }
        
        String[] columnNames = {"Report ID", "Doctor ID", "Date", "Diagnosis", "Symptoms", "Treatment", "Notes", "Follow-up Date"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        try {
            List<String> reports = FileHelper.readDataToList("src/assets/data/user/MedicalReport.txt");
            
            for (String report : reports) {
                String[] fields = report.split("~");
                if (fields.length >= 8 && fields[0].equals(userId)) {
                    Object[] row = {
                        fields[1], // Report ID
                        fields[2], // Doctor ID  
                        fields[3], // Date
                        fields[4], // Diagnosis
                        fields[5], // Symptoms
                        fields[6], // Treatment
                        fields[7], // Notes
                        fields.length > 8 ? fields[8] : "" // Follow-up Date
                    };
                    model.addRow(row);
                }
            }
        } catch (Exception e) {
            logger.warning("Error loading medical reports: " + e.getMessage());
        }
        
        tbl_prescription.setModel(model);
    }
    
    /**
     * Show dispensed medicines for the selected report
     */
    private void showDispensedMedicines() {
        int selectedRow = tbl_prescription.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a medical report to view details.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Get patient name from patient file
            String patientName = getPatientNameById(userId);
            if (patientName == null) {
                JOptionPane.showMessageDialog(this, "Patient information not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Load prescription data
            List<String> prescriptions = FileHelper.readDataToList("src/assets/data/Assistance/Prescription.txt");
            List<String> dispensedMedicines = new ArrayList<>();
            
            for (String prescription : prescriptions) {
                String[] fields = prescription.split("~");
                if (fields.length >= 5 && fields[1].equals(patientName) && "DISPENSED".equals(fields[4])) {
                    // Extract medicine details
                    String items = fields.length > 6 ? fields[6] : "";
                    String quantities = fields.length > 7 ? fields[7] : "";
                    String dosages = fields.length > 8 ? fields[8] : "";
                    String instructions = fields.length > 9 ? fields[9] : "";
                    
                    dispensedMedicines.add("Prescription ID: " + fields[0]);
                    dispensedMedicines.add("Doctor: " + fields[2]);
                    dispensedMedicines.add("Date: " + fields[3]);
                    dispensedMedicines.add("Medicines: " + items);
                    dispensedMedicines.add("Quantities: " + quantities);
                    dispensedMedicines.add("Dosages: " + dosages);
                    dispensedMedicines.add("Instructions: " + instructions);
                    dispensedMedicines.add("----------------------------------------");
                }
            }
            
            if (dispensedMedicines.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No dispensed medicines found for this patient.", "No Data", JOptionPane.INFORMATION_MESSAGE);
            } else {
                String message = String.join("\n", dispensedMedicines);
                JOptionPane.showMessageDialog(this, message, "Dispensed Medicines", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            logger.warning("Error loading dispensed medicines: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Error loading dispensed medicines: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Get patient name by ID
     */
    private String getPatientNameById(String patientId) {
        try {
            List<String> patients = FileHelper.readDataToList("src/assets/data/user/Patient.txt");
            for (String patient : patients) {
                String[] fields = patient.split("~");
                if (fields.length > 3 && fields[0].equals(patientId)) {
                    return fields[3]; // Name field
                }
            }
        } catch (Exception e) {
            logger.warning("Error reading patient data: " + e.getMessage());
        }
        return null;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl_background = new javax.swing.JPanel();
        pnl_navigation = new javax.swing.JPanel();
        lbl_logo = new javax.swing.JLabel();
        lbl_hospital = new javax.swing.JLabel();
        lbl_name = new javax.swing.JLabel();
        btn_dashboard = new javax.swing.JButton();
        btn_profile = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        btn_activity = new javax.swing.JButton();
        btn_logout = new javax.swing.JButton();
        pnl_table = new javax.swing.JScrollPane();
        tbl_prescription = new javax.swing.JTable();
        lbl_title = new javax.swing.JLabel();
        pnl_SearchBar = new javax.swing.JPanel();
        txt_search = new javax.swing.JTextField();
        btn_refresh = new javax.swing.JButton();
        btn_ViewDetails = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(248, 252, 255));

        pnl_navigation.putClientProperty("FlatLaf.style", "arc: 20;");
        pnl_navigation.setBackground(new java.awt.Color(54, 152, 254));

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/logo/logo(45x45).png"))); // NOI18N
        lbl_logo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        lbl_hospital.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_hospital.setForeground(new java.awt.Color(255, 255, 255));
        lbl_hospital.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_hospital.setText("<html>CHOCOLATE GENERAL HOSPITAL</html>");
        lbl_hospital.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_name.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_name.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_name.setText("Default Admin");

        btn_dashboard.setBackground(new java.awt.Color(54, 152, 254));
        btn_dashboard.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btn_dashboard.setForeground(new java.awt.Color(255, 255, 255));
        btn_dashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/dashboard.png"))); // NOI18N
        btn_dashboard.setText("Dashboard            ");
        btn_dashboard.setBorder(null);
        btn_dashboard.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dashboardActionPerformed(evt);
            }
        });

        btn_profile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user.png"))); // NOI18N
        btn_profile.setBorder(null);
        btn_profile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_profile.putClientProperty("FlatLaf.style", "arc:40");

        jButton7.setBackground(new java.awt.Color(54, 152, 254));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/prescription.png"))); // NOI18N
        jButton7.setText("My Appointments ");
        jButton7.setBorder(null);
        jButton7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(107, 181, 255));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(0, 58, 117));
        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/inventory.png"))); // NOI18N
        jButton8.setText("My Records           ");
        jButton8.setBorder(null);
        jButton8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jButton9.setBackground(new java.awt.Color(54, 152, 254));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user_management.png"))); // NOI18N
        jButton9.setText("Billing                     ");
        jButton9.setBorder(null);
        jButton9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_billingActionPerformed(evt);
            }
        });

        jButton10.setBackground(new java.awt.Color(54, 152, 254));
        jButton10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/info.png"))); // NOI18N
        jButton10.setText("Hospital Info        ");
        jButton10.setBorder(null);
        jButton10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btn_activity.setBackground(new java.awt.Color(102, 102, 102));
        btn_activity.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_activity.setForeground(new java.awt.Color(255, 255, 255));
        btn_activity.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/clock.png"))); // NOI18N
        btn_activity.setText("My Activity");
        btn_activity.setBorder(null);
        btn_activity.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_activity.setPreferredSize(new java.awt.Dimension(88, 20));
        btn_activity.putClientProperty("FlatLaf.style", "arc: 30;");

        btn_logout.setBackground(new java.awt.Color(220, 93, 93));
        btn_logout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_logout.setForeground(new java.awt.Color(255, 255, 255));
        btn_logout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/logout.png"))); // NOI18N
        btn_logout.setText("Logout");
        btn_logout.setBorder(null);
        btn_logout.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_logout.setPreferredSize(new java.awt.Dimension(88, 20));
        btn_logout.putClientProperty("FlatLaf.style", "arc: 30;");

        javax.swing.GroupLayout pnl_navigationLayout = new javax.swing.GroupLayout(pnl_navigation);
        pnl_navigation.setLayout(pnl_navigationLayout);
        pnl_navigationLayout.setHorizontalGroup(
            pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_name, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_dashboard, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_navigationLayout.createSequentialGroup()
                .addGroup(pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_navigationLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_logo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_hospital, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_navigationLayout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addComponent(btn_profile, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_navigationLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btn_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_activity, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnl_navigationLayout.setVerticalGroup(
            pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_navigationLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbl_logo)
                    .addComponent(lbl_hospital, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_profile, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_name)
                .addGap(18, 18, 18)
                .addComponent(btn_dashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 81, Short.MAX_VALUE)
                .addComponent(btn_activity, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        pnl_table.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_table.setToolTipText("");
        pnl_table.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_table.putClientProperty("FlatLaf.style", "arc: 40;");

        tbl_prescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tbl_prescription.setModel(new javax.swing.table.DefaultTableModel(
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
    tbl_prescription.setShowHorizontalLines(true);
    tbl_prescription.setShowVerticalLines(true);
    tbl_prescription.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_prescription.setRowHeight(30);
    tbl_prescription.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_prescription.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_prescription.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_prescription.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // 浅灰
    pnl_table.setViewportView(tbl_prescription);

    lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
    lbl_title.setText("My Reports");
    lbl_title.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

    pnl_SearchBar.setBackground(new java.awt.Color(200, 234, 255));
    pnl_SearchBar.putClientProperty("FlatLaf.style", "arc: 70;");

    txt_search.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    txt_search.setPreferredSize(new java.awt.Dimension(73, 40));
    txt_search.putClientProperty("FlatLaf.style", "arc: 60;");
    txt_search.putClientProperty("JTextField.showClearButton", true);
    txt_search.putClientProperty("JTextField.placeholderText", "  Search");
    txt_search.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            txt_searchActionPerformed(evt);
        }
    });

    btn_refresh.setBackground(new java.awt.Color(102, 102, 102));
    btn_refresh.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
    btn_refresh.setForeground(new java.awt.Color(255, 255, 255));
    btn_refresh.setText("Refresh");
    btn_refresh.setBorder(null);
    btn_refresh.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_refresh.setOpaque(true);
    btn_refresh.putClientProperty("FlatLaf.style", "arc: 50;");

    javax.swing.GroupLayout pnl_SearchBarLayout = new javax.swing.GroupLayout(pnl_SearchBar);
    pnl_SearchBar.setLayout(pnl_SearchBarLayout);
    pnl_SearchBarLayout.setHorizontalGroup(
        pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_SearchBarLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(txt_search, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 139, Short.MAX_VALUE)
            .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(25, 25, 25))
    );
    pnl_SearchBarLayout.setVerticalGroup(
        pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_SearchBarLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(txt_search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    btn_ViewDetails.setBackground(new java.awt.Color(0, 153, 153));
    btn_ViewDetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_ViewDetails.setForeground(new java.awt.Color(255, 255, 255));
    btn_ViewDetails.setText("View Details");
    btn_ViewDetails.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_ViewDetails.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_ViewDetails.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_ViewDetailsActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
    pnl_background.setLayout(pnl_backgroundLayout);
    pnl_backgroundLayout.setHorizontalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addComponent(pnl_navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(32, 32, 32)
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lbl_title, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnl_SearchBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnl_table, javax.swing.GroupLayout.Alignment.LEADING))
                .addComponent(btn_ViewDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(25, Short.MAX_VALUE))
    );
    pnl_backgroundLayout.setVerticalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(pnl_navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(pnl_SearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(36, 36, 36)
            .addComponent(pnl_table, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addGap(18, 18, 18)
            .addComponent(btn_ViewDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(30, 30, 30))
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(pnl_background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(pnl_background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_searchActionPerformed

    }//GEN-LAST:event_txt_searchActionPerformed

    private void btn_ViewDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ViewDetailsActionPerformed
        showDispensedMedicines();
    }//GEN-LAST:event_btn_ViewDetailsActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadMedicalReports();
    }

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // Navigate to My Appointments form
        my_appointments appointmentsForm = new my_appointments();
        appointmentsForm.setUserId(this.userId);
        appointmentsForm.setUserName(this.userName);
        appointmentsForm.setProfilePicture(this.profilePicturePath);
        appointmentsForm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton7ActionPerformed

    private void btn_dashboardActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            dashboardForm dashboard = new dashboardForm();
            if (userId != null) {
                dashboard.setUserId(userId);
            }
            if (userName != null) {
                dashboard.setUserName(userName);
            }
            if (profilePicturePath != null) {
                dashboard.setProfilePicture(profilePicturePath);
            }
            dashboard.setLocationRelativeTo(this);
            dashboard.setVisible(true);
            dispose();
        } catch (Exception e) {
            logger.warning("Could not open dashboard: " + e.getMessage());
        }
    }

    private void btn_billingActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            patient_billing billing = new patient_billing();
            if (userId != null) {
                billing.setUserId(userId);
            }
            if (userName != null) {
                billing.setUserName(userName);
            }
            if (profilePicturePath != null) {
                billing.setProfilePicture(profilePicturePath);
            }
            billing.setLocationRelativeTo(this);
            billing.setVisible(true);
            dispose();
        } catch (Exception e) {
            logger.warning("Could not open billing: " + e.getMessage());
        }
    }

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
        java.awt.EventQueue.invokeLater(() -> new view_report().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_ViewDetails;
    private javax.swing.JButton btn_activity;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_profile;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JPanel pnl_SearchBar;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_navigation;
    private javax.swing.JScrollPane pnl_table;
    private javax.swing.JTable tbl_prescription;
    private javax.swing.JTextField txt_search;
    // End of variables declaration//GEN-END:variables
}
