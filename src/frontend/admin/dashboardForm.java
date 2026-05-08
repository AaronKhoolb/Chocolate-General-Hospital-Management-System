/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.admin;

import frontend.guest.HomepageFrame;
import backend.models.SessionContext;
import backend.utility.IconHelper;
import backend.utility.FileHelper;
import java.util.List;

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
    private String role;
    
    /**
     * Creates new form AssistanceForm
     */
    public dashboardForm() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        // Update sidebar name from SessionContext
        try {
            String currentUserName = backend.models.SessionContext.getUserName();
            if (currentUserName != null && !currentUserName.trim().isEmpty()) {
                lbl_name.setText(currentUserName);
            }
        } catch (Exception ignore) {}

        this.role = backend.models.SessionContext.getRole();
        setProfilePicture(backend.models.SessionContext.getProfilePicture());
        
        lbl_LastLogin.setText("Last Login: " + SessionContext.getLastLoginDT());
        
        initGetInfo();
        initAssistance();
        initInventory();
        initUser();
        initProgram();
        initActivity();
        initProfile();
    }
    
    private void initGetInfo() {
        AssistanceForm Assistance = new AssistanceForm();
        Assistance.setVisible(true);
        Assistance.dispose();

        InventoryForm Inventory = new InventoryForm();
        Inventory.setVisible(true);
        Inventory.dispose();
        
        UserManagementForm User = new UserManagementForm();
        User.setVisible(true);
        User.dispose();
    }
    
    private void initProgram() {
        List<String> program = FileHelper.readDataToList("src/assets/data/Program/Participants.txt");
        int size = program.size();
        
        lbl_ExpiringNo14.setText(String.valueOf(size));
    }
    
    private void initUser() {
        jLabel1.setIcon(IconHelper.resizeIcon(IconHelper.getParticipantsIcon(), 40, 40));
        jLabel3.setIcon(IconHelper.resizeIcon(IconHelper.getdefaultDoctorIcon(), 40, 40));
        jLabel4.setIcon(IconHelper.resizeIcon(IconHelper.getdefaultPatientIcon(), 40, 40));
        
        lbl_ExpiringNo2.setText(UserManagementForm.getdTotalDoc());
        lbl_ExpiringNo3.setText(UserManagementForm.getdTotalPatient());
        
        int Doc = Integer.parseInt(UserManagementForm.getdTotalDoc());
        int Patient = Integer.parseInt(UserManagementForm.getdTotalPatient());
        int Total = Doc + Patient;
        lbl_ExpiringNo.setText(String.valueOf(Total));
    }
    
    private void initInventory() {
        lbl_ExpiringNo10.setText(InventoryForm.getdExpiringNo());
        lbl_ExpiringNo9.setText(InventoryForm.getdLowStockNo());
        lbl_ExpiringNo13.setText(InventoryForm.getdTotalValue());
    }
    
    private void initAssistance() {
        lbl_ExpiringNo4.setText(AssistanceForm.getPendingNo());
    }
    
    private void initActivity() {
        // Read Admin_log.txt using FileHelper
        List<String> logData = FileHelper.readDataToList("src/assets/data/log/Admin_log.txt");
        
        // Get current admin name from SessionContext
        String currentAdminName = SessionContext.getUserName();
        
        // Create a list to store activities for this admin
        javax.swing.DefaultListModel<String> listModel = new javax.swing.DefaultListModel<>();
        
        // Skip header line and process log entries
        for (int i = 1; i < logData.size(); i++) {
            String line = logData.get(i);
            if (line != null && !line.trim().isEmpty()) {
                String[] parts = line.split("~");
                if (parts.length >= 4) {
                    String adminName = parts[2]; // Admin name is the 3rd field
                    String activity = parts[3];  // Activity is the 4th field
                    
                    // Check if this activity belongs to current admin
                    if (currentAdminName != null && currentAdminName.equals(adminName)) {
                        listModel.addElement(activity);
                    }
                }
            }
        }
        
        // Set the model to jList1
        jList1.setModel(listModel);
    }
    
    private void initProfile() {
        // Read Admin.txt using FileHelper
        List<String> adminData = FileHelper.readDataToList("src/assets/data/user/Admin.txt");
        
        // Get current admin name from SessionContext
        String currentAdminName = SessionContext.getUserName();
        
        // Skip header line and find matching admin
        for (int i = 1; i < adminData.size(); i++) {
            String line = adminData.get(i);
            if (line != null && !line.trim().isEmpty()) {
                String[] parts = line.split("~");
                if (parts.length >= 12) {
                    String name = parts[3];     // Name is the 4th field
                    String ic = parts[4];       // IC is the 5th field
                    String email = parts[5];    // Email is the 6th field
                    String phone = parts[6];    // Phone is the 7th field
                    String address = parts[7];  // Address is the 8th field
                    
                    // Check if this is the current admin
                    if (currentAdminName != null && currentAdminName.equals(name)) {
                        // Set the profile information
                        lbl_ExpiringSoon10.setText("Name: " + name);
                        lbl_ExpiringSoon11.setText("IC: " + ic);
                        lbl_ExpiringSoon12.setText("Email: " + email);
                        lbl_ExpiringSoon13.setText("Phone Number: " + phone);
                        lbl_ExpiringSoon23.setText("<html>" + address + "</html>");
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Set role for this dashboard (e.g., Admin or Superuser)
     */
    public void setRole(String role) {
        this.role = role;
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
        // Share current admin name globally for logging
        backend.models.inventory.InventoryService.setCurrentAdminName(userName);
    }
    
    /**
     * Set profile picture and update UI
     * @param profilePicturePath the profile picture path
     */
    public void setProfilePicture(String profilePicturePath) {
        this.profilePicturePath = profilePicturePath;
        if (btn_profile != null) {
            try {
                javax.swing.ImageIcon profileIcon;
                if ("Superuser" != null && "Superuser".equals(this.role)) {
                    // Use dedicated superuser icon
                    profileIcon = backend.utility.IconHelper.getSuperuserIcon();
                } else {
                    // Extract filename from path if needed
                    String fileName = profilePicturePath;
                    if (fileName != null && (fileName.contains("/") || fileName.contains("\\"))) {
                        fileName = fileName.substring(fileName.lastIndexOf("/") + 1);
                        fileName = fileName.substring(fileName.lastIndexOf("\\") + 1);
                    }
                    // Use IconHelper.getAdminIcon for Admin dashboard
                    profileIcon = backend.utility.IconHelper.getAdminIcon(fileName);
                }
                javax.swing.ImageIcon resizedIcon = backend.utility.IconHelper.resizeIcon(profileIcon, 85, 85);
                btn_profile.setIcon(resizedIcon);
           } catch (Exception e) {
               logger.warning("Could not load profile picture: " + e.getMessage());
               // Use default admin icon if loading fails
               javax.swing.ImageIcon defaultIcon = ("Superuser" != null && "Superuser".equals(this.role))
                       ? backend.utility.IconHelper.getSuperuserIcon()
                       : backend.utility.IconHelper.getdefaultAdminIcon();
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
        btn_assistance = new javax.swing.JButton();
        btn_inventory = new javax.swing.JButton();
        btn_UserManagement = new javax.swing.JButton();
        btn_HealthcarePrograms = new javax.swing.JButton();
        btn_activity = new javax.swing.JButton();
        btn_logout = new javax.swing.JButton();
        btn_HospitalInfo = new javax.swing.JButton();
        lbl_title = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        pnl_services = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lbl_ExpiringSoon = new javax.swing.JLabel();
        lbl_ExpiringNo = new javax.swing.JLabel();
        lbl_ExpiringSoon2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lbl_ExpiringNo2 = new javax.swing.JLabel();
        lbl_ExpiringNo3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lbl_ExpiringSoon3 = new javax.swing.JLabel();
        btn_dispense3 = new javax.swing.JButton();
        lbl_ExpiringSoon4 = new javax.swing.JLabel();
        pnl_services1 = new javax.swing.JPanel();
        lbl_ExpiringSoon5 = new javax.swing.JLabel();
        lbl_ExpiringNo4 = new javax.swing.JLabel();
        btn_dispense = new javax.swing.JButton();
        pnl_services3 = new javax.swing.JPanel();
        lbl_ExpiringNo10 = new javax.swing.JLabel();
        lbl_ExpiringSoon15 = new javax.swing.JLabel();
        lbl_LowStockItems = new javax.swing.JLabel();
        lbl_ExpiringNo9 = new javax.swing.JLabel();
        lbl_ExpiringSoon16 = new javax.swing.JLabel();
        lbl_ExpiringNo13 = new javax.swing.JLabel();
        btn_dispense1 = new javax.swing.JButton();
        btn_dispense7 = new javax.swing.JButton();
        lbl_ExpiringSoon14 = new javax.swing.JLabel();
        lbl_ExpiringSoon17 = new javax.swing.JLabel();
        pnl_services4 = new javax.swing.JPanel();
        lbl_ExpiringSoon18 = new javax.swing.JLabel();
        lbl_ExpiringNo14 = new javax.swing.JLabel();
        btn_dispense4 = new javax.swing.JButton();
        lbl_ExpiringSoon19 = new javax.swing.JLabel();
        lbl_ExpiringSoon20 = new javax.swing.JLabel();
        pnl_services5 = new javax.swing.JPanel();
        btn_dispense5 = new javax.swing.JButton();
        lbl_LastLogin = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        pnl_services6 = new javax.swing.JPanel();
        btn_dispense6 = new javax.swing.JButton();
        lbl_ExpiringSoon10 = new javax.swing.JLabel();
        lbl_ExpiringSoon11 = new javax.swing.JLabel();
        lbl_ExpiringSoon12 = new javax.swing.JLabel();
        lbl_ExpiringSoon13 = new javax.swing.JLabel();
        lbl_ExpiringSoon22 = new javax.swing.JLabel();
        lbl_ExpiringSoon23 = new javax.swing.JLabel();
        lbl_ExpiringSoon21 = new javax.swing.JLabel();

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
        btn_dashboard.setText("Dashboard                  ");
        btn_dashboard.setBorder(null);
        btn_dashboard.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btn_profile.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user.png"))); // NOI18N
        btn_profile.setBorder(null);
        btn_profile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_profile.setOpaque(true);
        btn_profile.putClientProperty("FlatLaf.style", "arc:40");

        btn_assistance.setBackground(new java.awt.Color(54, 152, 254));
        btn_assistance.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_assistance.setForeground(new java.awt.Color(255, 255, 255));
        btn_assistance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/prescription.png"))); // NOI18N
        btn_assistance.setText("Assistance                   ");
        btn_assistance.setBorder(null);
        btn_assistance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_assistance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_assistanceActionPerformed(evt);
            }
        });

        btn_inventory.setBackground(new java.awt.Color(54, 152, 254));
        btn_inventory.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_inventory.setForeground(new java.awt.Color(255, 255, 255));
        btn_inventory.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/inventory.png"))); // NOI18N
        btn_inventory.setText("Inventory                   ");
        btn_inventory.setBorder(null);
        btn_inventory.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_inventory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_inventoryActionPerformed(evt);
            }
        });

        btn_UserManagement.setBackground(new java.awt.Color(54, 152, 254));
        btn_UserManagement.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_UserManagement.setForeground(new java.awt.Color(255, 255, 255));
        btn_UserManagement.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user_management.png"))); // NOI18N
        btn_UserManagement.setText("User Management     ");
        btn_UserManagement.setBorder(null);
        btn_UserManagement.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_UserManagement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_UserManagementActionPerformed(evt);
            }
        });

        btn_HealthcarePrograms.setBackground(new java.awt.Color(54, 152, 254));
        btn_HealthcarePrograms.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_HealthcarePrograms.setForeground(new java.awt.Color(255, 255, 255));
        btn_HealthcarePrograms.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/HealthcareProgram.png"))); // NOI18N
        btn_HealthcarePrograms.setText("Healthcare Programs");
        btn_HealthcarePrograms.setBorder(null);
        btn_HealthcarePrograms.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_HealthcarePrograms.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_HealthcareProgramsActionPerformed(evt);
            }
        });

        btn_activity.setBackground(new java.awt.Color(102, 102, 102));
        btn_activity.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_activity.setForeground(new java.awt.Color(255, 255, 255));
        btn_activity.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/clock.png"))); // NOI18N
        btn_activity.setText("My Activity");
        btn_activity.setBorder(null);
        btn_activity.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_activity.setPreferredSize(new java.awt.Dimension(88, 20));
        btn_activity.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_activity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_activityActionPerformed(evt);
            }
        });

        btn_logout.setBackground(new java.awt.Color(220, 93, 93));
        btn_logout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_logout.setForeground(new java.awt.Color(255, 255, 255));
        btn_logout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/logout.png"))); // NOI18N
        btn_logout.setText("Logout");
        btn_logout.setBorder(null);
        btn_logout.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_logout.setPreferredSize(new java.awt.Dimension(88, 20));
        btn_logout.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_logoutActionPerformed(evt);
            }
        });

        btn_HospitalInfo.setBackground(new java.awt.Color(54, 152, 254));
        btn_HospitalInfo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_HospitalInfo.setForeground(new java.awt.Color(255, 255, 255));
        btn_HospitalInfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/info.png"))); // NOI18N
        btn_HospitalInfo.setText("Hospital Info             ");
        btn_HospitalInfo.setBorder(null);
        btn_HospitalInfo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_HospitalInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_HospitalInfoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_navigationLayout = new javax.swing.GroupLayout(pnl_navigation);
        pnl_navigation.setLayout(pnl_navigationLayout);
        pnl_navigationLayout.setHorizontalGroup(
            pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_name, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_dashboard, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_assistance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
            .addComponent(btn_inventory, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_UserManagement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_HealthcarePrograms, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_HospitalInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addComponent(btn_assistance, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_inventory, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_UserManagement, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_HealthcarePrograms, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_HospitalInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_activity, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lbl_title.setText("Dashboard");
        lbl_title.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jPanel1.setBackground(new java.awt.Color(248, 252, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(868, 600));

        pnl_services.setBackground(new java.awt.Color(224, 240, 253));
        pnl_services.putClientProperty("FlatLaf.style", "arc: 30;");

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_ExpiringSoon.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_ExpiringSoon.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon.setText("TOTAL USER");

        lbl_ExpiringNo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo.setText("99");
        lbl_ExpiringNo.setToolTipText("");
        lbl_ExpiringNo.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ExpiringSoon2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_ExpiringSoon2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon2.setText("TOTAL DOCTOR");

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_ExpiringNo2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo2.setText("99");
        lbl_ExpiringNo2.setToolTipText("");
        lbl_ExpiringNo2.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ExpiringNo3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo3.setText("99");
        lbl_ExpiringNo3.setToolTipText("");
        lbl_ExpiringNo3.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_ExpiringSoon3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_ExpiringSoon3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon3.setText("TOTAL PATIENT");

        btn_dispense3.setBackground(new java.awt.Color(64, 157, 255));
        btn_dispense3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_dispense3.setForeground(new java.awt.Color(255, 255, 255));
        btn_dispense3.setText("Go Manage");
        btn_dispense3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_dispense3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dispense3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_servicesLayout = new javax.swing.GroupLayout(pnl_services);
        pnl_services.setLayout(pnl_servicesLayout);
        pnl_servicesLayout.setHorizontalGroup(
            pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_servicesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btn_dispense3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnl_servicesLayout.createSequentialGroup()
                        .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_servicesLayout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lbl_ExpiringSoon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lbl_ExpiringNo, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lbl_ExpiringSoon2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbl_ExpiringNo2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lbl_ExpiringSoon3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbl_ExpiringNo3, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnl_servicesLayout.setVerticalGroup(
            pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_servicesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_servicesLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lbl_ExpiringSoon)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_ExpiringNo))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_servicesLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lbl_ExpiringSoon2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_ExpiringNo2))
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnl_servicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_servicesLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lbl_ExpiringSoon3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_ExpiringNo3))
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_dispense3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lbl_ExpiringSoon4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ExpiringSoon4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon4.setText("Inventory");

        pnl_services1.setBackground(new java.awt.Color(224, 240, 253));
        pnl_services1.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_ExpiringSoon5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_ExpiringSoon5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon5.setText("PENDING PRESCRIPTION");

        lbl_ExpiringNo4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo4.setText("99");
        lbl_ExpiringNo4.setToolTipText("");
        lbl_ExpiringNo4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_dispense.setBackground(new java.awt.Color(64, 157, 255));
        btn_dispense.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_dispense.setForeground(new java.awt.Color(255, 255, 255));
        btn_dispense.setText("Dispense Now");
        btn_dispense.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_dispense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dispenseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_services1Layout = new javax.swing.GroupLayout(pnl_services1);
        pnl_services1.setLayout(pnl_services1Layout);
        pnl_services1Layout.setHorizontalGroup(
            pnl_services1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_services1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_services1Layout.createSequentialGroup()
                        .addGroup(pnl_services1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbl_ExpiringNo4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_ExpiringSoon5))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btn_dispense, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_services1Layout.setVerticalGroup(
            pnl_services1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_ExpiringSoon5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringNo4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_dispense, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnl_services3.setBackground(new java.awt.Color(224, 240, 253));
        pnl_services3.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_ExpiringNo10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo10.setText("99");
        lbl_ExpiringNo10.setToolTipText("");
        lbl_ExpiringNo10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ExpiringSoon15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_ExpiringSoon15.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringSoon15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/inventory/time.png"))); // NOI18N
        lbl_ExpiringSoon15.setText("EXPIRING SOON");

        lbl_LowStockItems.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_LowStockItems.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_LowStockItems.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/inventory/down.png"))); // NOI18N
        lbl_LowStockItems.setText("LOW STOCK ITEMS");

        lbl_ExpiringNo9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo9.setText("99");
        lbl_ExpiringNo9.setToolTipText("");
        lbl_ExpiringNo9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ExpiringSoon16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_ExpiringSoon16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon16.setText("TOTAL VALUE OF STOCK");

        lbl_ExpiringNo13.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_ExpiringNo13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo13.setText("99");
        lbl_ExpiringNo13.setToolTipText("");
        lbl_ExpiringNo13.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_dispense1.setBackground(new java.awt.Color(64, 157, 255));
        btn_dispense1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_dispense1.setForeground(new java.awt.Color(255, 255, 255));
        btn_dispense1.setText("View Stock Report");
        btn_dispense1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_dispense1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dispense1ActionPerformed(evt);
            }
        });

        btn_dispense7.setBackground(new java.awt.Color(64, 157, 255));
        btn_dispense7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_dispense7.setForeground(new java.awt.Color(255, 255, 255));
        btn_dispense7.setText("Manage Inventory");
        btn_dispense7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_dispense7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dispense7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_services3Layout = new javax.swing.GroupLayout(pnl_services3);
        pnl_services3.setLayout(pnl_services3Layout);
        pnl_services3Layout.setHorizontalGroup(
            pnl_services3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_services3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_services3Layout.createSequentialGroup()
                        .addGroup(pnl_services3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_ExpiringSoon15)
                            .addComponent(lbl_LowStockItems))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(lbl_ExpiringSoon16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_services3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(pnl_services3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_ExpiringNo9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_ExpiringNo10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(btn_dispense1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ExpiringNo13, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_dispense7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_services3Layout.setVerticalGroup(
            pnl_services3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_ExpiringSoon15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringNo10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_LowStockItems)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringNo9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_ExpiringSoon16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringNo13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_dispense7, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_dispense1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
        );

        lbl_ExpiringSoon14.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ExpiringSoon14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon14.setText("Assitance");

        lbl_ExpiringSoon17.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ExpiringSoon17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon17.setText("User Management");

        pnl_services4.setBackground(new java.awt.Color(224, 240, 253));
        pnl_services4.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_ExpiringSoon18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_ExpiringSoon18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon18.setText("TOTAL PARTICIPANTS");

        lbl_ExpiringNo14.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo14.setText("99");
        lbl_ExpiringNo14.setToolTipText("");
        lbl_ExpiringNo14.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_dispense4.setBackground(new java.awt.Color(64, 157, 255));
        btn_dispense4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_dispense4.setForeground(new java.awt.Color(255, 255, 255));
        btn_dispense4.setText("View More");
        btn_dispense4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_dispense4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dispense4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_services4Layout = new javax.swing.GroupLayout(pnl_services4);
        pnl_services4.setLayout(pnl_services4Layout);
        pnl_services4Layout.setHorizontalGroup(
            pnl_services4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_services4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_dispense4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnl_services4Layout.createSequentialGroup()
                        .addGroup(pnl_services4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbl_ExpiringNo14, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_ExpiringSoon18))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_services4Layout.setVerticalGroup(
            pnl_services4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_ExpiringSoon18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringNo14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_dispense4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lbl_ExpiringSoon19.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ExpiringSoon19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon19.setText("Healthcare Program");

        lbl_ExpiringSoon20.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ExpiringSoon20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon20.setText("My Activity");

        pnl_services5.setBackground(new java.awt.Color(224, 240, 253));
        pnl_services5.putClientProperty("FlatLaf.style", "arc: 30;");

        btn_dispense5.setBackground(new java.awt.Color(64, 157, 255));
        btn_dispense5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_dispense5.setForeground(new java.awt.Color(255, 255, 255));
        btn_dispense5.setText("View All");
        btn_dispense5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_dispense5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dispense5ActionPerformed(evt);
            }
        });

        lbl_LastLogin.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_LastLogin.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_LastLogin.setText("Last Login: 2025-09-04 12:14:41");

        jScrollPane2.putClientProperty("FlatLaf.style", "arc: 30;");

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jList1.setFixedCellHeight(23);
        jList1.putClientProperty("FlatLaf.style", "selectionArc: 8;");
        jScrollPane2.setViewportView(jList1);

        javax.swing.GroupLayout pnl_services5Layout = new javax.swing.GroupLayout(pnl_services5);
        pnl_services5.setLayout(pnl_services5Layout);
        pnl_services5Layout.setHorizontalGroup(
            pnl_services5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_services5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(btn_dispense5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_services5Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lbl_LastLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnl_services5Layout.setVerticalGroup(
            pnl_services5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_LastLogin)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_dispense5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pnl_services6.setBackground(new java.awt.Color(224, 240, 253));
        pnl_services6.putClientProperty("FlatLaf.style", "arc: 30;");

        btn_dispense6.setBackground(new java.awt.Color(64, 157, 255));
        btn_dispense6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_dispense6.setForeground(new java.awt.Color(255, 255, 255));
        btn_dispense6.setText("Go Profile");
        btn_dispense6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_dispense.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_dispense6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dispense6ActionPerformed(evt);
            }
        });

        lbl_ExpiringSoon10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ExpiringSoon10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon10.setText("Name: ");

        lbl_ExpiringSoon11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ExpiringSoon11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon11.setText("IC: ");

        lbl_ExpiringSoon12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ExpiringSoon12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon12.setText("Email: ");

        lbl_ExpiringSoon13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ExpiringSoon13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon13.setText("Phone Number: ");

        lbl_ExpiringSoon22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ExpiringSoon22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon22.setText("Address:");

        lbl_ExpiringSoon23.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ExpiringSoon23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon23.setText("Address:");
        lbl_ExpiringSoon23.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_services6Layout = new javax.swing.GroupLayout(pnl_services6);
        pnl_services6.setLayout(pnl_services6Layout);
        pnl_services6Layout.setHorizontalGroup(
            pnl_services6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_services6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_dispense6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ExpiringSoon10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ExpiringSoon11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ExpiringSoon12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ExpiringSoon13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ExpiringSoon22, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ExpiringSoon23, javax.swing.GroupLayout.DEFAULT_SIZE, 291, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_services6Layout.setVerticalGroup(
            pnl_services6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_services6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_ExpiringSoon10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringSoon11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringSoon12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringSoon13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringSoon22)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringSoon23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_dispense6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        lbl_ExpiringSoon21.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ExpiringSoon21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ExpiringSoon21.setText("My Profile");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_ExpiringSoon20)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_ExpiringSoon14)
                            .addComponent(pnl_services1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(pnl_services4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbl_ExpiringSoon19, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbl_ExpiringSoon4)
                            .addComponent(pnl_services3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_ExpiringSoon17)
                            .addComponent(pnl_services, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_ExpiringSoon21)
                            .addComponent(pnl_services6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(pnl_services5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(66, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lbl_ExpiringSoon14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnl_services1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbl_ExpiringSoon19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnl_services4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lbl_ExpiringSoon4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnl_services3, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(lbl_ExpiringSoon21)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(pnl_services6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(lbl_ExpiringSoon17)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(pnl_services, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ExpiringSoon20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_services5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel1);

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addComponent(pnl_navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_backgroundLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(500, Short.MAX_VALUE))
                    .addGroup(pnl_backgroundLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))))
        );
        pnl_backgroundLayout.setVerticalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(pnl_navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_dispenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispenseActionPerformed
        new AssistanceForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dispenseActionPerformed

    private void btn_assistanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_assistanceActionPerformed
        // Open Assistance form and pass current user context
        new AssistanceForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_assistanceActionPerformed

    private void btn_inventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_inventoryActionPerformed
        // TODO add your handling code here:
        new InventoryForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_inventoryActionPerformed

    private void btn_UserManagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_UserManagementActionPerformed
        // TODO add your handling code here:
        new UserManagementForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_UserManagementActionPerformed

    private void btn_HospitalInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_HospitalInfoActionPerformed
        // TODO add your handling code here:
        new HospitalInfoFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_HospitalInfoActionPerformed

    private void btn_HealthcareProgramsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_HealthcareProgramsActionPerformed
        // TODO add your handling code here:
        new HealthcareProgramFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_HealthcareProgramsActionPerformed

    private void btn_logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_logoutActionPerformed
        // TODO add your handling code here:
        new HomepageFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_logoutActionPerformed

    private void btn_activityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_activityActionPerformed
        // TODO add your handling code here:
        new MyActivityFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_activityActionPerformed

    private void btn_dispense1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispense1ActionPerformed
        // TODO add your handling code here:
        new StockReportForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dispense1ActionPerformed

    private void btn_dispense3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispense3ActionPerformed
        // TODO add your handling code here:
        new UserManagementForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dispense3ActionPerformed

    private void btn_dispense4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispense4ActionPerformed
        // TODO add your handling code here:
        new HealthcareProgramFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dispense4ActionPerformed

    private void btn_dispense5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispense5ActionPerformed
        // TODO add your handling code here:
        new MyActivityFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dispense5ActionPerformed

    private void btn_profileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_profileActionPerformed
        // Open MyProfileSettingsForm and close current window
        new MyProfileSettingsForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_profileActionPerformed

    private void btn_dispense7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispense7ActionPerformed
        // TODO add your handling code here:
        new InventoryForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dispense7ActionPerformed

    private void btn_dispense6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dispense6ActionPerformed
        // Open MyProfileSettingsForm and close current window
        new MyProfileSettingsForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dispense6ActionPerformed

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
    private javax.swing.JButton btn_HealthcarePrograms;
    private javax.swing.JButton btn_HospitalInfo;
    private javax.swing.JButton btn_UserManagement;
    private javax.swing.JButton btn_activity;
    private javax.swing.JButton btn_assistance;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_dispense;
    private javax.swing.JButton btn_dispense1;
    private javax.swing.JButton btn_dispense3;
    private javax.swing.JButton btn_dispense4;
    private javax.swing.JButton btn_dispense5;
    private javax.swing.JButton btn_dispense6;
    private javax.swing.JButton btn_dispense7;
    private javax.swing.JButton btn_inventory;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_profile;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbl_ExpiringNo;
    private javax.swing.JLabel lbl_ExpiringNo10;
    private javax.swing.JLabel lbl_ExpiringNo13;
    private javax.swing.JLabel lbl_ExpiringNo14;
    private javax.swing.JLabel lbl_ExpiringNo2;
    private javax.swing.JLabel lbl_ExpiringNo3;
    private javax.swing.JLabel lbl_ExpiringNo4;
    private javax.swing.JLabel lbl_ExpiringNo9;
    private javax.swing.JLabel lbl_ExpiringSoon;
    private javax.swing.JLabel lbl_ExpiringSoon10;
    private javax.swing.JLabel lbl_ExpiringSoon11;
    private javax.swing.JLabel lbl_ExpiringSoon12;
    private javax.swing.JLabel lbl_ExpiringSoon13;
    private javax.swing.JLabel lbl_ExpiringSoon14;
    private javax.swing.JLabel lbl_ExpiringSoon15;
    private javax.swing.JLabel lbl_ExpiringSoon16;
    private javax.swing.JLabel lbl_ExpiringSoon17;
    private javax.swing.JLabel lbl_ExpiringSoon18;
    private javax.swing.JLabel lbl_ExpiringSoon19;
    private javax.swing.JLabel lbl_ExpiringSoon2;
    private javax.swing.JLabel lbl_ExpiringSoon20;
    private javax.swing.JLabel lbl_ExpiringSoon21;
    private javax.swing.JLabel lbl_ExpiringSoon22;
    private javax.swing.JLabel lbl_ExpiringSoon23;
    private javax.swing.JLabel lbl_ExpiringSoon3;
    private javax.swing.JLabel lbl_ExpiringSoon4;
    private javax.swing.JLabel lbl_ExpiringSoon5;
    private javax.swing.JLabel lbl_LastLogin;
    private javax.swing.JLabel lbl_LowStockItems;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_navigation;
    private javax.swing.JPanel pnl_services;
    private javax.swing.JPanel pnl_services1;
    private javax.swing.JPanel pnl_services3;
    private javax.swing.JPanel pnl_services4;
    private javax.swing.JPanel pnl_services5;
    private javax.swing.JPanel pnl_services6;
    // End of variables declaration//GEN-END:variables
}
