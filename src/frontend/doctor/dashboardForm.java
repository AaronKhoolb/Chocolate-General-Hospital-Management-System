/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.doctor;

/**
 *
 * @author Aaron
 */
public class dashboardForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dashboardForm.class.getName());
    
    // User data fields
    private String userId;
    private String userName;

    private String profilePicturePath;
    /**
     * Creates new form AssistanceForm
     */
    public dashboardForm() {
        initComponents();
        setLocationRelativeTo(null);
        loadTodaysAppointments();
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
     * Load upcoming appointments into the table
     */
    private void loadTodaysAppointments() {
        try {
            String filePath = "src/assets/data/Assistance/patient_appointment.txt";
            java.util.List<String> lines = backend.utility.FileHelper.readDataToList(filePath);
            
            if (lines == null || lines.isEmpty()) {
                setupEmptyTable();
                return;
            }
            
            // Get today's date for comparison
            java.time.LocalDate today = java.time.LocalDate.now();
            
            // Setup table columns for upcoming appointments
            String[] columns = {"Patient Name", "Date", "Time", "Reason", "Status"};
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            
            int upcomingAppointmentCount = 0;
            
            // Process appointment data
            for (String line : lines) {
                if (line == null || line.trim().isEmpty()) continue;
                
                String[] parts = line.split("~", -1);
                if (parts.length >= 6) {
                    // parts[3] contains the appointment date and time (e.g., "2025-09-10 10:00")
                    String appointmentDateTime = parts[3];
                    
                    // Extract just the date part (before the space)
                    String appointmentDate = "";
                    if (appointmentDateTime.contains(" ")) {
                        appointmentDate = appointmentDateTime.split(" ")[0];
                    }
                    
                    // Parse the appointment date
                    try {
                        java.time.LocalDate apptDate = java.time.LocalDate.parse(appointmentDate);
                        
                        // Check if this appointment is today or in the future (upcoming)
                        if (apptDate.isEqual(today) || apptDate.isAfter(today)) {
                            // Extract time part (after the space)
                            String timeOnly = appointmentDateTime.contains(" ") ? 
                                appointmentDateTime.split(" ", 2)[1] : appointmentDateTime;
                            
                            // Add row to table: Patient Name, Date, Time, Reason, Status
                            Object[] row = {
                                parts[2], // Patient Name
                                appointmentDate, // Date
                                timeOnly, // Time only
                                parts[4], // Reason
                                parts[5]  // Status
                            };
                            model.addRow(row);
                            upcomingAppointmentCount++;
                        }
                    } catch (java.time.format.DateTimeParseException e) {
                        // Skip invalid date entries
                        logger.warning("Invalid date format in appointment: " + appointmentDate);
                    }
                }
            }
            
            // Update table model
            tbl_prescription.setModel(model);
            
            // Update the appointments count label
            lbl_pendingno.setText(String.valueOf(upcomingAppointmentCount));
            
            // Configure table appearance
            tbl_prescription.setRowHeight(30);
            tbl_prescription.getTableHeader().setPreferredSize(new java.awt.Dimension(
                tbl_prescription.getTableHeader().getPreferredSize().width, 35
            ));
            
        } catch (Exception e) {
            logger.warning("Could not load upcoming appointments: " + e.getMessage());
            setupEmptyTable();
        }
    }
    
    /**
     * Setup empty table when no appointments are available
     */
    private void setupEmptyTable() {
        String[] columns = {"Patient Name", "Time", "Reason", "Status"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tbl_prescription.setModel(model);
        lbl_pendingno.setText("0");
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
        pnl_navigation = new javax.swing.JPanel();
        lbl_logo = new javax.swing.JLabel();
        lbl_hospital = new javax.swing.JLabel();
        lbl_name = new javax.swing.JLabel();
        btn_dashboard = new javax.swing.JButton();
        btn_profile = new javax.swing.JButton();
        btn_records = new javax.swing.JButton();
        btn_medication = new javax.swing.JButton();
        btn_medical = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        btn_logout = new javax.swing.JButton();
        pnl_table = new javax.swing.JScrollPane();
        tbl_prescription = new javax.swing.JTable();
        lbl_title = new javax.swing.JLabel();
        pnl_SearchBar = new javax.swing.JPanel();
        lbl_pending = new javax.swing.JLabel();
        lbl_pendingno = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();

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

        btn_dashboard.setBackground(new java.awt.Color(107, 181, 255));
        btn_dashboard.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btn_dashboard.setForeground(new java.awt.Color(0, 58, 117));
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
        btn_records.setForeground(new java.awt.Color(255, 255, 255));
        btn_records.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/prescription.png"))); // NOI18N
        btn_records.setText("Appointments        ");
        btn_records.setBorder(null);
        btn_records.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_records.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_recordsActionPerformed(evt);
            }
        });

        btn_medication.setBackground(new java.awt.Color(54, 152, 254));
        btn_medication.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_medication.setForeground(new java.awt.Color(255, 255, 255));
        btn_medication.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/inventory.png"))); // NOI18N
        btn_medication.setText("Medication             ");
        btn_medication.setBorder(null);
        btn_medication.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btn_medical.setBackground(new java.awt.Color(54, 152, 254));
        btn_medical.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_medical.setForeground(new java.awt.Color(255, 255, 255));
        btn_medical.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user_management.png"))); // NOI18N
        btn_medical.setText("Medical Reports      ");
        btn_medical.setBorder(null);
        btn_medical.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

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
            .addComponent(btn_dashboard, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_records, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
            .addComponent(btn_medication, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_medical, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addComponent(btn_records, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_medication, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_medical, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 129, Short.MAX_VALUE)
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
    lbl_title.setText("Welcome Doctor");
    lbl_title.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

    pnl_SearchBar.setBackground(new java.awt.Color(200, 234, 255));
    pnl_SearchBar.putClientProperty("FlatLaf.style", "arc: 70;");

    lbl_pending.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_pending.setForeground(java.awt.Color.red);
    lbl_pending.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    lbl_pending.setText("Upcoming Appointments:");

    lbl_pendingno.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
    lbl_pendingno.setForeground(java.awt.Color.red);
    lbl_pendingno.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_pendingno.setText("99");

    javax.swing.GroupLayout pnl_SearchBarLayout = new javax.swing.GroupLayout(pnl_SearchBar);
    pnl_SearchBar.setLayout(pnl_SearchBarLayout);
    pnl_SearchBarLayout.setHorizontalGroup(
        pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_SearchBarLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_pending)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(lbl_pendingno, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    pnl_SearchBarLayout.setVerticalGroup(
        pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_SearchBarLayout.createSequentialGroup()
            .addContainerGap(21, Short.MAX_VALUE)
            .addGroup(pnl_SearchBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbl_pending)
                .addComponent(lbl_pendingno))
            .addContainerGap())
    );

    jScrollPane1.setViewportView(jTextPane1);

    javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
    pnl_background.setLayout(pnl_backgroundLayout);
    pnl_backgroundLayout.setHorizontalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addComponent(pnl_navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(32, 32, 32)
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_backgroundLayout.createSequentialGroup()
                    .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(pnl_SearchBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_table, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 770, Short.MAX_VALUE))
            .addContainerGap(25, Short.MAX_VALUE))
    );
    pnl_backgroundLayout.setVerticalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(pnl_navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addComponent(pnl_SearchBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(pnl_table, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addGap(117, 117, 117))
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
        PatientRecordsForm form = new PatientRecordsForm();
        if (userId != null) {
            form.setUserId(userId);
        }
        if (userName != null) {
            form.setUserName(userName);
        }
        if (profilePicturePath != null) {
            form.setProfilePicture(profilePicturePath);
        }
        form.setLocationRelativeTo(this); // center relative to current window
        form.setVisible(true);
        dispose();
    }//GEN-LAST:event_btn_recordsActionPerformed

    private void btn_medicalActionPerformed(java.awt.event.ActionEvent evt) {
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
        form.setLocationRelativeTo(this); // center relative to current window
        form.setVisible(true);
        dispose();
    }

    private void btn_dashboardActionPerformed(java.awt.event.ActionEvent evt) {
        // Already on dashboard - could refresh data or just stay
        // For now, just refresh the form
        this.repaint();
    }

    private void btn_profileActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            UploadProfilePicForm form = new UploadProfilePicForm();
            form.setRole("Doctor"); // Set role as Doctor
            if (userName != null) {
                form.setAdminName(userName); // Use setAdminName method
            }
            if (userId != null) {
                form.setFileName(userId); // Use setFileName method for user ID
            }
            form.setLocationRelativeTo(this);
            form.setVisible(true);
            dispose();
        } catch (Exception e) {
            logger.warning("Could not open profile form: " + e.getMessage());
        }
    }

    private void btn_medicationActionPerformed(java.awt.event.ActionEvent evt) {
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
        } catch (Exception e) {
            logger.warning("Could not open medication form: " + e.getMessage());
        }
    }

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            // Navigate to hospital info page (using guest homepage as hospital info)
            frontend.guest.HomepageFrame form = new frontend.guest.HomepageFrame();
            form.setLocationRelativeTo(this);
            form.setVisible(true);
            dispose();
        } catch (Exception e) {
            logger.warning("Could not open hospital info: " + e.getMessage());
        }
    }

    private void btn_logoutActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            // Confirm logout
            int choice = javax.swing.JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE);
            
            if (choice == javax.swing.JOptionPane.YES_OPTION) {
                // Clear user data
                this.userId = null;
                this.userName = null;
                this.profilePicturePath = null;
                
                // Navigate to login page
                frontend.login.LoginFrame loginForm = new frontend.login.LoginFrame();
                loginForm.setLocationRelativeTo(this);
                loginForm.setVisible(true);
                dispose();
            }
        } catch (Exception e) {
            logger.warning("Could not logout: " + e.getMessage());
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
        java.awt.EventQueue.invokeLater(() -> new dashboardForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_medical;
    private javax.swing.JButton btn_medication;
    private javax.swing.JButton btn_profile;
    private javax.swing.JButton btn_records;
    private javax.swing.JButton jButton10;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_pending;
    private javax.swing.JLabel lbl_pendingno;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JPanel pnl_SearchBar;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_navigation;
    private javax.swing.JScrollPane pnl_table;
    private javax.swing.JTable tbl_prescription;
    // End of variables declaration//GEN-END:variables
}
