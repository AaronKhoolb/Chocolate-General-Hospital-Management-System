/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.admin;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import backend.utility.FileHelper;
import backend.utility.IconHelper;
import frontend.guest.HomepageFrame;
import javax.swing.SwingConstants;

/**
 *
 * @author Aaron
 */
public class HealthcareProgramFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HealthcareProgramFrame.class.getName());
    
    /**
     * Creates new form AssistanceForm
     */
    public HealthcareProgramFrame() {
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

        // Initialize profile icon from SessionContext
        try {
            String role = backend.models.SessionContext.getRole();
            String p = backend.models.SessionContext.getProfilePicture();
            String fileName = p;
            if (fileName != null && (fileName.contains("/") || fileName.contains("\\"))) {
                int idx = Math.max(fileName.lastIndexOf('/'), fileName.lastIndexOf('\\'));
                fileName = fileName.substring(idx + 1);
            }
            javax.swing.ImageIcon profileIcon = "Superuser".equals(role)
                    ? backend.utility.IconHelper.getSuperuserIcon()
                    : backend.utility.IconHelper.getAdminIcon(fileName);
            if (profileIcon != null) {
                btn_profile.setIcon(backend.utility.IconHelper.resizeIcon(profileIcon, 85, 85));
            }
        } catch (Exception ex) {
            javax.swing.ImageIcon def = "Superuser".equals(backend.models.SessionContext.getRole())
                    ? backend.utility.IconHelper.getSuperuserIcon()
                    : backend.utility.IconHelper.getdefaultAdminIcon();
            if (def != null) {
                btn_profile.setIcon(backend.utility.IconHelper.resizeIcon(def, 85, 85));
            }
        }
        initAllUI();
        ReadData2Programs();
        ReadParticipantsData2tbl();
    }
    
    // Settings for my Flatlaf theme UI compponent
    private void initAllUI() {
        // set the icon placement ABOVE the title
        jTabbedPane1.putClientProperty("JTabbedPane.tabIconPlacement", SwingConstants.TOP);

        // set icon for the first tab
        jTabbedPane1.setIconAt(0, IconHelper.resizeIcon(IconHelper.getGeneralSettingsIcon(), 25, 25));
        jTabbedPane1.setIconAt(1, IconHelper.resizeIcon(IconHelper.getParticipantsIcon(), 25, 25));
        
        // set tab width
        jTabbedPane1.putClientProperty("JTabbedPane.minimumTabWidth", 100);
        jTabbedPane1.putClientProperty("JTabbedPane.maximumTabWidth", 100);
    }
    
    private String ProgramsIconName;
    
    // Healthcare Programs
    private void ReadData2Programs() {
        List<String> ProgramsList = FileHelper.readAllLinesToList("src/assets/data/Program/ProgramsInfo.txt");
        int SelectedProgramsID = cbo_SelectPrograms.getSelectedIndex() + 1;
        ProgramsIconName = String.valueOf(SelectedProgramsID);

        // Defaults
        String Title = "";
        String Description = "";
        String Details = "";
        String Schedule = "";

        // Reset schedule UI to default
        if (cbo_schedule.getItemCount() > 0) {
            cbo_schedule.setSelectedIndex(0); // Select a schedule
        }
        lst_schedule.clearSelection();
        lst_schedule.setEnabled(false);

        if (ProgramsList != null && !ProgramsList.isEmpty()) {
            for (int i = 0; i < ProgramsList.size(); i++) {
                String ProgramsLine = ProgramsList.get(i);
                if (ProgramsLine == null) continue;
                ProgramsLine = ProgramsLine.trim();
                if (ProgramsLine.isEmpty()) continue;

                String[] parts = ProgramsLine.split("~", -1);

                // Skip header or invalid line
                if (i == 0 || parts.length < 4) {
                    continue;
                }

                int fileID;
                try {
                    fileID = Integer.parseInt(parts[0].trim());
                } catch (NumberFormatException ex) {
                    continue; // not a data line
                }

                if (SelectedProgramsID == fileID) {
                    Title = parts.length > 1 ? parts[1].trim() : "";
                    Description = parts.length > 2 ? parts[2].trim() : "";
                    Details = parts.length > 3 ? parts[3].trim() : "";
                    Schedule = parts.length > 4 ? parts[4].trim() : "";
                    break;
                }
            }
        }

        txt_title.setText(Title);
        txt_Sdescription11.setText(Description);
        txt_details.setText(Details);

        // Apply schedule to UI
        if (Schedule != null && !Schedule.isEmpty()) {
            String sched = Schedule.trim();
            if (sched.equalsIgnoreCase("Year-round")) {
                cbo_schedule.setSelectedItem("Year-round");
                lst_schedule.clearSelection();
                lst_schedule.setEnabled(false);
            } else {
                // Treat as weekly pattern with specific days, e.g., "Mon, Wed, Fri" or "Monday"
                cbo_schedule.setSelectedItem("Weekly");
                java.util.List<Integer> dayIdx = new java.util.ArrayList<>();
                String[] tokens = sched.split("\\s*,\\s*");
                for (String t : tokens) {
                    if (t == null) continue;
                    String d = t.trim().toLowerCase();
                    switch (d) {
                        case "mon":
                        case "monday":
                            dayIdx.add(0); break;
                        case "tue":
                        case "tues":
                        case "tuesday":
                            dayIdx.add(1); break;
                        case "wed":
                        case "wednesday":
                            dayIdx.add(2); break;
                        case "thu":
                        case "thur":
                        case "thurs":
                        case "thursday":
                            dayIdx.add(3); break;
                        case "fri":
                        case "friday":
                            dayIdx.add(4); break;
                        case "sat":
                        case "saturday":
                            dayIdx.add(5); break;
                        case "sun":
                        case "sunday":
                            dayIdx.add(6); break;
                        default:
                            // ignore unknown token
                            break;
                    }
                }
                // set selected indices if any
                if (!dayIdx.isEmpty()) {
                    int[] idxArr = new int[dayIdx.size()];
                    for (int i = 0; i < dayIdx.size(); i++) idxArr[i] = dayIdx.get(i);
                    lst_schedule.setSelectedIndices(idxArr);
                } else {
                    lst_schedule.clearSelection();
                }
                lst_schedule.setEnabled(true);
            }
        } else {
            // No schedule info
            cbo_schedule.setSelectedItem("Select a schedule");
            lst_schedule.clearSelection();
            lst_schedule.setEnabled(false);
        }

        // Ensure enable/disable is driven by combo selection
        updateScheduleEnablement();

        switch (SelectedProgramsID) {
            case 1:
                lbl_Pic.setIcon(IconHelper.resizeIcon(IconHelper.getHP1Icon(), 200, 150));
                break;
            case 2:
                lbl_Pic.setIcon(IconHelper.resizeIcon(IconHelper.getHP2Icon(), 200, 150));
                break;
            case 3:
                lbl_Pic.setIcon(IconHelper.resizeIcon(IconHelper.getHP3Icon(), 200, 150));
                break;
            case 4:
                lbl_Pic.setIcon(IconHelper.resizeIcon(IconHelper.getHP4Icon(), 200, 150));
                break;
            default:
                break;
        }
    }
    
    public String getProgramsIconName() {
        return ProgramsIconName;
    }
    
    private void ReadParticipantsData2tbl() {
        try {
            // 1) Build PatientID -> PatientName map from user/Patient.txt (skip header)
            String patientPath = FileHelper.getBaseDirectory() + "user/Patient.txt";
            List<String> patientLines = FileHelper.readDataToList(patientPath);
            Map<String, String> idToName = new HashMap<>();
            if (patientLines != null) {
                for (String pl : patientLines) {
                    if (pl == null) continue;
                    String trimmed = pl.trim();
                    if (trimmed.isEmpty()) continue;
                    String[] t = trimmed.split("~", -1);
                    // Expected mapping: 0 ID, 3 Name
                    if (t.length >= 4) {
                        String id = t[0].trim();
                        String name = t[3].trim();
                        if (!id.isEmpty()) idToName.put(id, name);
                    }
                }
            }

            // 2) Build ProgramID -> Program Title map from Program/ProgramsInfo.txt (skip header)
            String programPath = FileHelper.getBaseDirectory() + "Program/ProgramsInfo.txt";
            List<String> programLines = FileHelper.readDataToList(programPath);
            Map<String, String> programIdToTitle = new HashMap<>();
            if (programLines != null) {
                for (String pl : programLines) {
                    if (pl == null) continue;
                    String trimmed = pl.trim();
                    if (trimmed.isEmpty()) continue;
                    String[] p = trimmed.split("~", -1);
                    // Expected mapping: 0 ID, 1 Title
                    if (p.length >= 2) {
                        String pid = p[0].trim();
                        String title = p[1].trim();
                        if (!pid.isEmpty()) programIdToTitle.put(pid, title);
                    }
                }
            }

            // 3) Read participants data and populate table
            String path = FileHelper.getBaseDirectory() + "Program/Participants.txt";
            java.util.List<String> lines = FileHelper.readDataToList(path); // skip header

            String[] columns = new String[] { "Program ID", "Program Name", "Patient ID", "Patient Name", "Date", "Time Slot" };
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // table not editable
                }
            };

            if (lines != null) {
                for (String line : lines) {
                    if (line == null) continue;
                    line = line.trim();
                    if (line.isEmpty()) continue;

                    String[] parts = line.split("~", -1);
                    String programId = parts.length > 0 ? parts[0].trim() : "";
                    String patientId = parts.length > 1 ? parts[1].trim() : "";
                    String date = parts.length > 2 ? parts[2].trim() : "";
                    String timeSlot = parts.length > 3 ? parts[3].trim() : "";

                    String programName = programIdToTitle.getOrDefault(programId, "");
                    String patientName = idToName.getOrDefault(patientId, "");

                    model.addRow(new String[] { programId, programName, patientId, patientName, date, timeSlot });
                }
            }

            tbl_participants.setModel(model);

            // 4) Adjust column widths: Program ID and Patient ID should be short
            javax.swing.table.TableColumnModel cm = tbl_participants.getColumnModel();
            if (cm.getColumnCount() >= 6) {
                cm.getColumn(0).setPreferredWidth(100);  // Program ID (short)
                cm.getColumn(1).setPreferredWidth(220); // Program Name
                cm.getColumn(2).setPreferredWidth(100); // Patient ID (short)
                cm.getColumn(3).setPreferredWidth(200); // Patient Name
                cm.getColumn(4).setPreferredWidth(120); // Date
                cm.getColumn(5).setPreferredWidth(120); // Time Slot
            }
        } catch (Exception ex) {
            logger.warning("Failed to load participants table: " + ex.getMessage());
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
        lbl_title = new javax.swing.JLabel();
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
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        cbo_schedule = new javax.swing.JComboBox<>();
        lbl_image = new javax.swing.JLabel();
        cbo_SelectPrograms = new javax.swing.JComboBox<>();
        pnl_image = new javax.swing.JPanel();
        lbl_Pic = new javax.swing.JLabel();
        btn_changePic = new javax.swing.JButton();
        lbl_ProgramTitle = new javax.swing.JLabel();
        txt_title = new javax.swing.JTextField();
        lbl_description = new javax.swing.JLabel();
        pnl_Sdescription11 = new javax.swing.JScrollPane();
        txt_Sdescription11 = new javax.swing.JTextArea();
        btn_save = new javax.swing.JButton();
        lbl_details = new javax.swing.JLabel();
        pnl_details = new javax.swing.JScrollPane();
        txt_details = new javax.swing.JTextArea();
        lbl_schedule = new javax.swing.JLabel();
        pnl_schedule = new javax.swing.JScrollPane();
        lst_schedule = new javax.swing.JList<>();
        jPanel2 = new javax.swing.JPanel();
        pnl_participants = new javax.swing.JScrollPane();
        tbl_participants = new javax.swing.JTable();
        btn_delete = new javax.swing.JButton();
        btn_manage = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(248, 252, 255));

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lbl_title.setText("Healthcare Program");
        lbl_title.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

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

        btn_HealthcarePrograms.setBackground(new java.awt.Color(107, 181, 255));
        btn_HealthcarePrograms.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btn_HealthcarePrograms.setForeground(new java.awt.Color(0, 58, 117));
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

        jTabbedPane1.setBackground(new java.awt.Color(248, 252, 255));

        jScrollPane1.setBorder(null);
        jScrollPane1.setOpaque(false);

        jPanel1.setBackground(new java.awt.Color(248, 252, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(570, 915));

        cbo_schedule.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_schedule.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a schedule", "Year-round", "Weekly" }));
        cbo_schedule.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_schedule.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_schedule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_scheduleActionPerformed(evt);
            }
        });

        lbl_image.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_image.setText("Image:");

        cbo_SelectPrograms.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        cbo_SelectPrograms.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Healthcare Programs 1", "Healthcare Programs 2", "Healthcare Programs 3", "Healthcare Programs 4", "Healthcare Programs 5" }));
        cbo_SelectPrograms.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_SelectPrograms.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_SelectPrograms.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_SelectProgramsActionPerformed(evt);
            }
        });

        pnl_image.setBackground(new java.awt.Color(223, 241, 255));
        pnl_image.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Pic.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_changePic.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_changePic.setText("Change Image");
        btn_changePic.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_changePic.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_changePic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_changePicActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_imageLayout = new javax.swing.GroupLayout(pnl_image);
        pnl_image.setLayout(pnl_imageLayout);
        pnl_imageLayout.setHorizontalGroup(
            pnl_imageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_imageLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_imageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_changePic, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_Pic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_imageLayout.setVerticalGroup(
            pnl_imageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_imageLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Pic, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_changePic, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        lbl_ProgramTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ProgramTitle.setText("Title:");

        txt_title.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_title.putClientProperty("JTextField.showClearButton", true);
        txt_title.putClientProperty("JTextField.placeholderText", "Enter title");
        txt_title.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_title.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_title.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_titleActionPerformed(evt);
            }
        });

        lbl_description.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_description.setText("Description:");

        pnl_Sdescription11.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdescription11.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdescription11.putClientProperty("FlatLaf.style", "arc: 20;");

        txt_Sdescription11.setColumns(20);
        txt_Sdescription11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdescription11.setLineWrap(true);
        txt_Sdescription11.setRows(5);
        txt_Sdescription11.setWrapStyleWord(true);
        pnl_Sdescription11.setViewportView(txt_Sdescription11);

        btn_save.setBackground(new java.awt.Color(64, 157, 255));
        btn_save.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_save.setForeground(new java.awt.Color(255, 255, 255));
        btn_save.setText("SAVE");
        btn_save.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_save.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_saveActionPerformed(evt);
            }
        });

        lbl_details.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_details.setText("Details:");

        pnl_details.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_details.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_details.putClientProperty("FlatLaf.style", "arc: 20;");

        txt_details.setColumns(20);
        txt_details.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_details.setLineWrap(true);
        txt_details.setRows(5);
        txt_details.setWrapStyleWord(true);
        pnl_details.setViewportView(txt_details);

        lbl_schedule.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_schedule.setText("Schedule:");

        pnl_schedule.putClientProperty("FlatLaf.style", "arc: 15;");

        lst_schedule.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lst_schedule.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lst_schedule.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lst_schedule.setFixedCellHeight(25);
        lst_schedule.putClientProperty("FlatLaf.style", "selectionArc: 8;");
        pnl_schedule.setViewportView(lst_schedule);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbo_SelectPrograms, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lbl_image)
                        .addGap(53, 53, 53)
                        .addComponent(pnl_image, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_description)
                            .addComponent(lbl_details)
                            .addComponent(lbl_ProgramTitle)
                            .addComponent(lbl_schedule))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_details)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_title, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(pnl_schedule, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(cbo_schedule, javax.swing.GroupLayout.Alignment.LEADING, 0, 200, Short.MAX_VALUE)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(pnl_Sdescription11)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 656, Short.MAX_VALUE)
                        .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cbo_SelectPrograms, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_image)
                    .addComponent(pnl_image, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_title, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_ProgramTitle))
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_description)
                    .addComponent(pnl_Sdescription11, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_details)
                    .addComponent(pnl_details, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbo_schedule, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_schedule))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_schedule, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(410, 410, 410))
        );

        jScrollPane1.setViewportView(jPanel1);

        jTabbedPane1.addTab("Settings", jScrollPane1);

        jPanel2.setBackground(new java.awt.Color(248, 252, 255));

        pnl_participants.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_participants.setToolTipText("");
        pnl_participants.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_participants.putClientProperty("FlatLaf.style", "arc: 40;");

        tbl_participants.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tbl_participants.setModel(new javax.swing.table.DefaultTableModel(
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
    tbl_participants.setShowHorizontalLines(true);
    tbl_participants.setShowVerticalLines(true);
    tbl_participants.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_participants.setRowHeight(30);
    tbl_participants.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_participants.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_participants.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_participants.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // 浅灰
    pnl_participants.setViewportView(tbl_participants);

    btn_delete.setBackground(new java.awt.Color(221, 113, 111));
    btn_delete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_delete.setForeground(new java.awt.Color(255, 255, 255));
    btn_delete.setText("DELETE");
    btn_delete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_delete.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_delete.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_deleteActionPerformed(evt);
        }
    });

    btn_manage.setBackground(new java.awt.Color(64, 157, 255));
    btn_manage.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_manage.setForeground(new java.awt.Color(255, 255, 255));
    btn_manage.setText("ADD");
    btn_manage.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_manage.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_manage.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_manageActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
    jPanel2.setLayout(jPanel2Layout);
    jPanel2Layout.setHorizontalGroup(
        jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanel2Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btn_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(btn_manage, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(pnl_participants, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 777, Short.MAX_VALUE))
            .addContainerGap())
    );
    jPanel2Layout.setVerticalGroup(
        jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(pnl_participants, javax.swing.GroupLayout.DEFAULT_SIZE, 421, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btn_manage, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
    );

    jTabbedPane1.addTab("Participants", jPanel2);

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
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
        .addGroup(layout.createSequentialGroup()
            .addComponent(pnl_background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(0, 0, Short.MAX_VALUE))
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(pnl_background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_HealthcarePrograms;
    private javax.swing.JButton btn_HospitalInfo;
    private javax.swing.JButton btn_UserManagement;
    private javax.swing.JButton btn_activity;
    private javax.swing.JButton btn_assistance;
    private javax.swing.JButton btn_changePic;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_delete;
    private javax.swing.JButton btn_inventory;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_manage;
    private javax.swing.JButton btn_profile;
    private javax.swing.JButton btn_save;
    private javax.swing.JComboBox<String> cbo_SelectPrograms;
    private javax.swing.JComboBox<String> cbo_schedule;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lbl_Pic;
    private javax.swing.JLabel lbl_ProgramTitle;
    private javax.swing.JLabel lbl_description;
    private javax.swing.JLabel lbl_details;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_image;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_schedule;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JList<String> lst_schedule;
    private javax.swing.JScrollPane pnl_Sdescription11;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JScrollPane pnl_details;
    private javax.swing.JPanel pnl_image;
    private javax.swing.JPanel pnl_navigation;
    private javax.swing.JScrollPane pnl_participants;
    private javax.swing.JScrollPane pnl_schedule;
    private javax.swing.JTable tbl_participants;
    private javax.swing.JTextArea txt_Sdescription11;
    private javax.swing.JTextArea txt_details;
    private javax.swing.JTextField txt_title;
    // End of variables declaration//GEN-END:variables

    private void cbo_SelectProgramsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_SelectProgramsActionPerformed
        // TODO add your handling code here:
        ReadData2Programs();
    }//GEN-LAST:event_cbo_SelectProgramsActionPerformed

    private void btn_changePicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_changePicActionPerformed
        UploadProgramsIconForm frm = new UploadProgramsIconForm();
        // set target filename: HealthcareProgramFrame.getProgramsIconName() + ".png" handled in form
        frm.setFileName(this.getProgramsIconName());
        // Refresh UI when the window is closed
        frm.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ReadData2Programs();
            }
        });
        frm.setVisible(true);
    }//GEN-LAST:event_btn_changePicActionPerformed

    private void txt_titleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_titleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_titleActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        // TODO add your handling code here:
        SavePrograms();
    }//GEN-LAST:event_btn_saveActionPerformed

    private void SavePrograms() {
        try {
            // Determine selected Program ID (1-based)
            int selectedID = cbo_SelectPrograms.getSelectedIndex() + 1;

            // Gather and sanitize input fields
            String title = txt_title.getText() == null ? "" : txt_title.getText().trim();
            String description = txt_Sdescription11.getText() == null ? "" : txt_Sdescription11.getText().trim();
            String details = txt_details.getText() == null ? "" : txt_details.getText().trim();

            // Prevent delimiter and newline issues
            title = title.replace("~", "-").replace("\r", " ").replace("\n", " ");
            description = description.replace("~", "-").replace("\r", " ").replace("\n", " ");
            details = details.replace("~", "-").replace("\r", " ").replace("\n", " ");

            // Build schedule string based on UI selection
            String scheduleOut = "";
            String scheduleSel = (String) cbo_schedule.getSelectedItem();
            if (scheduleSel != null && scheduleSel.trim().equalsIgnoreCase("Year-round")) {
                scheduleOut = "Year-round";
            } else if (scheduleSel != null && scheduleSel.trim().equalsIgnoreCase("Weekly")) {
                int[] selIdx = lst_schedule.getSelectedIndices();
                if (selIdx != null && selIdx.length > 0) {
                    java.util.Arrays.sort(selIdx);
                    java.util.List<String> abbrDays = new java.util.ArrayList<>();
                    for (int i : selIdx) {
                        String day = lst_schedule.getModel().getElementAt(i);
                        String abbr;
                        switch (day) {
                            case "Monday": abbr = "Mon"; break;
                            case "Tuesday": abbr = "Tue"; break;
                            case "Wednesday": abbr = "Wed"; break;
                            case "Thursday": abbr = "Thu"; break;
                            case "Friday": abbr = "Fri"; break;
                            case "Saturday": abbr = "Sat"; break;
                            case "Sunday": abbr = "Sun"; break;
                            default: abbr = day; break;
                        }
                        abbrDays.add(abbr);
                    }
                    scheduleOut = String.join(", ", abbrDays);
                } else {
                    scheduleOut = ""; // Weekly but no day selected
                }
            } else {
                scheduleOut = ""; // Unspecified selection
            }

            // Read existing file
            String path = "src/assets/data/Program/ProgramsInfo.txt";
            java.util.List<String> lines = FileHelper.readAllLinesToList(path);
            if (lines == null || lines.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "ProgramsInfo.txt is missing or empty.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Edit the line corresponding to selected ID
            java.util.List<String> edited = new java.util.ArrayList<>(lines.size());
            boolean updated = false;
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line == null || line.trim().isEmpty()) {
                    edited.add(line);
                    continue;
                }
                String[] parts = line.split("~", -1);
                // Keep header or malformed lines unchanged
                if (i == 0 || parts.length < 1) {
                    edited.add(line);
                    continue;
                }
                int fileID;
                try {
                    fileID = Integer.parseInt(parts[0].trim());
                } catch (NumberFormatException ex) {
                    edited.add(line);
                    continue;
                }

                if (fileID == selectedID) {
                    String newLine = fileID + "~" + title + "~" + description + "~" + details + "~" + scheduleOut;
                    edited.add(newLine);
                    updated = true;
                } else {
                    edited.add(line);
                }
            }

            if (!updated) {
                javax.swing.JOptionPane.showMessageDialog(this, "Target Program ID not found in file.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Overwrite file with changes
            FileHelper.editAndOverwriteFile(path, edited);

            // Log admin action
            String adminName;
            try {
                adminName = backend.models.SessionContext.getUserName();
            } catch (Throwable t) {
                adminName = "Unknown Admin";
            }
            backend.models.assistance.ActivityLogger.logAdminAction(adminName, "Updated ProgramsInfo.txt data for ID: " + selectedID);

            // Success feedback and refresh UI
            javax.swing.JOptionPane.showMessageDialog(this, "Program updated successfully.", "Success", javax.swing.JOptionPane.PLAIN_MESSAGE, IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32));
            ReadData2Programs();
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Failed to save program.", ex);
            javax.swing.JOptionPane.showMessageDialog(this, "Failed to save program: " + ex.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Control lst_schedule enable/disable based on cbo_schedule selection
    private void updateScheduleEnablement() {
        String sel = (String) cbo_schedule.getSelectedItem();
        boolean weekly = sel != null && sel.trim().equalsIgnoreCase("Weekly");
        lst_schedule.setEnabled(weekly);
        if (!weekly) {
            lst_schedule.clearSelection();
        }
    }
    
    private void cbo_scheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_scheduleActionPerformed
        // Toggle enable/disable according to current combo selection
        updateScheduleEnablement();
    }//GEN-LAST:event_cbo_scheduleActionPerformed

    private void btn_manageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_manageActionPerformed
        // Open Register/Manage window, and refresh programs after the window is closed
        RegisterProgramForm form = new RegisterProgramForm();
        form.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                // Refresh programs and participants table after the window is closed
                ReadData2Programs();
                ReadParticipantsData2tbl();
            }
        });
        form.setVisible(true);
    }//GEN-LAST:event_btn_manageActionPerformed

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_deleteActionPerformed
        // 1) Ensure a row is selected
        int selRow = tbl_participants.getSelectedRow();
        if (selRow < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a participant to delete.", "No selection", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2) Convert to model index in case the table is sorted/filtered
        int modelRow = tbl_participants.convertRowIndexToModel(selRow);
        javax.swing.table.TableModel tm = tbl_participants.getModel();

        // 3) Extract fields according to original file format: ProgramID~PatientID~Date~Time Slot
        String programId = String.valueOf(tm.getValueAt(modelRow, 0)).trim(); // Program ID
        String patientId = String.valueOf(tm.getValueAt(modelRow, 2)).trim(); // Patient ID
        String date = String.valueOf(tm.getValueAt(modelRow, 4)).trim();      // Date
        String timeSlot = String.valueOf(tm.getValueAt(modelRow, 5)).trim();  // Time Slot
        String targetLine = programId + "~" + patientId + "~" + date + "~" + timeSlot;

        // 4) Read all lines (including header), remove first matching data line, preserve header
        String path = FileHelper.getBaseDirectory() + "Program/Participants.txt";
        java.util.List<String> allLines = FileHelper.readAllLinesToList(path);
        if (allLines == null || allLines.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Participants file is empty or missing.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        java.util.List<String> newLines = new java.util.ArrayList<>();
        boolean removed = false;

        // Preserve header as-is
        newLines.add(allLines.get(0));
        for (int i = 1; i < allLines.size(); i++) {
            String line = allLines.get(i);
            String trimmed = line == null ? "" : line.trim();
            if (!removed && trimmed.equals(targetLine)) {
                removed = true; // skip the first matching line
                continue;
            }
            newLines.add(line);
        }

        if (!removed) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selected participant record not found in file.", "Not found", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 5) Overwrite file with remaining lines
        FileHelper.editAndOverwriteFile(path, newLines);

        // 6) Refresh table and inform user
        ReadParticipantsData2tbl();
        javax.swing.JOptionPane.showMessageDialog(this, "Participant deleted successfully.", "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btn_deleteActionPerformed

    private void btn_dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dashboardActionPerformed
        // TODO add your handling code here:
        new dashboardForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_dashboardActionPerformed

    private void btn_profileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_profileActionPerformed
        // Open MyProfileSettingsForm and close current window
        new MyProfileSettingsForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_profileActionPerformed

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

    private void btn_logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_logoutActionPerformed
        // TODO add your handling code here:
        new HomepageFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_logoutActionPerformed

    private void btn_HospitalInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_HospitalInfoActionPerformed
        // TODO add your handling code here:
        new HospitalInfoFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_HospitalInfoActionPerformed

    private void btn_inventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_inventoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_inventoryActionPerformed

    private void btn_activityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_activityActionPerformed
        // TODO add your handling code here:
        new MyActivityFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_activityActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new HealthcareProgramFrame().setVisible(true));
    }

}
