/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.admin;

import backend.utility.DateTime;
import backend.utility.FileHelper;
import frontend.guest.HomepageFrame;

/**
 *
 * @author Aaron
 */
public class StockReportForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StockReportForm.class.getName());

    // User data fields
    private String userId;
    private String userName;
    private String role;
    private String profilePicturePath;
    
    /**
     * Creates new form AssistanceForm
     */
    public StockReportForm() {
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
        initUIComponents();
    }
    
    private void initUIComponents() {
        initBarChart();
        lbl_LastUpdated.setText("Last Updated: " + DateTime.getDT());
        initKeyMetrics();
        initLowStockItems();
        initExpireItems();
    }

    private void initKeyMetrics() {
        try {
            String inventoryPath = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            java.util.List<String> lines = FileHelper.readDataToList(inventoryPath);

            int available = 0;
            double total = 0.0;

            // Determine today's date using DateTime utility (yyyy-MM-dd HH:mm:ss -> take date part)
            java.time.LocalDate today;
            try {
                String now = DateTime.getDT();
                String datePart = (now != null && now.length() >= 10) ? now.substring(0, 10) : java.time.LocalDate.now().toString();
                today = java.time.LocalDate.parse(datePart, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (Exception e) {
                today = java.time.LocalDate.now();
            }

            if (lines != null) {
                for (String line : lines) {
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    if (p.length > 6) {
                        String expStr = p[6] == null ? "" : p[6].trim();
                        boolean notExpired = false;
                        try {
                            java.time.LocalDate exp = java.time.LocalDate.parse(expStr, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            // Only include if expire date is strictly after today
                            notExpired = exp.isAfter(today);
                        } catch (Exception ignored) { }

                        if (notExpired) {
                            int qty = 0;
                            double unitPrice = 0.0;
                            try { qty = Integer.parseInt((p[4] == null ? "0" : p[4].trim())); } catch (Exception ignored) { }
                            try { unitPrice = Double.parseDouble((p[5] == null ? "0" : p[5].trim())); } catch (Exception ignored) { }
                            available += qty;
                            total += qty * unitPrice;
                        }
                    }
                }
            }

            lbl_AvailableStockNo.setText(Integer.toString(available));
            lbl_TotalValueNo.setText(String.format(java.util.Locale.ROOT, "RM %.2f", total));
        } catch (Exception ex) {
            logger.warning("initKeyMetrics failed: " + ex.getMessage());
            lbl_AvailableStockNo.setText("0");
            lbl_TotalValueNo.setText(String.format(java.util.Locale.ROOT, "RM %.2f", 0.0));
        }
    }

    private void initLowStockItems() {
        try {
            String inventoryPath = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            java.util.List<String> lines = FileHelper.readDataToList(inventoryPath);

            javax.swing.DefaultListModel<String> model = new javax.swing.DefaultListModel<>();
            int totalLSI = 0;

            if (lines != null) {
                for (String line : lines) {
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    if (p.length > 8) {
                        String item = p[2] == null ? "" : p[2].trim();
                        int qty = 0;
                        int min = 0;
                        try { qty = Integer.parseInt((p[4] == null ? "0" : p[4].trim())); } catch (Exception ignored) { }
                        try { min = Integer.parseInt((p[8] == null ? "0" : p[8].trim())); } catch (Exception ignored) { }

                        if (qty <= min) {
                            model.addElement(item);
                            totalLSI++;
                        }
                    }
                }
            }

            lst_LowStock.setModel(model);
            lbl_LowStockNo.setText(Integer.toString(totalLSI));
        } catch (Exception ex) {
            logger.warning("initLowStockItems failed: " + ex.getMessage());
            lst_LowStock.setModel(new javax.swing.DefaultListModel<>());
            lbl_LowStockNo.setText("0");
        }
    }

    private void initExpireItems() {
        try {
            String inventoryPath = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            java.util.List<String> lines = FileHelper.readDataToList(inventoryPath);

            javax.swing.DefaultListModel<String> model = new javax.swing.DefaultListModel<>();
            int expNo = 0;

            // Today's date via DateTime utility (yyyy-MM-dd HH:mm:ss -> take date part)
            java.time.LocalDate today;
            try {
                String now = DateTime.getDT();
                String datePart = (now != null && now.length() >= 10) ? now.substring(0, 10) : java.time.LocalDate.now().toString();
                today = java.time.LocalDate.parse(datePart, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (Exception e) {
                today = java.time.LocalDate.now();
            }

            if (lines != null) {
                for (String line : lines) {
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    if (p.length > 6) {
                        String item = p[2] == null ? "" : p[2].trim();
                        String expStr = p[6] == null ? "" : p[6].trim();
                        try {
                            java.time.LocalDate exp = java.time.LocalDate.parse(expStr, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            long days = java.time.temporal.ChronoUnit.DAYS.between(today, exp);
                            if (days <= 7) {
                                model.addElement(item);
                                expNo++;
                            }
                        } catch (Exception ignored) { /* skip malformed dates */ }
                    }
                }
            }

            lst_ExpiringSoon.setModel(model);
            lbl_ExpiringNo.setText(Integer.toString(expNo));
        } catch (Exception ex) {
            logger.warning("initExpireItems failed: " + ex.getMessage());
            lst_ExpiringSoon.setModel(new javax.swing.DefaultListModel<>());
            lbl_ExpiringNo.setText("0");
        }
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
        pnl_RHS = new javax.swing.JPanel();
        btn_refresh = new javax.swing.JButton();
        lbl_LastUpdated = new javax.swing.JLabel();
        pnl_KeyMetrics = new javax.swing.JPanel();
        lbl_total = new javax.swing.JLabel();
        pnl_KMbackground = new javax.swing.JPanel();
        lbl_AvailableStock = new javax.swing.JLabel();
        lbl_TotalValue = new javax.swing.JLabel();
        lbl_AvailableStockNo = new javax.swing.JLabel();
        lbl_TotalValueNo = new javax.swing.JLabel();
        pnl_InventoryOverview = new javax.swing.JPanel();
        lbl_BarChartTitle = new javax.swing.JLabel();
        btn_ExportTXT = new javax.swing.JButton();
        btn_ExportPNG = new javax.swing.JButton();
        pnl_BarChart = new javax.swing.JPanel();
        pnl_Summary = new javax.swing.JPanel();
        lbl_LowStockNo = new javax.swing.JLabel();
        lbl_LowStock = new javax.swing.JLabel();
        pnl_LowStock = new javax.swing.JScrollPane();
        lst_LowStock = new javax.swing.JList<>();
        lbl_Expiring = new javax.swing.JLabel();
        lbl_ExpiringNo = new javax.swing.JLabel();
        pnl_Expiring = new javax.swing.JScrollPane();
        lst_ExpiringSoon = new javax.swing.JList<>();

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
        btn_dashboard.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_dashboard.setForeground(new java.awt.Color(255, 255, 255));
        btn_dashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/dashboard.png"))); // NOI18N
        btn_dashboard.setText("Dashboard                  ");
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
        btn_profile.setOpaque(true);
        btn_profile.putClientProperty("FlatLaf.style", "arc:40");
        btn_profile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_profileActionPerformed(evt);
            }
        });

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

        btn_inventory.setBackground(new java.awt.Color(107, 181, 255));
        btn_inventory.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btn_inventory.setForeground(new java.awt.Color(0, 58, 117));
        btn_inventory.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/inventory.png"))); // NOI18N
        btn_inventory.setText("Inventory                   ");
        btn_inventory.setBorder(null);
        btn_inventory.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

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
            .addComponent(btn_inventory, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_UserManagement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_HealthcarePrograms, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
            .addComponent(btn_HospitalInfo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
        lbl_title.setText("Stock Report");
        lbl_title.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        pnl_RHS.setBackground(new java.awt.Color(200, 234, 255));
        pnl_RHS.putClientProperty("FlatLaf.style", "arc: 70;");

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

        lbl_LastUpdated.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_LastUpdated.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_LastUpdated.setText("Last Updated: 2025-08-06 11:22:07");

        javax.swing.GroupLayout pnl_RHSLayout = new javax.swing.GroupLayout(pnl_RHS);
        pnl_RHS.setLayout(pnl_RHSLayout);
        pnl_RHSLayout.setHorizontalGroup(
            pnl_RHSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_RHSLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lbl_LastUpdated)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );
        pnl_RHSLayout.setVerticalGroup(
            pnl_RHSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_RHSLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_RHSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_LastUpdated, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnl_KeyMetrics.setBackground(new java.awt.Color(200, 234, 255));
        pnl_KeyMetrics.putClientProperty("FlatLaf.style", "arc: 40;");

        lbl_total.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_total.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_total.setText("Key Metrics");

        pnl_KMbackground.setBackground(new java.awt.Color(255, 255, 255));
        pnl_KMbackground.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_AvailableStock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_AvailableStock.setText("Available Stock: ");

        lbl_TotalValue.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_TotalValue.setText("Total Value: ");

        lbl_AvailableStockNo.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lbl_AvailableStockNo.setText("99");

        lbl_TotalValueNo.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lbl_TotalValueNo.setText("99");

        javax.swing.GroupLayout pnl_KMbackgroundLayout = new javax.swing.GroupLayout(pnl_KMbackground);
        pnl_KMbackground.setLayout(pnl_KMbackgroundLayout);
        pnl_KMbackgroundLayout.setHorizontalGroup(
            pnl_KMbackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_KMbackgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_KMbackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_KMbackgroundLayout.createSequentialGroup()
                        .addComponent(lbl_TotalValue)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_TotalValueNo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnl_KMbackgroundLayout.createSequentialGroup()
                        .addComponent(lbl_AvailableStock)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_AvailableStockNo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_KMbackgroundLayout.setVerticalGroup(
            pnl_KMbackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_KMbackgroundLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnl_KMbackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_AvailableStock)
                    .addComponent(lbl_AvailableStockNo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnl_KMbackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_TotalValue)
                    .addComponent(lbl_TotalValueNo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_KeyMetricsLayout = new javax.swing.GroupLayout(pnl_KeyMetrics);
        pnl_KeyMetrics.setLayout(pnl_KeyMetricsLayout);
        pnl_KeyMetricsLayout.setHorizontalGroup(
            pnl_KeyMetricsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_KeyMetricsLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lbl_total)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnl_KeyMetricsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_KMbackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnl_KeyMetricsLayout.setVerticalGroup(
            pnl_KeyMetricsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_KeyMetricsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_total)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_KMbackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnl_InventoryOverview.setBackground(new java.awt.Color(200, 234, 255));
        pnl_InventoryOverview.putClientProperty("FlatLaf.style", "arc: 50;");

        lbl_BarChartTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lbl_BarChartTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_BarChartTitle.setText("Inventory Stock Level Overview");

        btn_ExportTXT.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_ExportTXT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/txt.png"))); // NOI18N
        btn_ExportTXT.setText("Export Report (TXT)");
        btn_ExportTXT.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_ExportTXT.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_ExportTXT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ExportTXTActionPerformed(evt);
            }
        });

        btn_ExportPNG.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_ExportPNG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/bar-chart.png"))); // NOI18N
        btn_ExportPNG.setText("Export Chart (PNG)");
        btn_ExportPNG.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_ExportPNG.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_ExportPNG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ExportPNGActionPerformed(evt);
            }
        });

        pnl_BarChart.setBackground(new java.awt.Color(255, 255, 255));
        pnl_BarChart.putClientProperty("FlatLaf.style", "arc: 40;");

        javax.swing.GroupLayout pnl_BarChartLayout = new javax.swing.GroupLayout(pnl_BarChart);
        pnl_BarChart.setLayout(pnl_BarChartLayout);
        pnl_BarChartLayout.setHorizontalGroup(
            pnl_BarChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnl_BarChartLayout.setVerticalGroup(
            pnl_BarChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout pnl_InventoryOverviewLayout = new javax.swing.GroupLayout(pnl_InventoryOverview);
        pnl_InventoryOverview.setLayout(pnl_InventoryOverviewLayout);
        pnl_InventoryOverviewLayout.setHorizontalGroup(
            pnl_InventoryOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_InventoryOverviewLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(pnl_InventoryOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_InventoryOverviewLayout.createSequentialGroup()
                        .addComponent(lbl_BarChartTitle)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_InventoryOverviewLayout.createSequentialGroup()
                        .addGroup(pnl_InventoryOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(pnl_BarChart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(pnl_InventoryOverviewLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btn_ExportPNG)
                                .addGap(18, 18, 18)
                                .addComponent(btn_ExportTXT)))
                        .addGap(18, 18, 18))))
        );
        pnl_InventoryOverviewLayout.setVerticalGroup(
            pnl_InventoryOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_InventoryOverviewLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lbl_BarChartTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_BarChart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnl_InventoryOverviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_ExportPNG, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_ExportTXT, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pnl_Summary.setBackground(new java.awt.Color(200, 234, 255));
        pnl_Summary.putClientProperty("FlatLaf.style", "arc: 50;");

        lbl_LowStockNo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_LowStockNo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_LowStockNo.setText("99");
        lbl_LowStockNo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        lbl_LowStock.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_LowStock.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_LowStock.setText("Low Stock Items");

        pnl_LowStock.putClientProperty("FlatLaf.style", "arc: 30;");

        lst_LowStock.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lst_LowStock.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        lst_LowStock.setCursor(new java.awt.Cursor(java.awt.Cursor.CROSSHAIR_CURSOR));
        lst_LowStock.setFixedCellHeight(25);
        lst_LowStock.putClientProperty("FlatLaf.style", "selectionArc: 8;");
        pnl_LowStock.setViewportView(lst_LowStock);

        lbl_Expiring.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Expiring.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Expiring.setText("Expiring Soon");

        lbl_ExpiringNo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_ExpiringNo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_ExpiringNo.setText("99");
        lbl_ExpiringNo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        pnl_Expiring.putClientProperty("FlatLaf.style", "arc: 30;");

        lst_ExpiringSoon.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lst_ExpiringSoon.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        lst_ExpiringSoon.setCursor(new java.awt.Cursor(java.awt.Cursor.CROSSHAIR_CURSOR));
        lst_ExpiringSoon.setFixedCellHeight(25);
        lst_ExpiringSoon.putClientProperty("FlatLaf.style", "selectionArc: 8;");
        pnl_Expiring.setViewportView(lst_ExpiringSoon);

        javax.swing.GroupLayout pnl_SummaryLayout = new javax.swing.GroupLayout(pnl_Summary);
        pnl_Summary.setLayout(pnl_SummaryLayout);
        pnl_SummaryLayout.setHorizontalGroup(
            pnl_SummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_SummaryLayout.createSequentialGroup()
                .addGroup(pnl_SummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnl_SummaryLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnl_Expiring, javax.swing.GroupLayout.DEFAULT_SIZE, 259, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_SummaryLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(lbl_LowStock)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_LowStockNo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_SummaryLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnl_SummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_LowStock)
                            .addGroup(pnl_SummaryLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lbl_Expiring, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lbl_ExpiringNo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(12, 12, 12)))))
                .addContainerGap())
        );
        pnl_SummaryLayout.setVerticalGroup(
            pnl_SummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_SummaryLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_SummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_LowStockNo)
                    .addComponent(lbl_LowStock))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_LowStock, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnl_SummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_ExpiringNo)
                    .addComponent(lbl_Expiring))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_Expiring, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addComponent(pnl_navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_backgroundLayout.createSequentialGroup()
                        .addComponent(lbl_title)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 157, Short.MAX_VALUE)
                        .addComponent(pnl_RHS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_backgroundLayout.createSequentialGroup()
                        .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(pnl_KeyMetrics, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pnl_Summary, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnl_InventoryOverview, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_backgroundLayout.setVerticalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnl_RHS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_backgroundLayout.createSequentialGroup()
                        .addComponent(pnl_KeyMetrics, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnl_Summary, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(pnl_InventoryOverview, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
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

    // Add fields to hold data/state
    private java.util.List<backend.models.assistance.PrescriptionManager.PrescriptionRecord> allData = new java.util.ArrayList<>();
    private javax.swing.table.DefaultTableModel tableModel;

    /**
     * Creates new form AssistanceForm
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_ExportPNG;
    private javax.swing.JButton btn_ExportTXT;
    private javax.swing.JButton btn_HealthcarePrograms;
    private javax.swing.JButton btn_HospitalInfo;
    private javax.swing.JButton btn_UserManagement;
    private javax.swing.JButton btn_activity;
    private javax.swing.JButton btn_assistance;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_inventory;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_profile;
    private javax.swing.JButton btn_refresh;
    private javax.swing.JLabel lbl_AvailableStock;
    private javax.swing.JLabel lbl_AvailableStockNo;
    private javax.swing.JLabel lbl_BarChartTitle;
    private javax.swing.JLabel lbl_Expiring;
    private javax.swing.JLabel lbl_ExpiringNo;
    private javax.swing.JLabel lbl_LastUpdated;
    private javax.swing.JLabel lbl_LowStock;
    private javax.swing.JLabel lbl_LowStockNo;
    private javax.swing.JLabel lbl_TotalValue;
    private javax.swing.JLabel lbl_TotalValueNo;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_total;
    private javax.swing.JList<String> lst_ExpiringSoon;
    private javax.swing.JList<String> lst_LowStock;
    private javax.swing.JPanel pnl_BarChart;
    private javax.swing.JScrollPane pnl_Expiring;
    private javax.swing.JPanel pnl_InventoryOverview;
    private javax.swing.JPanel pnl_KMbackground;
    private javax.swing.JPanel pnl_KeyMetrics;
    private javax.swing.JScrollPane pnl_LowStock;
    private javax.swing.JPanel pnl_RHS;
    private javax.swing.JPanel pnl_Summary;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_navigation;
    // End of variables declaration//GEN-END:variables

    private void btn_profileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_profileActionPerformed
        // Open MyProfileSettingsForm and close current window
        new MyProfileSettingsForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_profileActionPerformed

    private void btn_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_refreshActionPerformed
        initUIComponents();
    }//GEN-LAST:event_btn_refreshActionPerformed

    private void btn_ExportTXTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ExportTXTActionPerformed
        try {
            String baseDir = backend.utility.FileHelper.getBaseDirectory();
            String inventoryPath = baseDir + "Inventory/Inventory.txt";
            java.util.List<String> lines = backend.utility.FileHelper.readDataToList(inventoryPath);

            java.util.List<String> reportTXT = new java.util.ArrayList<>();
            double totalInventoryValue = 0.0;
            int totalAvailableStock = 0;

            String nowDT = backend.utility.DateTime.getDT();
            String adminName = backend.models.inventory.InventoryService.getCurrentAdminName();
            if (adminName == null || adminName.trim().isEmpty()) {
                adminName = (this.userName != null && !this.userName.trim().isEmpty()) ? this.userName : "Unknown Admin";
            }

            // Header
            reportTXT.add("=========Stock Report=========");
            reportTXT.add("Generated On: " + nowDT);
            reportTXT.add("Generated By: " + adminName);
            reportTXT.add("==============================");

            // Today's date for expiry comparison (yyyy-MM-dd)
            java.time.LocalDate today;
            try {
                String datePart = (nowDT != null && nowDT.length() >= 10) ? nowDT.substring(0, 10) : java.time.LocalDate.now().toString();
                today = java.time.LocalDate.parse(datePart, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (Exception e2) {
                today = java.time.LocalDate.now();
            }

            if (lines != null) {
                for (String line : lines) {
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    if (p.length < 9) continue; // ensure required fields exist

                    String idStr = p[0].trim();
                    String category = p[1] == null ? "" : p[1].trim();
                    String itemName = p[2] == null ? "" : p[2].trim();
                    String supplier = p[3] == null ? "" : p[3].trim();
                    int quantity = 0; double unitPrice = 0.0; int minStock = 0;
                    try { quantity = Integer.parseInt((p[4] == null ? "0" : p[4].trim())); } catch (Exception ignored) {}
                    try { unitPrice = Double.parseDouble((p[5] == null ? "0" : p[5].trim())); } catch (Exception ignored) {}
                    String expireDate = p[6] == null ? "" : p[6].trim();
                    String lastUpdated = p[7] == null ? "" : p[7].trim();
                    try { minStock = Integer.parseInt((p[8] == null ? "0" : p[8].trim())); } catch (Exception ignored) {}

                    boolean isLowStock = quantity <= minStock;
                    boolean isExpiringSoon = false;
                    try {
                        java.time.LocalDate exp = java.time.LocalDate.parse(expireDate, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                        long days = java.time.temporal.ChronoUnit.DAYS.between(today, exp);
                        if (days <= 7) isExpiringSoon = true; // includes expired and within 7 days
                    } catch (Exception ignored) { /* skip malformed dates */ }

                    double itemTotalValue = quantity * unitPrice;
                    totalInventoryValue += itemTotalValue;
                    totalAvailableStock += quantity;

                    reportTXT.add("ID: " + idStr);
                    reportTXT.add("Category: " + category);
                    reportTXT.add("Item: " + itemName);
                    reportTXT.add("Supplier: " + supplier);
                    reportTXT.add("Quantity: " + quantity);
                    reportTXT.add("Unit Price: " + String.format(java.util.Locale.ROOT, "RM%.2f", unitPrice));
                    reportTXT.add("Total Value: " + String.format(java.util.Locale.ROOT, "RM%.2f", itemTotalValue));
                    reportTXT.add("Expire Date: " + expireDate);
                    reportTXT.add("Last Updated: " + lastUpdated);
                    if (isLowStock) reportTXT.add("*** WARNING: LOW STOCK ***");
                    if (isExpiringSoon) reportTXT.add("*** WARNING: EXPIRING SOON ***");
                    reportTXT.add("==============================");
                }
            }

            // Footer summary
            reportTXT.add("Total Available Stock: " + totalAvailableStock);
            reportTXT.add("Total Inventory Value: " + String.format(java.util.Locale.ROOT, "RM%.2f", totalInventoryValue));

            String outPath = baseDir + "Inventory/InventoryReport.txt";
            backend.utility.FileHelper.editAndOverwriteFile(outPath, reportTXT);

            // Log admin action into Admin_log.txt
            try {
                backend.models.assistance.ActivityLogger.logAdminAction(adminName, "Exported Inventory Stock Report TXT to path: " + outPath);
            } catch (Exception logEx) {
                logger.warning("Failed to log admin action for TXT export: " + logEx.getMessage());
            }

            // Try open the TXT file after exporting
            try {
                java.io.File outFile = new java.io.File(outPath);
                if (java.awt.Desktop.isDesktopSupported()) {
                    java.awt.Desktop desktop = java.awt.Desktop.getDesktop();
                    if (desktop.isSupported(java.awt.Desktop.Action.OPEN)) {
                        desktop.open(outFile);
                    }
                }
                javax.swing.JOptionPane.showMessageDialog(this, "TXT exported to: " + outPath, "Export Completed", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception openEx) {
                javax.swing.JOptionPane.showMessageDialog(this, "TXT exported to: " + outPath + "\nBut auto-open failed: " + openEx.getMessage(), "Export Completed", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Failed to export TXT report", e);
            javax.swing.JOptionPane.showMessageDialog(this, "Failed to export TXT: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_ExportTXTActionPerformed

    private void btn_ExportPNGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ExportPNGActionPerformed
        try {
            // Build dataset (same logic as initBarChart)
            org.jfree.data.category.DefaultCategoryDataset dataset = new org.jfree.data.category.DefaultCategoryDataset();
            String inventoryPath = backend.utility.FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            java.util.List<String> lines = backend.utility.FileHelper.readDataToList(inventoryPath);
            if (lines != null) {
                for (String line : lines) {
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    if (p.length > 4) {
                        String item = p[2] == null ? "" : p[2].trim();
                        int qty = 0;
                        try { qty = Integer.parseInt((p[4] == null ? "0" : p[4].trim())); } catch (Exception ignored) {}
                        dataset.addValue(qty, "Stock", item);
                    }
                }
            }

            // Create horizontal bar chart with title
            org.jfree.chart.JFreeChart chart = org.jfree.chart.ChartFactory.createBarChart(
                    "Inventory Stock Level Overview", // title
                    "Item",                             // domain axis (Y for horizontal)
                    "Quantity",                         // range axis (X for horizontal)
                    dataset,
                    org.jfree.chart.plot.PlotOrientation.HORIZONTAL,
                    false,
                    true,
                    false
            );

            // Title font and anti-alias
            java.awt.Font titleFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16);
            if (chart.getTitle() != null) {
                chart.getTitle().setFont(titleFont);
            }
            chart.setAntiAlias(true);
            chart.setTextAntiAlias(true);
            chart.setBackgroundPaint(java.awt.Color.WHITE); // solid white for PNG

            org.jfree.chart.plot.CategoryPlot plot = chart.getCategoryPlot();
            plot.setOutlineVisible(false);
            plot.setBackgroundPaint(java.awt.Color.WHITE); // solid white background for export clarity
            plot.setRangeGridlinesVisible(true);
            plot.setRangeGridlinePaint(new java.awt.Color(220, 220, 220));
            plot.setRangeGridlineStroke(new java.awt.BasicStroke(0.5f));
            plot.setDomainGridlinesVisible(false);

            // Fonts for axes
            java.awt.Font axisLabelFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12);
            java.awt.Font tickFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11);
            org.jfree.chart.axis.CategoryAxis domainAxis = plot.getDomainAxis();
            org.jfree.chart.axis.ValueAxis rangeAxis = plot.getRangeAxis();
            domainAxis.setLabelFont(axisLabelFont);
            domainAxis.setTickLabelFont(tickFont);
            rangeAxis.setLabelFont(axisLabelFont);
            rangeAxis.setTickLabelFont(tickFont);
            try {
                domainAxis.setAxisLinePaint(new java.awt.Color(0, 0, 0, 0));
                rangeAxis.setAxisLinePaint(new java.awt.Color(0, 0, 0, 0));
            } catch (Exception ignore) { }

            // Renderer styling
            org.jfree.chart.renderer.category.BarRenderer renderer = (org.jfree.chart.renderer.category.BarRenderer) plot.getRenderer();
            renderer.setSeriesPaint(0, new java.awt.Color(54, 152, 254));
            renderer.setDrawBarOutline(false);
            renderer.setBarPainter(new org.jfree.chart.renderer.category.StandardBarPainter());

            // Ensure output directory exists
            java.io.File outFile = new java.io.File("src/assets/images/inventory/InventoryStockLevelOverview.png");
            java.io.File parent = outFile.getParentFile();
            if (parent != null && !parent.exists()) parent.mkdirs();

            // Save as PNG with exact size 1030x600
            org.jfree.chart.ChartUtilities.saveChartAsPNG(outFile, chart, 1030, 600);

            // Log admin action into Admin_log.txt
            try {
                String adminName = backend.models.inventory.InventoryService.getCurrentAdminName();
                if (adminName == null || adminName.trim().isEmpty()) {
                    adminName = (this.userName != null && !this.userName.trim().isEmpty()) ? this.userName : "Unknown Admin";
                }
                backend.models.assistance.ActivityLogger.logAdminAction(adminName, "Inventory Stock Level Overview exported to path: " + outFile.getPath());
            } catch (Exception logEx) {
                logger.warning("Failed to log admin action for PNG export: " + logEx.getMessage());
            }

            // Try open the image after exporting
            try {
                if (java.awt.Desktop.isDesktopSupported()) {
                    java.awt.Desktop desktop = java.awt.Desktop.getDesktop();
                    if (desktop.isSupported(java.awt.Desktop.Action.OPEN)) {
                        desktop.open(outFile);
                    }
                }
            } catch (Exception openEx) {
                // Non-fatal: just notify user
                javax.swing.JOptionPane.showMessageDialog(this, "PNG exported to: " + outFile.getPath() + "\nBut auto-open failed: " + openEx.getMessage(), "Export Completed", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            javax.swing.JOptionPane.showMessageDialog(this, "PNG exported to: " + outFile.getPath(), "Export Completed", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Failed to export chart PNG", e);
            javax.swing.JOptionPane.showMessageDialog(this, "Failed to export PNG: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_ExportPNGActionPerformed

    private void btn_dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dashboardActionPerformed
        // TODO add your handling code here:
        new dashboardForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dashboardActionPerformed

    private void btn_assistanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_assistanceActionPerformed
        // TODO add your handling code here:
        new AssistanceForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_assistanceActionPerformed

    private void btn_UserManagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_UserManagementActionPerformed
        // TODO add your handling code here:
        new UserManagementForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_UserManagementActionPerformed

    private void btn_HealthcareProgramsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_HealthcareProgramsActionPerformed
        // TODO add your handling code here:
        new HealthcareProgramFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_HealthcareProgramsActionPerformed

    private void btn_HospitalInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_HospitalInfoActionPerformed
        // TODO add your handling code here:
        new HospitalInfoFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_HospitalInfoActionPerformed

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

    // Render horizontal bar chart into pnl_BarChart; X: Quantity, Y: Item; no title
    private void initBarChart() {
        try {
            // Ensure layout fills the whole area
            pnl_BarChart.removeAll();
            pnl_BarChart.setLayout(new java.awt.BorderLayout());

            // Prepare dataset from Inventory.txt (skips header)
            org.jfree.data.category.DefaultCategoryDataset dataset = new org.jfree.data.category.DefaultCategoryDataset();
            String inventoryPath = backend.utility.FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            java.util.List<String> lines = backend.utility.FileHelper.readDataToList(inventoryPath);
            if (lines != null) {
                for (String line : lines) {
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    if (p.length > 4) {
                        String item = p[2] == null ? "" : p[2].trim(); // Item column
                        int qty = 0;
                        try { qty = Integer.parseInt((p[4] == null ? "0" : p[4].trim())); } catch (Exception ignored) {}
                        dataset.addValue(qty, "Stock", item); // series key arbitrary (single series)
                    }
                }
            }

            // Create horizontal bar chart (no title)
            org.jfree.chart.JFreeChart chart = org.jfree.chart.ChartFactory.createBarChart(
                    null,              // title: none
                    "Item",           // category (domain) axis label -> Y axis for HORIZONTAL
                    "Quantity",       // value (range) axis label -> X axis for HORIZONTAL
                    dataset,
                    org.jfree.chart.plot.PlotOrientation.HORIZONTAL,
                    false,             // legend off (single series)
                    true,
                    false
            );

            // UI styling per requirements
            chart.setAntiAlias(true);
            chart.setTextAntiAlias(true);
            chart.setBackgroundPaint(new java.awt.Color(0, 0, 0, 0)); // transparent chart background
            chart.setBorderVisible(false);

            org.jfree.chart.plot.CategoryPlot plot = chart.getCategoryPlot();
            plot.setOutlineVisible(false);
            plot.setBackgroundPaint(new java.awt.Color(255, 255, 255, 0)); // transparent to preserve rounded panel background
            plot.setRangeGridlinesVisible(true);
            plot.setRangeGridlinePaint(new java.awt.Color(220, 220, 220));
            plot.setRangeGridlineStroke(new java.awt.BasicStroke(0.5f));
            plot.setDomainGridlinesVisible(false);

            // Fonts (Segoe UI) and smaller sizes
            java.awt.Font axisLabelFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12);
            java.awt.Font tickFont = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11);
            org.jfree.chart.axis.CategoryAxis domainAxis = plot.getDomainAxis();
            org.jfree.chart.axis.ValueAxis rangeAxis = plot.getRangeAxis();
            domainAxis.setLabelFont(axisLabelFont);
            domainAxis.setTickLabelFont(tickFont);
            rangeAxis.setLabelFont(axisLabelFont);
            rangeAxis.setTickLabelFont(tickFont);
            try {
                // Hide axis lines to keep clean look (if supported)
                domainAxis.setAxisLinePaint(new java.awt.Color(0, 0, 0, 0));
                rangeAxis.setAxisLinePaint(new java.awt.Color(0, 0, 0, 0));
            } catch (Exception ignore) { /* method compatibility guard */ }

            // Bar renderer styling
            org.jfree.chart.renderer.category.BarRenderer renderer = (org.jfree.chart.renderer.category.BarRenderer) plot.getRenderer();
            renderer.setSeriesPaint(0, new java.awt.Color(54, 152, 254)); // RGB(54,152,254)
            renderer.setDrawBarOutline(false);
            renderer.setBarPainter(new org.jfree.chart.renderer.category.StandardBarPainter()); // remove gradient

            org.jfree.chart.ChartPanel chartPanel = new org.jfree.chart.ChartPanel(chart) {
                @Override
                public void paintComponent(java.awt.Graphics g) {
                    java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                    try {
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_RENDERING, java.awt.RenderingHints.VALUE_RENDER_QUALITY);
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING, java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_ALPHA_INTERPOLATION, java.awt.RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_COLOR_RENDERING, java.awt.RenderingHints.VALUE_COLOR_RENDER_QUALITY);
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_STROKE_CONTROL, java.awt.RenderingHints.VALUE_STROKE_PURE);
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_FRACTIONALMETRICS, java.awt.RenderingHints.VALUE_FRACTIONALMETRICS_ON);
                        super.paintComponent(g2);
                    } finally {
                        g2.dispose();
                    }
                }
            };
            // Re-assert anti-aliasing after creating ChartPanel
            chart.setAntiAlias(true);
            chart.setTextAntiAlias(true);
            // Prefer higher base size to improve clarity when scaled
            chartPanel.setPreferredSize(new java.awt.Dimension(800, 600));
            // Avoid internal buffer downscaling that can blur the chart
            chartPanel.setMaximumDrawWidth(Integer.MAX_VALUE);
            chartPanel.setMaximumDrawHeight(Integer.MAX_VALUE);
            chartPanel.setMinimumDrawWidth(1);
            chartPanel.setMinimumDrawHeight(1);
            chartPanel.setDoubleBuffered(true);
            chartPanel.setMouseWheelEnabled(true);
            chartPanel.setOpaque(false); // keep pnl_BarChart rounded corners visible
            chartPanel.setBackground(new java.awt.Color(0, 0, 0, 0));
            chartPanel.setBorder(null);

            pnl_BarChart.add(chartPanel, java.awt.BorderLayout.CENTER);
            pnl_BarChart.revalidate();
            pnl_BarChart.repaint();
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Failed to initialize bar chart", e);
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
        java.awt.EventQueue.invokeLater(() -> new StockReportForm().setVisible(true));
    }

    // moved closing brace to end

    // Set role for this page (Admin or Superuser)
    public void setRole(String role) { this.role = role; }

    // Set user ID
    public void setUserId(String userId) { this.userId = userId; }

    // Set user name and update UI label
    public void setUserName(String userName) {
        this.userName = userName;
        if (lbl_name != null) {
            lbl_name.setText(userName);
        }
    }

    // Set profile picture and update button icon
    public void setProfilePicture(String profilePicturePath) {
        this.profilePicturePath = profilePicturePath;
        if (btn_profile != null) {
            try {
                javax.swing.ImageIcon profileIcon;
                if ("Superuser" != null && "Superuser".equals(this.role)) {
                    profileIcon = backend.utility.IconHelper.getSuperuserIcon();
                } else {
                    String fileName = profilePicturePath;
                    if (fileName != null && (fileName.contains("/") || fileName.contains("\\"))) {
                        fileName = fileName.substring(fileName.lastIndexOf("/") + 1);
                        fileName = fileName.substring(fileName.lastIndexOf("\\") + 1);
                    }
                    profileIcon = backend.utility.IconHelper.getAdminIcon(fileName);
                }
                javax.swing.ImageIcon resizedIcon = backend.utility.IconHelper.resizeIcon(profileIcon, 85, 85);
                btn_profile.setIcon(resizedIcon);
            } catch (Exception e) {
                logger.warning("Could not load profile picture: " + e.getMessage());
                javax.swing.ImageIcon defaultIcon = ("Superuser" != null && "Superuser".equals(this.role))
                        ? backend.utility.IconHelper.getSuperuserIcon()
                        : backend.utility.IconHelper.getdefaultAdminIcon();
                if (defaultIcon != null) {
                    btn_profile.setIcon(backend.utility.IconHelper.resizeIcon(defaultIcon, 85, 85));
                }
            }
        }
    }
}
