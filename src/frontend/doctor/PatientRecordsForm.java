/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.doctor;

/**
 *
 * @author Aaron
 */
public class PatientRecordsForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PatientRecordsForm.class.getName());
    
    // User data fields
    private String userId;
    private String userName;

    private String profilePicturePath;
    
    // Store raw appointment lines (excluding header) mapped to table rows for editing
    private java.util.List<String> appointmentRawLines = new java.util.ArrayList<>();
    /**
     * Creates new form AssistanceForm
     */
    public PatientRecordsForm() {
        initComponents();
        loadAppointmentTable(); 
        setupListeners(); // added
        setLocationRelativeTo(null);
    }
    
    /**
     * Set user ID
     * @param userId the user ID
     */
    public void setUserId(String userId) {
        this.userId = userId;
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
                
                // Use IconHelper.getDoctorIcon for Doctor dashboard
                javax.swing.ImageIcon profileIcon = backend.utility.IconHelper.getDoctorIcon(fileName);
                javax.swing.ImageIcon resizedIcon = backend.utility.IconHelper.resizeIcon(profileIcon, 85, 85);
                btn_profile.setIcon(resizedIcon);
            } catch (Exception e) {
                logger.warning("Could not load profile picture: " + e.getMessage());
                // Use default doctor icon if loading fails
                javax.swing.ImageIcon defaultIcon = backend.utility.IconHelper.getdefaultDoctorIcon();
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
     * Loads appointment data from patient_appointment.txt and displays it in jTable1.
     * Shows appointment details including patient name, time, reason, and status.
     */
    private void loadAppointmentTable() {
        String filePath = "src/assets/data/assistance/patient_appointment.txt";
        java.util.List<String> lines = backend.utility.FileHelper.readDataToList(filePath);

        // If the file is empty or missing, do nothing
        if (lines == null || lines.isEmpty()) return;

        // Define columns for appointments (AppointmentID~PatientID~PatientName~AppointmentTime~Reason~Status)
        String[] displayColumns = {"Patient Name", "Appointment Time", "Reason", "Status"};
        int[] columnIndices = {2, 3, 4, 5}; // indices for PatientName, AppointmentTime, Reason, Status
        
        // Create table model with display columns
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(
            displayColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        appointmentRawLines.clear();
        // Add data rows
        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) continue;
            // Skip header line if it exists (check if first part looks like "AppointmentID")
            if (line.startsWith("AppointmentID~")) continue;
            
            String[] fullRow = line.split("~", -1);
            if (fullRow.length >= 6) { // Ensure we have all required columns
                // Build filtered row for display
                String[] displayRow = new String[4];
                for (int i = 0; i < columnIndices.length; i++) {
                    int idx = columnIndices[i];
                    if (idx < fullRow.length) {
                        displayRow[i] = fullRow[idx];
                    } else {
                        displayRow[i] = "";
                    }
                }
                model.addRow(displayRow);
                appointmentRawLines.add(line); // map row index to raw line
            }
        }
        
        jTable1.setModel(model);
    }

    // Added helper to wire listeners outside generated code
    private void setupListeners() {
        btn_refresh.addActionListener(e -> refreshAppointmentTable());
        
        // Navigation buttons
        btn_dashboard.addActionListener(e -> {
            dashboardForm form = new dashboardForm();
            if (userId != null) {
                form.setUserId(userId);
            }
            if (userName != null) {
                form.setUserName(userName);
            }
            if (profilePicturePath != null) {
                form.setProfilePicture(profilePicturePath);
            }
            form.setLocationRelativeTo(this);
            form.setVisible(true);
            dispose();
        });
        
        btn_profile.addActionListener(e -> {
            try {
                UploadProfilePicForm form = new UploadProfilePicForm();
                form.setRole("Doctor");
                if (userName != null) {
                    form.setAdminName(userName);
                }
                if (userId != null) {
                    form.setFileName(userId);
                }
                form.setLocationRelativeTo(this);
                form.setVisible(true);
                dispose();
            } catch (Exception ex) {
                logger.warning("Could not open profile form: " + ex.getMessage());
            }
        });
        
        // btn_records - already on records page, no action needed
        
        jButton8.addActionListener(e -> {
            try {
                medicationForm form = new medicationForm();
                if (userId != null) {
                    form.setUserId(userId);
                }
                if (userName != null) {
                    form.setUserName(userName);
                }
                if (profilePicturePath != null) {
                    form.setProfilePicture(profilePicturePath);
                }
                form.setLocationRelativeTo(this);
                form.setVisible(true);
                dispose();
            } catch (Exception ex) {
                logger.warning("Could not open medication form: " + ex.getMessage());
            }
        });
        
        jButton9.addActionListener(e -> {
            try {
                medicalreportForm form = new medicalreportForm();
                if (userId != null) {
                    form.setUserId(userId);
                }
                if (userName != null) {
                    form.setUserName(userName);
                }
                if (profilePicturePath != null) {
                    form.setProfilePicture(profilePicturePath);
                }
                form.setLocationRelativeTo(this);
                form.setVisible(true);
                dispose();
            } catch (Exception ex) {
                logger.warning("Could not open medical report form: " + ex.getMessage());
            }
        });
        
        jButton10.addActionListener(e -> {
            try {
                frontend.guest.HomepageFrame form = new frontend.guest.HomepageFrame();
                form.setLocationRelativeTo(this);
                form.setVisible(true);
                dispose();
            } catch (Exception ex) {
                logger.warning("Could not open hospital info: " + ex.getMessage());
            }
        });
        
        btn_logout.addActionListener(e -> {
            int choice = javax.swing.JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE);
            
            if (choice == javax.swing.JOptionPane.YES_OPTION) {
                try {
                    frontend.login.LoginFrame loginForm = new frontend.login.LoginFrame();
                    loginForm.setLocationRelativeTo(this);
                    loginForm.setVisible(true);
                    dispose();
                } catch (Exception ex) {
                    logger.warning("Could not logout: " + ex.getMessage());
                }
            }
        });
        
        // Table action buttons - Update for appointments
        btn_add.addActionListener(e -> acceptSelectedAppointment());
        if (btn_edit != null) {
            btn_edit.addActionListener(e -> denySelectedAppointment());
        }
    }

    // Added explicit refresh method
    private void refreshAppointmentTable() {
        loadAppointmentTable();
    }
    
    private void acceptSelectedAppointment() {
        updateAppointmentStatus("Approved");
    }
    
    private void denySelectedAppointment() {
        updateAppointmentStatus("Not Approved");
    }
    
    private void updateAppointmentStatus(String newStatus) {
        int row = jTable1.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an appointment to update.", "No Selection", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (row >= appointmentRawLines.size()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Internal mapping error. Try refreshing.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String filePath = "src/assets/data/assistance/patient_appointment.txt";
            
            // Read the file directly to avoid any issues with FileHelper
            java.util.List<String> allLines = new java.util.ArrayList<>();
            try (java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.FileReader(filePath, java.nio.charset.StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    allLines.add(line);
                }
            }
            
            if (allLines.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Appointment file is empty.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get the original appointment line that we want to update
            String targetLine = appointmentRawLines.get(row);
            String[] parts = targetLine.split("~");
            if (parts.length >= 6) {
                // Extract the appointment ID to uniquely identify the record
                String appointmentId = parts[0];
                
                // Update the status
                parts[5] = newStatus;
                String updatedLine = String.join("~", parts);
                
                // Find and replace the line in the file using appointment ID
                boolean found = false;
                for (int i = 0; i < allLines.size(); i++) {
                    String currentLine = allLines.get(i);
                    if (currentLine != null && !currentLine.trim().isEmpty() && currentLine.startsWith(appointmentId + "~")) {
                        allLines.set(i, updatedLine);
                        found = true;
                        System.out.println("Updated line " + i + ": " + updatedLine);
                        break;
                    }
                }
                
                if (found) {
                    // Write back to file with proper line endings
                    try (java.io.BufferedWriter writer = new java.io.BufferedWriter(
                            new java.io.FileWriter(filePath, java.nio.charset.StandardCharsets.UTF_8))) {
                        for (int i = 0; i < allLines.size(); i++) {
                            String line = allLines.get(i);
                            if (line != null && !line.trim().isEmpty()) {
                                writer.write(line);
                                writer.newLine();
                            }
                        }
                        writer.flush();
                    }
                    
                    System.out.println("File written successfully with " + allLines.size() + " lines");
                    
                    // Store the appointment ID to reselect after refresh
                    String selectedAppointmentId = appointmentId;
                    
                    // Refresh the table
                    refreshAppointmentTable();
                    
                    // Reselect the updated row
                    reselectRowByAppointmentId(selectedAppointmentId);
                    
                    javax.swing.JOptionPane.showMessageDialog(this, 
                        "Appointment status updated to: " + newStatus, 
                        "Status Updated", 
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, 
                        "Could not find appointment to update. Looking for: " + appointmentId, 
                        "Error", 
                        javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception ex) {
            logger.severe("Failed to update appointment status: " + ex.getMessage());
            ex.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Failed to update appointment status: " + ex.getMessage(), 
                "Error", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Reselects a row in the table based on appointment ID after refresh
     */
    private void reselectRowByAppointmentId(String appointmentId) {
        for (int i = 0; i < appointmentRawLines.size(); i++) {
            String line = appointmentRawLines.get(i);
            if (line != null && line.startsWith(appointmentId + "~")) {
                jTable1.setRowSelectionInterval(i, i);
                break;
            }
        }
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
        btn_records = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        btn_logout = new javax.swing.JButton();
        lbl_title = new javax.swing.JLabel();
        pnl_SearchBar = new javax.swing.JPanel();
        btn_add = new javax.swing.JButton();
        btn_edit = new javax.swing.JButton();
        btn_refresh = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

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

        btn_profile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user.png"))); // NOI18N
        btn_profile.setBorder(null);
        btn_profile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_profile.putClientProperty("FlatLaf.style", "arc:40");

        btn_records.setBackground(new java.awt.Color(54, 152, 254));
        btn_records.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_records.setForeground(new java.awt.Color(0, 58, 117));
        btn_records.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/prescription.png"))); // NOI18N
        btn_records.setText("Appointments                 ");
        btn_records.setBorder(null);
        btn_records.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_records.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_recordsActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(54, 152, 254));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/inventory.png"))); // NOI18N
        jButton8.setText("Medication         ");
        jButton8.setBorder(null);
        jButton8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jButton9.setBackground(new java.awt.Color(54, 152, 254));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user_management.png"))); // NOI18N
        jButton9.setText("Medical Reports      ");
        jButton9.setBorder(null);
        jButton9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jButton10.setBackground(new java.awt.Color(54, 152, 254));
        jButton10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/info.png"))); // NOI18N
        jButton10.setText("Hospital Info        ");
        jButton10.setBorder(null);
        jButton10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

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
                        .addComponent(btn_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jButton9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_dashboard, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_navigationLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btn_records, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addComponent(btn_records, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lbl_title.setText("Patient Appointments");
        lbl_title.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        pnl_SearchBar.setBackground(new java.awt.Color(200, 234, 255));
        pnl_SearchBar.putClientProperty("FlatLaf.style", "arc: 70;");

        btn_add.setBackground(new java.awt.Color(76, 175, 80));
        btn_add.setText("Accept");

        btn_edit.setBackground(new java.awt.Color(255, 152, 0));
        btn_edit.setText("Deny");

        btn_refresh.setBackground(new java.awt.Color(33, 150, 243));
        btn_refresh.setText("Refresh");

        javax.swing.GroupLayout pnl_SearchBarLayout = new javax.swing.GroupLayout(pnl_SearchBar);
        pnl_SearchBar.setLayout(pnl_SearchBarLayout);
        pnl_SearchBarLayout.setHorizontalGroup(
            pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_SearchBarLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_add)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_edit)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_refresh)
                .addGap(27, 27, 27))
        );
        pnl_SearchBarLayout.setVerticalGroup(
            pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_SearchBarLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_add)
                    .addComponent(btn_edit)
                    .addComponent(btn_refresh))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addComponent(pnl_navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnl_SearchBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 770, Short.MAX_VALUE)
                    .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(44, Short.MAX_VALUE))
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

    private void btn_recordsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_recordsActionPerformed
        // Already on appointments page - refresh the table
        refreshAppointmentTable();
    }//GEN-LAST:event_btn_recordsActionPerformed

    private void btn_addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addActionPerformed
        // Accept the selected appointment
        acceptSelectedAppointment();
    }//GEN-LAST:event_btn_addActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new PatientRecordsForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_add;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_edit;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_profile;
    private javax.swing.JButton btn_records;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JPanel pnl_SearchBar;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_navigation;
    // End of variables declaration//GEN-END:variables
}
