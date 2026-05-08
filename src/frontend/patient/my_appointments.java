/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.patient;

import backend.utility.FileHelper;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Aaron
 */
public class my_appointments extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(my_appointments.class.getName());
    
    // User data fields
    private String userId;
    private String userName;
    private String profilePicturePath;

    /**
     * Creates new form AssistanceForm
     */
    public my_appointments() {
        initComponents();
        setLocationRelativeTo(null);
        // Initialize empty table
        initializeEmptyTable();
    }
    
    /**
     * Initialize table with empty data and proper column headers
     */
    private void initializeEmptyTable() {
        String[] columnNames = {"Appointment ID", "Date & Time", "Purpose", "Status"};
        Object[][] emptyData = {};
        
        DefaultTableModel tableModel = new DefaultTableModel(emptyData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // All cells not editable
            }
        };
        
        tbl_prescription.setModel(tableModel);
        
        // Update table appearance
        tbl_prescription.setRowHeight(30);
        tbl_prescription.getTableHeader().setPreferredSize(new java.awt.Dimension(
            tbl_prescription.getTableHeader().getPreferredSize().width, 35
        ));
        tbl_prescription.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        tbl_prescription.getTableHeader().setBackground(new java.awt.Color(240, 240, 240));
    }
    
    /**
     * Set user ID
     * @param userId the user ID
     */
    public void setUserId(String userId) {
        this.userId = userId;
        System.out.println("DEBUG: my_appointments setUserId called with: " + userId);
        loadUserAppointments(); // Load appointments when user ID is set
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
     * Load appointments for the current user and update the table
     */
    private void loadUserAppointments() {
        System.out.println("DEBUG: loadUserAppointments called with userId: " + userId);
        if (userId == null) {
            System.out.println("DEBUG: userId is null, returning early");
            return;
        }
        
        try {
            // Read appointments from file
            String appointmentFilePath = FileHelper.getBaseDirectory() + "assistance/patient_appointment.txt";
            List<String> appointmentData = FileHelper.readDataToList(appointmentFilePath);
            System.out.println("DEBUG: Read " + appointmentData.size() + " lines from appointment file");
            
            // Filter appointments for current user
            List<String[]> userAppointments = new ArrayList<>();
            for (String line : appointmentData) {
                String[] parts = line.split("~");
                System.out.println("DEBUG: Processing line: " + line);
                System.out.println("DEBUG: Split into " + parts.length + " parts");
                if (parts.length >= 6) {
                    System.out.println("DEBUG: Comparing userId '" + userId + "' with parts[1] '" + parts[1] + "'");
                    if (parts[1].equals(userId)) {
                        System.out.println("DEBUG: Match found! Adding appointment: " + parts[0]);
                        userAppointments.add(parts);
                    }
                }
            }
            
            System.out.println("DEBUG: Found " + userAppointments.size() + " appointments for user " + userId);
            
            // Update table with filtered appointments
            updateAppointmentTable(userAppointments);
            
        } catch (Exception e) {
            System.out.println("DEBUG: Error loading appointments: " + e.getMessage());
            logger.warning("Error loading appointments: " + e.getMessage());
        }
    }
    
    /**
     * Update the appointment table with user appointments
     * @param appointments List of appointment data arrays
     */
    private void updateAppointmentTable(List<String[]> appointments) {
        // Define column names
        String[] columnNames = {"Appointment ID", "Date & Time", "Purpose", "Status"};
        
        // Create table data
        Object[][] tableData = new Object[appointments.size()][4];
        for (int i = 0; i < appointments.size(); i++) {
            String[] appointment = appointments.get(i);
            tableData[i][0] = appointment[0]; // Appointment ID
            tableData[i][1] = appointment[3]; // Date & Time
            tableData[i][2] = appointment[4]; // Purpose
            tableData[i][3] = appointment[5]; // Status
        }
        
        // Create and set new table model
        DefaultTableModel tableModel = new DefaultTableModel(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // All cells not editable
            }
        };
        
        tbl_prescription.setModel(tableModel);
        
        // Update table appearance
        tbl_prescription.setRowHeight(30);
        tbl_prescription.getTableHeader().setPreferredSize(new java.awt.Dimension(
            tbl_prescription.getTableHeader().getPreferredSize().width, 35
        ));
        tbl_prescription.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        tbl_prescription.getTableHeader().setBackground(new java.awt.Color(240, 240, 240));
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
        btn_dispense = new javax.swing.JButton();
        btn_ViewDetails = new javax.swing.JButton();
        btn_ViewDetails1 = new javax.swing.JButton();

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

        jButton7.setBackground(new java.awt.Color(107, 181, 255));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(0, 58, 117));
        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/prescription.png"))); // NOI18N
        jButton7.setText("My Appointments ");
        jButton7.setBorder(null);
        jButton7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(54, 152, 254));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/inventory.png"))); // NOI18N
        jButton8.setText("My Records           ");
        jButton8.setBorder(null);
        jButton8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_myRecordsActionPerformed(evt);
            }
        });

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
    lbl_title.setText("My Appointments");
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
    txt_search.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyReleased(java.awt.event.KeyEvent evt) {
            performSearch();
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
    btn_refresh.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_refreshActionPerformed(evt);
        }
    });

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

    btn_dispense.setBackground(new java.awt.Color(64, 157, 255));
    btn_dispense.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_dispense.setForeground(new java.awt.Color(255, 255, 255));
    btn_dispense.setText("Book");
    btn_dispense.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_dispense.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_dispenseActionPerformed(evt);
        }
    });

    btn_ViewDetails.setBackground(new java.awt.Color(255, 204, 102));
    btn_ViewDetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_ViewDetails.setForeground(new java.awt.Color(255, 255, 255));
    btn_ViewDetails.setText("Edit");
    btn_ViewDetails.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_ViewDetails.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_ViewDetails.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_ViewDetailsActionPerformed(evt);
        }
    });

    btn_ViewDetails1.setBackground(new java.awt.Color(255, 51, 0));
    btn_ViewDetails1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_ViewDetails1.setForeground(new java.awt.Color(255, 255, 255));
    btn_ViewDetails1.setText("Cancel");
    btn_ViewDetails1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_ViewDetails.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_ViewDetails1.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_ViewDetails1ActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
    pnl_background.setLayout(pnl_backgroundLayout);
    pnl_backgroundLayout.setHorizontalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addComponent(pnl_navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(32, 32, 32)
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addComponent(pnl_SearchBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_table, javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnl_backgroundLayout.createSequentialGroup()
                    .addComponent(btn_ViewDetails1, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(btn_ViewDetails)
                    .addGap(18, 18, 18)
                    .addComponent(btn_dispense, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(lbl_title, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btn_dispense, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_ViewDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_ViewDetails1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        performSearch();
    }//GEN-LAST:event_txt_searchActionPerformed
    
    /**
     * Perform search on appointments
     */
    private void performSearch() {
        String searchText = txt_search.getText().toLowerCase().trim();
        
        if (searchText.isEmpty()) {
            // If search is empty, show all appointments
            loadUserAppointments();
            return;
        }
        
        if (userId == null) {
            return;
        }
        
        try {
            // Read appointments from file
            String appointmentFilePath = FileHelper.getBaseDirectory() + "assistance/patient_appointment.txt";
            List<String> appointmentData = FileHelper.readDataToList(appointmentFilePath);
            
            // Filter appointments for current user and search criteria
            List<String[]> filteredAppointments = new ArrayList<>();
            for (String line : appointmentData) {
                String[] parts = line.split("~");
                if (parts.length >= 6 && parts[1].equals(userId)) {
                    // Check if any field contains the search text
                    boolean matches = parts[0].toLowerCase().contains(searchText) || // Appointment ID
                                    parts[3].toLowerCase().contains(searchText) || // Date & Time
                                    parts[4].toLowerCase().contains(searchText) || // Purpose
                                    parts[5].toLowerCase().contains(searchText);   // Status
                    
                    if (matches) {
                        filteredAppointments.add(parts);
                    }
                }
            }
            
            // Update table with filtered results
            updateAppointmentTable(filteredAppointments);
            
        } catch (Exception e) {
            logger.warning("Error searching appointments: " + e.getMessage());
        }
    }

    private void btn_dispenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispenseActionPerformed
        bookNewAppointment();
    }//GEN-LAST:event_btn_dispenseActionPerformed

    private void btn_ViewDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ViewDetailsActionPerformed
        editSelectedAppointment();
    }//GEN-LAST:event_btn_ViewDetailsActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void btn_ViewDetails1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ViewDetails1ActionPerformed
        cancelSelectedAppointment();
    }//GEN-LAST:event_btn_ViewDetails1ActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
        // Refresh appointments table
        loadUserAppointments();
    }//GEN-LAST:event_btn_refreshActionPerformed

    /**
     * Book a new appointment for the patient
     */
    private void bookNewAppointment() {
        if (userId == null) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "User ID not set. Please login again.", 
                "Error", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Create input dialog for appointment details
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(2, 2, 5, 5));
        
        // Date input
        javax.swing.JTextField dateField = new javax.swing.JTextField();
        dateField.setText("2025-09-15 10:00"); // Default format
        panel.add(new javax.swing.JLabel("Date & Time (YYYY-MM-DD HH:MM):"));
        panel.add(dateField);
        
        // Purpose input
        javax.swing.JTextField purposeField = new javax.swing.JTextField();
        panel.add(new javax.swing.JLabel("Purpose:"));
        panel.add(purposeField);
        
        int result = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            panel, 
            "Book New Appointment", 
            javax.swing.JOptionPane.OK_CANCEL_OPTION,
            javax.swing.JOptionPane.PLAIN_MESSAGE
        );
        
        if (result == javax.swing.JOptionPane.OK_OPTION) {
            String dateTime = dateField.getText().trim();
            String purpose = purposeField.getText().trim();
            String status = "Pending"; // Default status for patient bookings
            
            if (dateTime.isEmpty() || purpose.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Please fill in all fields.", 
                    "Validation Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                // Generate new appointment ID
                String appointmentId = generateNewAppointmentId();
                
                // Create new appointment entry
                String newAppointment = String.format("%s~%s~%s~%s~%s~%s",
                    appointmentId, userId, userName, dateTime, purpose, status);
                
                // Write to file
                String appointmentFilePath = FileHelper.getBaseDirectory() + "assistance/patient_appointment.txt";
                List<String> existingData = FileHelper.readAllLinesToList(appointmentFilePath);
                existingData.add(newAppointment);
                FileHelper.editAndOverwriteFile(appointmentFilePath, existingData);
                
                // Refresh the table
                loadUserAppointments();
                
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Appointment booked successfully!\nAppointment ID: " + appointmentId, 
                    "Success", 
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                logger.warning("Error booking appointment: " + e.getMessage());
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Error booking appointment: " + e.getMessage(), 
                    "Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Generate a new unique appointment ID
     * @return new appointment ID
     */
    private String generateNewAppointmentId() {
        try {
            String appointmentFilePath = FileHelper.getBaseDirectory() + "assistance/patient_appointment.txt";
            List<String> appointmentData = FileHelper.readDataToList(appointmentFilePath);
            
            int maxId = 0;
            for (String line : appointmentData) {
                String[] parts = line.split("~");
                if (parts.length > 0) {
                    String idStr = parts[0].replace("APT", "");
                    try {
                        int id = Integer.parseInt(idStr);
                        maxId = Math.max(maxId, id);
                    } catch (NumberFormatException e) {
                        // Skip invalid IDs
                    }
                }
            }
            
            return String.format("APT%03d", maxId + 1);
            
        } catch (Exception e) {
            logger.warning("Error generating appointment ID: " + e.getMessage());
            return "APT001";
        }
    }

    /**
     * Edit the selected appointment
     */
    private void editSelectedAppointment() {
        int selectedRow = tbl_prescription.getSelectedRow();
        
        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Please select an appointment to edit.", 
                "No Selection", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Get selected appointment data
        String appointmentId = (String) tbl_prescription.getValueAt(selectedRow, 0);
        String currentDateTime = (String) tbl_prescription.getValueAt(selectedRow, 1);
        String currentPurpose = (String) tbl_prescription.getValueAt(selectedRow, 2);
        String currentStatus = (String) tbl_prescription.getValueAt(selectedRow, 3);
        
        // Check if appointment can be edited (only Pending appointments)
        if (!"Pending".equals(currentStatus)) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Only pending appointments can be edited.", 
                "Cannot Edit", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Create edit dialog
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(2, 2, 5, 5));
        
        // Date input with current value
        javax.swing.JTextField dateField = new javax.swing.JTextField();
        dateField.setText(currentDateTime);
        panel.add(new javax.swing.JLabel("Date & Time (YYYY-MM-DD HH:MM):"));
        panel.add(dateField);
        
        // Purpose input with current value
        javax.swing.JTextField purposeField = new javax.swing.JTextField();
        purposeField.setText(currentPurpose);
        panel.add(new javax.swing.JLabel("Purpose:"));
        panel.add(purposeField);
        
        int result = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            panel, 
            "Edit Appointment - " + appointmentId, 
            javax.swing.JOptionPane.OK_CANCEL_OPTION,
            javax.swing.JOptionPane.PLAIN_MESSAGE
        );
        
        if (result == javax.swing.JOptionPane.OK_OPTION) {
            String newDateTime = dateField.getText().trim();
            String newPurpose = purposeField.getText().trim();
            
            if (newDateTime.isEmpty() || newPurpose.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Please fill in all fields.", 
                    "Validation Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                // Read all appointments
                String appointmentFilePath = FileHelper.getBaseDirectory() + "assistance/patient_appointment.txt";
                List<String> allAppointments = FileHelper.readAllLinesToList(appointmentFilePath);
                
                // Find and update the appointment
                for (int i = 0; i < allAppointments.size(); i++) {
                    String line = allAppointments.get(i);
                    String[] parts = line.split("~");
                    
                    if (parts.length >= 6 && parts[0].equals(appointmentId)) {
                        // Update the appointment with new data
                        String updatedAppointment = String.format("%s~%s~%s~%s~%s~%s",
                            parts[0], parts[1], parts[2], newDateTime, newPurpose, parts[5]);
                        allAppointments.set(i, updatedAppointment);
                        break;
                    }
                }
                
                // Save updated appointments
                FileHelper.editAndOverwriteFile(appointmentFilePath, allAppointments);
                
                // Refresh the table
                loadUserAppointments();
                
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Appointment updated successfully!", 
                    "Success", 
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                logger.warning("Error updating appointment: " + e.getMessage());
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Error updating appointment: " + e.getMessage(), 
                    "Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Cancel the selected appointment
     */
    private void cancelSelectedAppointment() {
        int selectedRow = tbl_prescription.getSelectedRow();
        
        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Please select an appointment to cancel.", 
                "No Selection", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Get selected appointment data
        String appointmentId = (String) tbl_prescription.getValueAt(selectedRow, 0);
        String currentStatus = (String) tbl_prescription.getValueAt(selectedRow, 3);
        
        // Check if appointment can be cancelled
        if ("Cancelled by Patient".equals(currentStatus)) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "This appointment is already cancelled.", 
                "Already Cancelled", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Confirm cancellation
        int result = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            "Are you sure you want to cancel appointment " + appointmentId + "?", 
            "Confirm Cancellation", 
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.QUESTION_MESSAGE
        );
        
        if (result == javax.swing.JOptionPane.YES_OPTION) {
            try {
                // Read all appointments
                String appointmentFilePath = FileHelper.getBaseDirectory() + "assistance/patient_appointment.txt";
                List<String> allAppointments = FileHelper.readAllLinesToList(appointmentFilePath);
                
                // Find and update the appointment status
                for (int i = 0; i < allAppointments.size(); i++) {
                    String line = allAppointments.get(i);
                    String[] parts = line.split("~");
                    
                    if (parts.length >= 6 && parts[0].equals(appointmentId)) {
                        // Update the appointment status to "Cancelled by Patient"
                        String cancelledAppointment = String.format("%s~%s~%s~%s~%s~%s",
                            parts[0], parts[1], parts[2], parts[3], parts[4], "Cancelled by Patient");
                        allAppointments.set(i, cancelledAppointment);
                        break;
                    }
                }
                
                // Save updated appointments
                FileHelper.editAndOverwriteFile(appointmentFilePath, allAppointments);
                
                // Refresh the table
                loadUserAppointments();
                
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Appointment " + appointmentId + " has been cancelled successfully.", 
                    "Cancelled", 
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                logger.warning("Error cancelling appointment: " + e.getMessage());
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Error cancelling appointment: " + e.getMessage(), 
                    "Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Navigate to patient dashboard
     */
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

    private void btn_myRecordsActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            view_report viewReport = new view_report();
            if (userId != null) {
                viewReport.setUserId(userId);
            }
            if (userName != null) {
                viewReport.setUserName(userName);
            }
            if (profilePicturePath != null) {
                viewReport.setProfilePicture(profilePicturePath);
            }
            viewReport.setLocationRelativeTo(this);
            viewReport.setVisible(true);
            dispose();
        } catch (Exception e) {
            logger.warning("Could not open view report: " + e.getMessage());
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
        java.awt.EventQueue.invokeLater(() -> new my_appointments().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_ViewDetails;
    private javax.swing.JButton btn_ViewDetails1;
    private javax.swing.JButton btn_activity;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_dispense;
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
