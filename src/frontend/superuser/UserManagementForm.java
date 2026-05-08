/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.superuser;

import frontend.admin.*;
import javax.swing.SwingConstants;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.JOptionPane;

import backend.utility.IconHelper;
import backend.utility.FileHelper;
import frontend.guest.HomepageFrame;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 *
 * @author Aaron
 */
public class UserManagementForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UserManagementForm.class.getName());

    // Doctor tab data and helpers
    private final List<String[]> doctorMaster = new ArrayList<>(); // Each String[] holds: ID, Name, Specialization, Qualification, Experience, Languages, Working Days, Consultation Hours, Last Login
    private TableRowSorter<DefaultTableModel> doctorSorter;
    private boolean doctorListenersWired = false;

    // ===== Patient tab data and helpers =====
    private final List<String[]> patientMaster = new ArrayList<>(); // Each: ID, Name, Gender, DOB, Phone Number, Blood Type, Last Login
    private TableRowSorter<DefaultTableModel> patientSorter;
    private boolean patientListenersWired = false;
    private String selectedPatientID;

    // ===== Admin tab data and helpers =====
    private final List<String[]> adminMaster = new ArrayList<>(); // Each: ID, Username, Name, IC, Email, Phone Number, DOB, Gender, Last Login
    private TableRowSorter<DefaultTableModel> adminSorter;
    private boolean adminListenersWired = false;
    private String selectedAdminID;

    public UserManagementForm() {
        initComponents();
        
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Default hidden at startup for Manage Doctor button
        btn_manageDoctor.setVisible(false);
        // Default hidden at startup for Manage Patient button
        btn_managePatient.setVisible(false);
        // Default hidden at startup for Manage Admin button
        btn_manageAdmin.setVisible(false);
        
        initUI();

        // Initialize Doctor tab (read file -> table -> filter combo -> total label -> listeners)
        initDoctorTab();
        // Initialize Patient tab (read file -> table -> total label -> listeners)
        initPatientTab();
        // Initialize Admin tab (read file -> table -> total label -> listeners)
        initAdminTab();
    }
    
    // Settings for my Flatlaf theme UI compponent
    private void initUI() {
        // set the icon placement ABOVE the title
        jTabbedPane1.putClientProperty("JTabbedPane.tabIconPlacement", SwingConstants.TOP);

        // set icon for the first tab
        jTabbedPane1.setIconAt(0, IconHelper.resizeIcon(IconHelper.getdefaultAdminIcon(), 25, 25));
        jTabbedPane1.setIconAt(1, IconHelper.resizeIcon(IconHelper.getdefaultDoctorIcon(), 25, 25));
        jTabbedPane1.setIconAt(2, IconHelper.resizeIcon(IconHelper.getdefaultPatientIcon(), 25, 25));
        
        // set tab width
        jTabbedPane1.putClientProperty("JTabbedPane.minimumTabWidth", 100);
        jTabbedPane1.putClientProperty("JTabbedPane.maximumTabWidth", 100);
        
        btn_profile.setIcon(IconHelper.resizeIcon(IconHelper.getSuperuserIcon(), 85, 85));
    }
    

    // ===== Doctor Tab Initialization and Filtering =====
    private void initDoctorTab() {
        try {
            loadDoctorsFromFile();
            populateDoctorTable();
            populateSpecializationFilter();
            updateDoctorTotalLabel();
            wireDoctorTabListeners();
            // Apply current filters (if any) to reflect UI state
            applyDoctorFilters();
        } catch (Exception ex) {
            logger.severe("Failed to initialize Doctor tab: " + ex.getMessage());
        }
    }

    private void loadDoctorsFromFile() {
        doctorMaster.clear();
        try {
            String path = FileHelper.getBaseDirectory() + "user/Doctor.txt";
            List<String> lines = FileHelper.readDataToList(path);
            for (String line : lines) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) continue; // skip empty/comment
                String[] t = trimmed.split("~", -1);
                // Expecting indexes based on header:
                // 0 ID, 3 Name, 10 Last Login, 11 Specialization, 12 Qualification, 13 Experience, 14 Languages, 15 Working Days, 16 Consultation Hours
                if (t.length >= 17) {
                    String[] row = new String[] {
                        t[0].trim(),              // ID
                        t[3].trim(),              // Name
                        t[11].trim(),             // Specialization
                        t[12].trim(),             // Qualification
                        t[13].trim(),             // Experience
                        t[14].trim(),             // Languages
                        t[15].trim(),             // Working Days
                        t[16].trim(),             // Consultation Hours
                        t[10].trim()              // Last Login
                    };
                    doctorMaster.add(row);
                } else {
                    logger.warning("Skipping malformed doctor line: " + trimmed);
                }
            }
        } catch (Exception ex) {
            logger.severe("Error loading doctors: " + ex.getMessage());
        }
    }

    private void populateDoctorTable() {
        String[] columns = {"ID","Name","Specialization","Qualification","Experience","Languages","Working Days","Consultation Hours","Last Login"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // make table non-editable
            }
        };
        for (String[] row : doctorMaster) {
            model.addRow(row);
        }
        tbl_doctor.setModel(model);
        doctorSorter = new TableRowSorter<>(model);
        tbl_doctor.setRowSorter(doctorSorter);
    }

    private void populateSpecializationFilter() {
        cbo_FilterSpecialization.removeAllItems();
        cbo_FilterSpecialization.addItem("All");
        Set<String> specs = new LinkedHashSet<>();
        for (String[] row : doctorMaster) {
            if (row[2] != null && !row[2].isEmpty()) specs.add(row[2]);
        }
        for (String spec : specs) {
            cbo_FilterSpecialization.addItem(spec);
        }
    }

    private void updateDoctorTotalLabel() {
        lbl_totalDoctorNo.setText(String.valueOf(doctorMaster.size()));
        dTotalDoc = String.valueOf(doctorMaster.size());
    }

    private void wireDoctorTabListeners() {
        if (!doctorListenersWired) {
            // Live search on text changes
            txt_searchDoctor.getDocument().addDocumentListener(new DocumentListener() {
                @Override public void insertUpdate(DocumentEvent e) { applyDoctorFilters(); }
                @Override public void removeUpdate(DocumentEvent e) { applyDoctorFilters(); }
                @Override public void changedUpdate(DocumentEvent e) { applyDoctorFilters(); }
            });

            // Filter by specialization on selection change
            cbo_FilterSpecialization.addActionListener(e -> applyDoctorFilters());

            // Toggle Manage button visibility based on table selection
            tbl_doctor.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    btn_manageDoctor.setVisible(tbl_doctor.getSelectedRow() >= 0);
                }
            });

            doctorListenersWired = true;
        }
    }

    private void applyDoctorFilters() {
        if (doctorSorter == null) {
            // Safety: in case called before table setup
            if (tbl_doctor.getModel() instanceof DefaultTableModel dtm) {
                doctorSorter = new TableRowSorter<>(dtm);
                tbl_doctor.setRowSorter(doctorSorter);
            } else {
                return;
            }
        }

        List<RowFilter<DefaultTableModel, Object>> filters = new ArrayList<>();

        // Keyword filter across multiple columns (except ID)
        String keyword = txt_searchDoctor.getText().trim();
        if (!keyword.isEmpty()) {
            List<RowFilter<DefaultTableModel, Object>> keywordSubs = new ArrayList<>();
            int[] columns = {1,2,3,4,5,6,7,8}; // Name, Specialization, Qualification, Experience, Languages, Working Days, Consultation Hours, Last Login
            for (int col : columns) {
                keywordSubs.add(RowFilter.regexFilter("(?i).*" + Pattern.quote(keyword) + ".*", col));
            }
            filters.add(RowFilter.orFilter(keywordSubs));
        }

        // Specialization filter
        Object selected = cbo_FilterSpecialization.getSelectedItem();
        if (selected != null && selected instanceof String sel && !sel.equals("All")) {
            filters.add(RowFilter.regexFilter("^" + Pattern.quote(sel) + "$", 2)); // Column 2 = Specialization
        }

        if (filters.isEmpty()) {
            doctorSorter.setRowFilter(null);
        } else {
            doctorSorter.setRowFilter(RowFilter.andFilter(filters));
        }
    }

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
        jButton9 = new javax.swing.JButton();
        btn_logout = new javax.swing.JButton();
        lbl_title = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        pnl_admin = new javax.swing.JPanel();
        pnl_totalPatient1 = new javax.swing.JPanel();
        lbl_totalAdmin = new javax.swing.JLabel();
        lbl_totalAdminNo = new javax.swing.JLabel();
        txt_searchAdmin = new javax.swing.JTextField();
        pnl_table3 = new javax.swing.JScrollPane();
        tbl_admin = new javax.swing.JTable();
        btn_manageAdmin = new javax.swing.JButton();
        btn_addAdmin = new javax.swing.JButton();
        pnl_doctor = new javax.swing.JPanel();
        pnl_totalDoctor = new javax.swing.JPanel();
        lbl_totalDoctor = new javax.swing.JLabel();
        lbl_totalDoctorNo = new javax.swing.JLabel();
        txt_searchDoctor = new javax.swing.JTextField();
        lbl_specialization = new javax.swing.JLabel();
        cbo_FilterSpecialization = new javax.swing.JComboBox<>();
        pnl_table = new javax.swing.JScrollPane();
        tbl_doctor = new javax.swing.JTable();
        btn_manageDoctor = new javax.swing.JButton();
        btn_addDoctor = new javax.swing.JButton();
        pnl_patient = new javax.swing.JPanel();
        pnl_totalPatient = new javax.swing.JPanel();
        lbl_totalPatient = new javax.swing.JLabel();
        lbl_totalPatientNo = new javax.swing.JLabel();
        txt_searchPatient = new javax.swing.JTextField();
        pnl_table1 = new javax.swing.JScrollPane();
        tbl_patient = new javax.swing.JTable();
        btn_managePatient = new javax.swing.JButton();
        btn_addPatient = new javax.swing.JButton();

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
        lbl_name.setText("Superuser");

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

        jButton9.setBackground(new java.awt.Color(107, 181, 255));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        jButton9.setForeground(new java.awt.Color(0, 58, 117));
        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/user_management.png"))); // NOI18N
        jButton9.setText("User Management     ");
        jButton9.setBorder(null);
        jButton9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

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

        javax.swing.GroupLayout pnl_navigationLayout = new javax.swing.GroupLayout(pnl_navigation);
        pnl_navigation.setLayout(pnl_navigationLayout);
        pnl_navigationLayout.setHorizontalGroup(
            pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_name, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btn_dashboard, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lbl_title.setText("User Management");
        lbl_title.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        jTabbedPane1.setBackground(new java.awt.Color(248, 252, 255));
        jTabbedPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        pnl_admin.setBackground(new java.awt.Color(248, 252, 255));

        pnl_totalPatient1.setBackground(new java.awt.Color(255, 255, 255));
        pnl_totalPatient1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));

        lbl_totalAdmin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_totalAdmin.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_totalAdmin.setText("Total Admin");

        lbl_totalAdminNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_totalAdminNo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_totalAdminNo.setText("99");

        javax.swing.GroupLayout pnl_totalPatient1Layout = new javax.swing.GroupLayout(pnl_totalPatient1);
        pnl_totalPatient1.setLayout(pnl_totalPatient1Layout);
        pnl_totalPatient1Layout.setHorizontalGroup(
            pnl_totalPatient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_totalPatient1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_totalAdmin)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_totalAdminNo, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnl_totalPatient1Layout.setVerticalGroup(
            pnl_totalPatient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_totalPatient1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_totalPatient1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_totalAdmin)
                    .addComponent(lbl_totalAdminNo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        txt_searchAdmin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txt_searchAdmin.setPreferredSize(new java.awt.Dimension(73, 40));
        txt_searchAdmin.putClientProperty("FlatLaf.style", "arc: 60;");
        txt_searchAdmin.putClientProperty("JTextField.showClearButton", true);
        txt_searchAdmin.putClientProperty("JTextField.placeholderText", "  Search");
        txt_searchAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_searchAdminActionPerformed(evt);
            }
        });

        pnl_table3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_table3.setToolTipText("");
        pnl_table3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_table3.putClientProperty("FlatLaf.style", "arc: 30;");

        tbl_admin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tbl_admin.setModel(new javax.swing.table.DefaultTableModel(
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
    tbl_admin.setShowHorizontalLines(true);
    tbl_admin.setShowVerticalLines(true);
    tbl_admin.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_admin.setRowHeight(30);
    tbl_admin.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_admin.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_admin.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_admin.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // 浅灰
    pnl_table3.setViewportView(tbl_admin);

    btn_manageAdmin.setBackground(new java.awt.Color(64, 157, 255));
    btn_manageAdmin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_manageAdmin.setForeground(new java.awt.Color(255, 255, 255));
    btn_manageAdmin.setText("MANAGE");
    btn_manageAdmin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_manageAdmin.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_manageAdmin.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_manageAdminActionPerformed(evt);
        }
    });

    btn_addAdmin.setBackground(new java.awt.Color(0, 153, 153));
    btn_addAdmin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_addAdmin.setForeground(new java.awt.Color(255, 255, 255));
    btn_addAdmin.setText("ADD NEW");
    btn_addAdmin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_addAdmin.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_addAdmin.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_addAdminActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_adminLayout = new javax.swing.GroupLayout(pnl_admin);
    pnl_admin.setLayout(pnl_adminLayout);
    pnl_adminLayout.setHorizontalGroup(
        pnl_adminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_adminLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_adminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnl_table3, javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_adminLayout.createSequentialGroup()
                    .addComponent(txt_searchAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 321, Short.MAX_VALUE)
                    .addComponent(pnl_totalPatient1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_adminLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btn_addAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(btn_manageAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap())
    );
    pnl_adminLayout.setVerticalGroup(
        pnl_adminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_adminLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_adminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnl_totalPatient1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(txt_searchAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_table3, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(pnl_adminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btn_manageAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_addAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
    );

    jTabbedPane1.addTab("Admin", pnl_admin);

    pnl_doctor.setBackground(new java.awt.Color(248, 252, 255));
    pnl_doctor.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

    pnl_totalDoctor.setBackground(new java.awt.Color(255, 255, 255));
    pnl_totalDoctor.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));

    lbl_totalDoctor.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    lbl_totalDoctor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    lbl_totalDoctor.setText("Total Doctors");

    lbl_totalDoctorNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_totalDoctorNo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    lbl_totalDoctorNo.setText("99");

    javax.swing.GroupLayout pnl_totalDoctorLayout = new javax.swing.GroupLayout(pnl_totalDoctor);
    pnl_totalDoctor.setLayout(pnl_totalDoctorLayout);
    pnl_totalDoctorLayout.setHorizontalGroup(
        pnl_totalDoctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_totalDoctorLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_totalDoctor)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(lbl_totalDoctorNo, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
            .addContainerGap())
    );
    pnl_totalDoctorLayout.setVerticalGroup(
        pnl_totalDoctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_totalDoctorLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_totalDoctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbl_totalDoctor)
                .addComponent(lbl_totalDoctorNo))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    txt_searchDoctor.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    txt_searchDoctor.setPreferredSize(new java.awt.Dimension(73, 40));
    txt_searchDoctor.putClientProperty("FlatLaf.style", "arc: 60;");
    txt_searchDoctor.putClientProperty("JTextField.showClearButton", true);
    txt_searchDoctor.putClientProperty("JTextField.placeholderText", "  Search");
    txt_searchDoctor.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            txt_searchDoctorActionPerformed(evt);
        }
    });

    lbl_specialization.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_specialization.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    lbl_specialization.setText("Specialization:");

    cbo_FilterSpecialization.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    cbo_FilterSpecialization.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All" }));
    cbo_FilterSpecialization.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    cbo_FilterSpecialization.putClientProperty("FlatLaf.style", "arc: 20;");

    pnl_table.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_table.setToolTipText("");
    pnl_table.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_table.putClientProperty("FlatLaf.style", "arc: 30;");

    tbl_doctor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    tbl_doctor.setModel(new javax.swing.table.DefaultTableModel(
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
    tbl_doctor.setShowHorizontalLines(true);
    tbl_doctor.setShowVerticalLines(true);
    tbl_doctor.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_doctor.setRowHeight(30);
    tbl_doctor.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_doctor.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_doctor.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_doctor.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // Light Grey
    pnl_table.setViewportView(tbl_doctor);

    btn_manageDoctor.setBackground(new java.awt.Color(64, 157, 255));
    btn_manageDoctor.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_manageDoctor.setForeground(new java.awt.Color(255, 255, 255));
    btn_manageDoctor.setText("MANAGE");
    btn_manageDoctor.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_manageDoctor.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_manageDoctor.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_manageDoctorActionPerformed(evt);
        }
    });

    btn_addDoctor.setBackground(new java.awt.Color(0, 153, 153));
    btn_addDoctor.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_addDoctor.setForeground(new java.awt.Color(255, 255, 255));
    btn_addDoctor.setText("ADD NEW");
    btn_addDoctor.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_addDoctor.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_addDoctor.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_addDoctorActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_doctorLayout = new javax.swing.GroupLayout(pnl_doctor);
    pnl_doctor.setLayout(pnl_doctorLayout);
    pnl_doctorLayout.setHorizontalGroup(
        pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_doctorLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(pnl_table)
                .addGroup(pnl_doctorLayout.createSequentialGroup()
                    .addComponent(txt_searchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(lbl_specialization)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(cbo_FilterSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                    .addComponent(pnl_totalDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(pnl_doctorLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btn_addDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(btn_manageDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap())
    );
    pnl_doctorLayout.setVerticalGroup(
        pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_doctorLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnl_totalDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_specialization)
                    .addComponent(cbo_FilterSpecialization, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_searchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(pnl_table, javax.swing.GroupLayout.DEFAULT_SIZE, 369, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btn_manageDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_addDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
    );

    jTabbedPane1.addTab("Doctor", pnl_doctor);

    pnl_patient.setBackground(new java.awt.Color(248, 252, 255));

    pnl_totalPatient.setBackground(new java.awt.Color(255, 255, 255));
    pnl_totalPatient.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));

    lbl_totalPatient.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    lbl_totalPatient.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    lbl_totalPatient.setText("Total Patients");

    lbl_totalPatientNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_totalPatientNo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    lbl_totalPatientNo.setText("99");

    javax.swing.GroupLayout pnl_totalPatientLayout = new javax.swing.GroupLayout(pnl_totalPatient);
    pnl_totalPatient.setLayout(pnl_totalPatientLayout);
    pnl_totalPatientLayout.setHorizontalGroup(
        pnl_totalPatientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_totalPatientLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_totalPatient)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(lbl_totalPatientNo, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
            .addContainerGap())
    );
    pnl_totalPatientLayout.setVerticalGroup(
        pnl_totalPatientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_totalPatientLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_totalPatientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbl_totalPatient)
                .addComponent(lbl_totalPatientNo))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    txt_searchPatient.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    txt_searchPatient.setPreferredSize(new java.awt.Dimension(73, 40));
    txt_searchPatient.putClientProperty("FlatLaf.style", "arc: 60;");
    txt_searchPatient.putClientProperty("JTextField.showClearButton", true);
    txt_searchPatient.putClientProperty("JTextField.placeholderText", "  Search");
    txt_searchPatient.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            txt_searchPatientActionPerformed(evt);
        }
    });

    pnl_table1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_table1.setToolTipText("");
    pnl_table1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_table1.putClientProperty("FlatLaf.style", "arc: 30;");

    tbl_patient.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    tbl_patient.setModel(new javax.swing.table.DefaultTableModel(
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
    tbl_patient.setShowHorizontalLines(true);
    tbl_patient.setShowVerticalLines(true);
    tbl_patient.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_patient.setRowHeight(30);
    tbl_patient.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_patient.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_patient.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_patient.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // 浅灰
    pnl_table1.setViewportView(tbl_patient);

    btn_managePatient.setBackground(new java.awt.Color(64, 157, 255));
    btn_managePatient.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_managePatient.setForeground(new java.awt.Color(255, 255, 255));
    btn_managePatient.setText("MANAGE");
    btn_managePatient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_managePatient.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_managePatient.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_managePatientActionPerformed(evt);
        }
    });

    btn_addPatient.setBackground(new java.awt.Color(0, 153, 153));
    btn_addPatient.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_addPatient.setForeground(new java.awt.Color(255, 255, 255));
    btn_addPatient.setText("ADD NEW");
    btn_addPatient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_addPatient.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_addPatient.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_addPatientActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_patientLayout = new javax.swing.GroupLayout(pnl_patient);
    pnl_patient.setLayout(pnl_patientLayout);
    pnl_patientLayout.setHorizontalGroup(
        pnl_patientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_patientLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_patientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnl_table1, javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_patientLayout.createSequentialGroup()
                    .addComponent(txt_searchPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 311, Short.MAX_VALUE)
                    .addComponent(pnl_totalPatient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_patientLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btn_addPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(btn_managePatient, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap())
    );
    pnl_patientLayout.setVerticalGroup(
        pnl_patientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_patientLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_patientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnl_totalPatient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(txt_searchPatient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_table1, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(pnl_patientLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btn_managePatient, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_addPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
    );

    jTabbedPane1.addTab("Patient", pnl_patient);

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
                    .addGap(0, 0, Short.MAX_VALUE))
                .addComponent(jTabbedPane1))
            .addContainerGap())
    );
    pnl_backgroundLayout.setVerticalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 514, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
        .addComponent(pnl_navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    // ===== Patient Tab Initialization and Search =====
    private void initPatientTab() {
        try {
            loadPatientsFromFile();
            populatePatientTable();
            updatePatientTotalLabel();
            wirePatientSearchListener();
            applyPatientSearch();
        } catch (Exception ex) {
            logger.severe("Failed to initialize Patient tab: " + ex.getMessage());
        }
    }

    private void loadPatientsFromFile() {
        patientMaster.clear();
        try {
            String path = FileHelper.getBaseDirectory() + "user/Patient.txt";
            List<String> lines = FileHelper.readDataToList(path);
            for (String line : lines) {
                if (line == null) continue;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) continue; // skip empty/comment
                String[] t = trimmed.split("~", -1);
                // Expected mapping based on Patient.txt header:
                // 0 ID, 3 Name, 6 Phone Number, 10 Last Login, 11 DOB, 12 Gender, 14 Blood Type
                if (t.length >= 17) {
                    String[] row = new String[] {
                        t[0].trim(),  // ID
                        t[3].trim(),  // Name
                        t[12].trim(), // Gender
                        t[11].trim(), // DOB
                        t[6].trim(),  // Phone Number
                        t[14].trim(), // Blood Type
                        t[10].trim()  // Last Login
                    };
                    patientMaster.add(row);
                } else {
                    logger.warning("Skipping malformed patient line: " + trimmed);
                }
            }
        } catch (Exception ex) {
            logger.severe("Error loading patients: " + ex.getMessage());
        }
    }

    private void populatePatientTable() {
        String[] columns = {"ID", "Name", "Gender", "DOB", "Phone Number", "Blood Type", "Last Login"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        for (String[] row : patientMaster) {
            model.addRow(row);
        }
        tbl_patient.setModel(model);
        // Attach a sorter for filtering/searching
        patientSorter = new TableRowSorter<>(model);
        tbl_patient.setRowSorter(patientSorter);
    }

    private void updatePatientTotalLabel() {
        lbl_totalPatientNo.setText(String.valueOf(patientMaster.size()));
        dTotalPatient = String.valueOf(patientMaster.size());
    }

    private void wirePatientSearchListener() {
        if (!patientListenersWired) {
            txt_searchPatient.getDocument().addDocumentListener(new DocumentListener() {
                @Override public void insertUpdate(DocumentEvent e) { applyPatientSearch(); }
                @Override public void removeUpdate(DocumentEvent e) { applyPatientSearch(); }
                @Override public void changedUpdate(DocumentEvent e) { applyPatientSearch(); }
            });
            // Toggle Manage Patient button visibility based on table selection
            tbl_patient.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    int viewRow = tbl_patient.getSelectedRow();
                    btn_managePatient.setVisible(viewRow >= 0);
                    if (viewRow >= 0) {
                        int modelRow = tbl_patient.convertRowIndexToModel(viewRow);
                        Object val = tbl_patient.getModel().getValueAt(modelRow, 0);
                        selectedPatientID = (val != null) ? val.toString() : null;
                    } else {
                        selectedPatientID = null;
                    }
                }
            });
            patientListenersWired = true;
        }
    }

    private void applyPatientSearch() {
        if (patientSorter == null) {
            if (tbl_patient.getModel() instanceof DefaultTableModel dtm) {
                patientSorter = new TableRowSorter<>(dtm);
                tbl_patient.setRowSorter(patientSorter);
            } else {
                return;
            }
        }
        String keyword = txt_searchPatient.getText() != null ? txt_searchPatient.getText().trim() : "";
        if (keyword.isEmpty()) {
            patientSorter.setRowFilter(null);
            return;
        }
        List<RowFilter<Object,Object>> keywordSubs = new ArrayList<>();
        int[] columns = {1,2,3,4,5,6}; // Name, Gender, DOB, Phone, Blood Type, Last Login
        for (int col : columns) {
            keywordSubs.add(RowFilter.regexFilter("(?i).*" + Pattern.quote(keyword) + ".*", col));
        }
        patientSorter.setRowFilter(RowFilter.orFilter(keywordSubs));
    }
    
    // ===== Admin Tab Initialization and Search =====
    private void initAdminTab() {
        try {
            loadAdminsFromFile();
            populateAdminTable();
            updateAdminTotalLabel();
            wireAdminSearchListener();
            applyAdminSearch();
        } catch (Exception ex) {
            logger.severe("Failed to initialize Admin tab: " + ex.getMessage());
        }
    }

    private void loadAdminsFromFile() {
        adminMaster.clear();
        try {
            String path = FileHelper.getBaseDirectory() + "user/Admin.txt";
            List<String> lines = FileHelper.readDataToList(path);
            for (String line : lines) {
                if (line == null) continue;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) continue; // skip empty/comment
                String[] t = trimmed.split("~", -1);
                // Expected mapping based on Admin.txt header:
                // 0 ID, 1 Username, 3 Name, 4 IC, 5 Email, 6 Phone Number, 10 Last Login, 11 DOB, 12 Gender
                if (t.length >= 13) {
                    String[] row = new String[] {
                        t[0].trim(),  // ID
                        t[1].trim(),  // Username
                        t[3].trim(),  // Name
                        t[4].trim(),  // IC
                        t[5].trim(),  // Email
                        t[6].trim(),  // Phone Number
                        t[11].trim(), // DOB
                        t[12].trim(), // Gender
                        t[10].trim()  // Last Login
                    };
                    adminMaster.add(row);
                } else {
                    logger.warning("Skipping malformed admin line: " + trimmed);
                }
            }
        } catch (Exception ex) {
            logger.severe("Error loading admins: " + ex.getMessage());
        }
    }

    private void populateAdminTable() {
        String[] columns = {"ID", "Username", "Name", "IC", "Email", "Phone Number", "DOB", "Gender", "Last Login"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        for (String[] row : adminMaster) {
            model.addRow(row);
        }
        tbl_admin.setModel(model);
        // Attach a sorter for filtering/searching
        adminSorter = new TableRowSorter<>(model);
        tbl_admin.setRowSorter(adminSorter);
    }

    private void updateAdminTotalLabel() {
        lbl_totalAdminNo.setText(String.valueOf(adminMaster.size()));
        dTotalAdmin = String.valueOf(adminMaster.size());
    }

    private void wireAdminSearchListener() {
        if (!adminListenersWired) {
            txt_searchAdmin.getDocument().addDocumentListener(new DocumentListener() {
                @Override public void insertUpdate(DocumentEvent e) { applyAdminSearch(); }
                @Override public void removeUpdate(DocumentEvent e) { applyAdminSearch(); }
                @Override public void changedUpdate(DocumentEvent e) { applyAdminSearch(); }
            });
            // Toggle Manage Admin button visibility based on table selection
            tbl_admin.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    int viewRow = tbl_admin.getSelectedRow();
                    btn_manageAdmin.setVisible(viewRow >= 0);
                    if (viewRow >= 0) {
                        int modelRow = tbl_admin.convertRowIndexToModel(viewRow);
                        Object val = tbl_admin.getModel().getValueAt(modelRow, 0);
                        selectedAdminID = (val != null) ? val.toString() : null;
                    } else {
                        selectedAdminID = null;
                    }
                }
            });
            adminListenersWired = true;
        }
    }

    private void applyAdminSearch() {
        if (adminSorter == null) {
            if (tbl_admin.getModel() instanceof DefaultTableModel dtm) {
                adminSorter = new TableRowSorter<>(dtm);
                tbl_admin.setRowSorter(adminSorter);
            } else {
                return;
            }
        }
        String keyword = txt_searchAdmin.getText() != null ? txt_searchAdmin.getText().trim() : "";
        if (keyword.isEmpty()) {
            adminSorter.setRowFilter(null);
            return;
        }
        List<RowFilter<Object,Object>> keywordSubs = new ArrayList<>();
        int[] columns = {1,2,3,4,5,6,7,8}; // Username, Name, IC, Email, Phone Number, DOB, Gender, Last Login
        for (int col : columns) {
            keywordSubs.add(RowFilter.regexFilter("(?i).*" + Pattern.quote(keyword) + ".*", col));
        }
        adminSorter.setRowFilter(RowFilter.orFilter(keywordSubs));
    }
    
    private void txt_searchDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_searchDoctorActionPerformed

    }//GEN-LAST:event_txt_searchDoctorActionPerformed

    private void btn_manageDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_manageDoctorActionPerformed

        // Ensure UploadProfilePicForm uses Doctor directory for related uploads
        UploadProfilePicForm.setDefaultRole("Doctor");

        // Open ManageDoctorFrame and refresh doctor tab when it is closed
        String selectedId = getDoctorID();
        if (selectedId == null || selectedId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a doctor first.", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        ManageDoctorFrame frame = new ManageDoctorFrame(selectedId);
        frame.setVisible(true);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                initDoctorTab();
                // Hide again until a row is selected
                btn_manageDoctor.setVisible(false);
            }
            @Override
            public void windowClosing(WindowEvent e) {
                initDoctorTab();
                btn_manageDoctor.setVisible(false);
            }
        });

    }//GEN-LAST:event_btn_manageDoctorActionPerformed

    private void btn_addDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addDoctorActionPerformed

        // Ensure UploadProfilePicForm uses Doctor directory for related uploads
        UploadProfilePicForm.setDefaultRole("Doctor");

        // Open RegisterDoctorFrame and refresh doctor tab when it is closed
        RegisterDoctorFrame frame = new RegisterDoctorFrame();
        frame.setVisible(true);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                initDoctorTab();
                // Hide again until a row is selected
                btn_manageDoctor.setVisible(false);
            }
            @Override
            public void windowClosing(WindowEvent e) {
                initDoctorTab();
                btn_manageDoctor.setVisible(false);
            }
        });

    }//GEN-LAST:event_btn_addDoctorActionPerformed

    private void txt_searchPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_searchPatientActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_searchPatientActionPerformed

    private void btn_managePatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_managePatientActionPerformed
        // Set default role for UploadProfilePicForm to Patient for patient-related operations
        UploadProfilePicForm.setDefaultRole("Patient");
        
        // Open ManagePatientFrame and refresh doctor tab when it is closed
        String patientId = getSelectedPatientID();
        ManagePatientFrame frame = (patientId != null && !patientId.isEmpty()) ? new ManagePatientFrame(patientId) : new ManagePatientFrame();
        frame.setVisible(true);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                initPatientTab();
            }
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                initPatientTab();
            }
        });
    }//GEN-LAST:event_btn_managePatientActionPerformed

    private void btn_addPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addPatientActionPerformed
        // Set default role for UploadProfilePicForm to Patient for patient-related operations
        UploadProfilePicForm.setDefaultRole("Patient");
        
        // Open RegisterPatientFrame and refresh doctor tab when it is closed
        RegisterPatientFrame frame = new RegisterPatientFrame();
        frame.setVisible(true);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                initDoctorTab();
            }
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                initDoctorTab();
            }
        });
    }//GEN-LAST:event_btn_addPatientActionPerformed

    private void btn_dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dashboardActionPerformed
        // TODO add your handling code here:
        new DashboardForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dashboardActionPerformed

    private void btn_logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_logoutActionPerformed
        // TODO add your handling code here:
        new HomepageFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_logoutActionPerformed

    private void txt_searchAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_searchAdminActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_searchAdminActionPerformed

    private void btn_manageAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_manageAdminActionPerformed
        // Ensure UploadProfilePicForm uses Admin directory for related uploads
        UploadProfilePicForm.setDefaultRole("Admin");

        String adminId = getSelectedAdminID();
        if (adminId == null || adminId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select an admin first.", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        ManageAdminFrame frame = new ManageAdminFrame(adminId);
        frame.setVisible(true);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                initAdminTab();
                btn_manageAdmin.setVisible(false);
            }
            @Override
            public void windowClosing(WindowEvent e) {
                initAdminTab();
                btn_manageAdmin.setVisible(false);
            }
        });
    }//GEN-LAST:event_btn_manageAdminActionPerformed

    private void btn_addAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addAdminActionPerformed
        // Ensure UploadProfilePicForm uses Admin directory for related uploads
        UploadProfilePicForm.setDefaultRole("Admin");

        RegisterAdminFrame frame = new RegisterAdminFrame();
        frame.setVisible(true);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                initAdminTab();
                btn_manageAdmin.setVisible(false);
            }
            @Override
            public void windowClosing(WindowEvent e) {
                initAdminTab();
                btn_manageAdmin.setVisible(false);
            }
        });
    }//GEN-LAST:event_btn_addAdminActionPerformed

    // Helper: get selected admin ID
    public String getSelectedAdminID() {
        return selectedAdminID;
    }

    // Getter method: get selected doctor's ID (returns null if none)
    public String getDoctorID() {
        int viewRow = tbl_doctor.getSelectedRow();
        if (viewRow < 0) return null;
        int modelRow = tbl_doctor.convertRowIndexToModel(viewRow);
        Object val = tbl_doctor.getModel().getValueAt(modelRow, 0);
        return val != null ? val.toString() : null;
    }

    public String getSelectedPatientID() {
        return selectedPatientID;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_addAdmin;
    private javax.swing.JButton btn_addDoctor;
    private javax.swing.JButton btn_addPatient;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_manageAdmin;
    private javax.swing.JButton btn_manageDoctor;
    private javax.swing.JButton btn_managePatient;
    private javax.swing.JButton btn_profile;
    private javax.swing.JComboBox<String> cbo_FilterSpecialization;
    private javax.swing.JButton jButton9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_specialization;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_totalAdmin;
    private javax.swing.JLabel lbl_totalAdminNo;
    private javax.swing.JLabel lbl_totalDoctor;
    private javax.swing.JLabel lbl_totalDoctorNo;
    private javax.swing.JLabel lbl_totalPatient;
    private javax.swing.JLabel lbl_totalPatientNo;
    private javax.swing.JPanel pnl_admin;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_doctor;
    private javax.swing.JPanel pnl_navigation;
    private javax.swing.JPanel pnl_patient;
    private javax.swing.JScrollPane pnl_table;
    private javax.swing.JScrollPane pnl_table1;
    private javax.swing.JScrollPane pnl_table3;
    private javax.swing.JPanel pnl_totalDoctor;
    private javax.swing.JPanel pnl_totalPatient;
    private javax.swing.JPanel pnl_totalPatient1;
    private javax.swing.JTable tbl_admin;
    private javax.swing.JTable tbl_doctor;
    private javax.swing.JTable tbl_patient;
    private javax.swing.JTextField txt_searchAdmin;
    private javax.swing.JTextField txt_searchDoctor;
    private javax.swing.JTextField txt_searchPatient;
    // End of variables declaration//GEN-END:variables

    private static String dTotalAdmin, dTotalDoc, dTotalPatient;
    
    public static String getdTotalAdmin() {
        return dTotalAdmin;
    }
    
    public static String getdTotalDoc() {
        return dTotalDoc;
    }
    
    public static String getdTotalPatient() {
        return dTotalPatient;
    }
}