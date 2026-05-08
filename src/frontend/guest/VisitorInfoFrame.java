/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.guest;

import frontend.login.*;
import backend.utility.IconHelper;
import frontend.admin.RegisterPatientFrame;
import backend.utility.FileHelper;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * Login form for user authentication
 * @author Aaron
 */
public class VisitorInfoFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VisitorInfoFrame.class.getName());
    
    /**
     * Creates new form LoginFrame
     */
    public VisitorInfoFrame() {
        initComponents();
        setupUI();
        initVisitingHours();
        initGuidelines();
        initSafetyMeasures();
        initAmenities();
        initQnA();
    }

    private void setupUI() {
        setLocationRelativeTo(null);
        setResizable(false);
        
        lbl_logo.setIcon(IconHelper.resizeIcon(IconHelper.getLogoIcon(), 50, 50));
        lbl_Safety1Icon.setIcon(IconHelper.resizeIcon(IconHelper.getSM1Icon(), 70, 70));
        lbl_Safety2Icon.setIcon(IconHelper.resizeIcon(IconHelper.getSM2Icon(), 70, 70));
        lbl_Safety3Icon.setIcon(IconHelper.resizeIcon(IconHelper.getSM3Icon(), 70, 70));
        lbl_Amenities1Icon.setIcon(IconHelper.resizeIcon(IconHelper.getA1Icon(), 70, 70));
        lbl_Amenities2Icon.setIcon(IconHelper.resizeIcon(IconHelper.getA2Icon(), 70, 70));
        lbl_Amenities3Icon.setIcon(IconHelper.resizeIcon(IconHelper.getA3Icon(), 70, 70));
        lbl_Amenities4Icon.setIcon(IconHelper.resizeIcon(IconHelper.getA4Icon(), 70, 70));
        lbl_AllowIcon.setIcon(IconHelper.resizeIcon(IconHelper.getAllowIcon(), 40, 40));
        lbl_RestrictIcon.setIcon(IconHelper.resizeIcon(IconHelper.getRestrictIcon(), 40, 40));
    }

    private void initVisitingHours() {
        try {
            String filePath = "src/assets/data/Hospital/VisitingHours.txt";
            List<String> lines = FileHelper.readDataToList(filePath);

            String[] columns = new String[] {
                "Department", "Morning Hours", "Afternoon Hours", "Evening Hours", "Notes"
            };

            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // All cells not editable
                }
            };

            for (String line : lines) {
                String[] parts = line.split("~", -1);
                String[] row = new String[5];
                for (int i = 0; i < 5; i++) {
                    row[i] = i < parts.length ? parts[i].trim() : "";
                }
                model.addRow(row);
            }

            tbl_VisitingHours.setModel(model);
        } catch (Exception ex) {
            logger.warning("Failed to initialize visiting hours: " + ex.getMessage());
        }
    }
    
    private void initGuidelines() {
        List<String> GuidelinesList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Guidelines.txt");
        String Allow = GuidelinesList.get(0);
        String Restriction = GuidelinesList.get(1);
        
        lbl_Allow.setText(Allow);
        lbl_Restrict.setText(Restriction);
    }
    
    private void initSafetyMeasures() {
        List<String> SafetyList = FileHelper.readAllLinesToList("src/assets/data/Hospital/SafetyMeasures.txt");
        
        String SM1title = SafetyList.get(1);
        String SM1description = SafetyList.get(2);
        lbl_Safety1Title.setText(SM1title);
        lbl_Safety1Description.setText(SM1description);
        
        String SM2title = SafetyList.get(4);
        String SM2description = SafetyList.get(5);
        lbl_Safety2Title.setText(SM2title);
        lbl_Safety2Description.setText(SM2description);
        
        String SM3title = SafetyList.get(7);
        String SM3description = SafetyList.get(8);
        lbl_Safety3Title.setText(SM3title);
        lbl_Safety3Description.setText(SM3description);
    }
    
    private void initAmenities() {
        List<String> AenitiesList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Amenities.txt");
        String A1title = AenitiesList.get(1);
        String A1description = AenitiesList.get(2);
        lbl_Amenities1Title.setText(A1title);
        lbl_Amenities1Description.setText(A1description);
        
        String A2title = AenitiesList.get(4);
        String A2description = AenitiesList.get(5);
        lbl_Amenities2Title.setText(A2title);
        lbl_Amenities2Description.setText(A2description);
        
        String A3title = AenitiesList.get(7);
        String A3description = AenitiesList.get(8);
        lbl_Amenities3Title.setText(A3title);
        lbl_Amenities3Description.setText(A3description);
        
        String A4title = AenitiesList.get(10);
        String A4description = AenitiesList.get(11);
        lbl_Amenities4Title.setText(A4title);
        lbl_Amenities4Description.setText(A4description);
    }
    
    private void initQnA() {
        List<String> QnAList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Question.txt");
        lbl_QnA.setText(QnAList.get(0));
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
        pnl_header = new javax.swing.JPanel();
        lbl_logo = new javax.swing.JLabel();
        btn_register = new javax.swing.JButton();
        lbl_hospital = new javax.swing.JLabel();
        btn_login = new javax.swing.JButton();
        pnl_navigation = new javax.swing.JPanel();
        btn_back = new javax.swing.JButton();
        btn_next = new javax.swing.JButton();
        lbl_path = new javax.swing.JLabel();
        pnl_centre = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnl_content = new javax.swing.JPanel();
        pnl_allow = new javax.swing.JPanel();
        lbl_AllowIcon = new javax.swing.JLabel();
        lbl_Allow = new javax.swing.JLabel();
        pnl_SafetyTitle = new javax.swing.JPanel();
        lbl_Safety3Description = new javax.swing.JLabel();
        lbl_Safety3Icon = new javax.swing.JLabel();
        lbl_Safety2Description = new javax.swing.JLabel();
        lbl_Safety3Title = new javax.swing.JLabel();
        lbl_Safety2Icon = new javax.swing.JLabel();
        lbl_Safety2Title = new javax.swing.JLabel();
        lbl_Safety1Description = new javax.swing.JLabel();
        lbl_Safety1Icon = new javax.swing.JLabel();
        lbl_Safety1Title = new javax.swing.JLabel();
        lbl_VisitingHours = new javax.swing.JLabel();
        pnl_VisitingHours = new javax.swing.JScrollPane();
        tbl_VisitingHours = new javax.swing.JTable();
        lbl_VisitorGuidelines = new javax.swing.JLabel();
        pnl_block = new javax.swing.JPanel();
        lbl_RestrictIcon = new javax.swing.JLabel();
        lbl_Restrict = new javax.swing.JLabel();
        lbl_SafetyMeasures = new javax.swing.JLabel();
        pnl_Amenities = new javax.swing.JPanel();
        lbl_Amenities1Icon = new javax.swing.JLabel();
        lbl_Amenities1Title = new javax.swing.JLabel();
        lbl_Amenities1Description = new javax.swing.JLabel();
        lbl_Amenities2Icon = new javax.swing.JLabel();
        lbl_Amenities2Title = new javax.swing.JLabel();
        lbl_Amenities2Description = new javax.swing.JLabel();
        lbl_Amenities3Icon = new javax.swing.JLabel();
        lbl_Amenities3Title = new javax.swing.JLabel();
        lbl_Amenities3Description = new javax.swing.JLabel();
        lbl_Amenities4Icon = new javax.swing.JLabel();
        lbl_Amenities4Title = new javax.swing.JLabel();
        lbl_Amenities4Description = new javax.swing.JLabel();
        lbl_VisitorAmenities = new javax.swing.JLabel();
        pnl_Question = new javax.swing.JPanel();
        lbl_QnA = new javax.swing.JLabel();
        lbl_Question = new javax.swing.JLabel();
        btn_home = new javax.swing.JButton();
        btn_services = new javax.swing.JButton();
        btn_VisitorInfo = new javax.swing.JButton();
        btn_programs = new javax.swing.JButton();
        btnAboutUs = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(224, 240, 253));

        pnl_header.putClientProperty("FlatLaf.style", "arc: 30;");
        pnl_header.setBackground(new java.awt.Color(255, 255, 255));

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_register.setBackground(new java.awt.Color(64, 157, 255));
        btn_register.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btn_register.setForeground(new java.awt.Color(255, 255, 255));
        btn_register.setText("Register");
        btn_register.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_register.putClientProperty("FlatLaf.style", "arc: 999;");
        btn_register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registerActionPerformed(evt);
            }
        });

        lbl_hospital.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_hospital.setText("CHOCOLATE GENERAL HOSPITAL MANAGEMENT SYSTEM");

        btn_login.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btn_login.setText("Login");
        btn_login.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_login.putClientProperty("FlatLaf.style", "arc: 999;");
        btn_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_loginActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_headerLayout = new javax.swing.GroupLayout(pnl_header);
        pnl_header.setLayout(pnl_headerLayout);
        pnl_headerLayout.setHorizontalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_headerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_hospital)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_login, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_register, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );
        pnl_headerLayout.setVerticalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_logo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_headerLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_register, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_login, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
            .addComponent(lbl_hospital, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnl_navigation.putClientProperty("FlatLaf.style", "arc: 30;");
        pnl_navigation.setBackground(new java.awt.Color(255, 255, 255));

        btn_back.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btn_back.setForeground(new java.awt.Color(66, 142, 206));
        btn_back.setText("← Back");
        btn_back.setBorder(null);
        btn_back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_back.setOpaque(true);
        btn_back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_backActionPerformed(evt);
            }
        });

        btn_next.setBackground(new java.awt.Color(64, 157, 255));
        btn_next.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btn_next.setForeground(new java.awt.Color(255, 255, 255));
        btn_next.setText("Next →");
        btn_next.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_next.putClientProperty("FlatLaf.style", "arc: 70;");
        btn_next.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nextActionPerformed(evt);
            }
        });

        lbl_path.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_path.setForeground(new java.awt.Color(66, 142, 206));
        lbl_path.setText("Page 3 of 5: Visitor Info");

        javax.swing.GroupLayout pnl_navigationLayout = new javax.swing.GroupLayout(pnl_navigation);
        pnl_navigation.setLayout(pnl_navigationLayout);
        pnl_navigationLayout.setHorizontalGroup(
            pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_navigationLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_back, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(lbl_path)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_next, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl_navigationLayout.setVerticalGroup(
            pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_navigationLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_back, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnl_navigationLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(pnl_navigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbl_path, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_next, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE))))
                .addContainerGap())
        );

        pnl_centre.setBackground(new java.awt.Color(255, 255, 255));
        pnl_centre.putClientProperty("FlatLaf.style", "arc: 30;");

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_content.setBackground(new java.awt.Color(248, 252, 255));
        pnl_content.setPreferredSize(new java.awt.Dimension(924, 1860));

        pnl_allow.setBackground(new java.awt.Color(224, 240, 253));
        pnl_allow.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_AllowIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Allow.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Allow.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Allow.setText("<html>   <ul>     <li>All visitors must register at the reception desk upon arrival</li>     <li>Visitors are limited to 2 per patient at any time</li>     <li>Children under 12 must be accompanied by an adult</li>     <li>Please respect quiet hours and keep noise to a minimum</li>     <li>Turn mobile phones to silent mode while in patient areas</li>     <li>Respect patient privacy and dignity at all times</li>     <li>Follow all instructions from hospital staff</li>   </ul> </html> ");
        lbl_Allow.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_allowLayout = new javax.swing.GroupLayout(pnl_allow);
        pnl_allow.setLayout(pnl_allowLayout);
        pnl_allowLayout.setHorizontalGroup(
            pnl_allowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_allowLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_allowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_allowLayout.createSequentialGroup()
                        .addComponent(lbl_AllowIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 398, Short.MAX_VALUE))
                    .addComponent(lbl_Allow, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_allowLayout.setVerticalGroup(
            pnl_allowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_allowLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_AllowIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_Allow, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnl_SafetyTitle.setBackground(new java.awt.Color(224, 240, 253));
        pnl_SafetyTitle.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Safety3Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Safety3Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Safety3Description.setText("<html> Visitors may be screened for symptoms upon entry. Those with symptoms of contagious illness will not be permitted to visit. </html>");
        lbl_Safety3Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Safety3Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Safety2Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Safety2Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Safety2Description.setText("<html> Masks may be required in certain areas of the hospital. Please follow posted signs and staff instructions regarding mask usage. </html>");
        lbl_Safety2Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Safety3Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Safety3Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Safety3Title.setText("Visitor Screening");

        lbl_Safety2Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Safety2Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Safety2Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Safety2Title.setText("Mask Requirements");

        lbl_Safety1Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Safety1Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Safety1Description.setText("<html> Hand hygiene is essential. Please use hand sanitizer stations located throughout the hospital. Follow any additional precautions as directed by staff. </html>");
        lbl_Safety1Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Safety1Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Safety1Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Safety1Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Safety1Title.setText("Infection Control");

        javax.swing.GroupLayout pnl_SafetyTitleLayout = new javax.swing.GroupLayout(pnl_SafetyTitle);
        pnl_SafetyTitle.setLayout(pnl_SafetyTitleLayout);
        pnl_SafetyTitleLayout.setHorizontalGroup(
            pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                        .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lbl_Safety1Icon, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                            .addComponent(lbl_Safety2Icon, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_SafetyTitleLayout.createSequentialGroup()
                                .addComponent(lbl_Safety1Title)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                                .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_Safety1Description, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                                        .addComponent(lbl_Safety2Title)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(lbl_Safety2Description, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                                .addGap(6, 6, 6))))
                    .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                        .addComponent(lbl_Safety3Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                                .addComponent(lbl_Safety3Title)
                                .addGap(0, 653, Short.MAX_VALUE))
                            .addComponent(lbl_Safety3Description, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        pnl_SafetyTitleLayout.setVerticalGroup(
            pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                        .addComponent(lbl_Safety1Title)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Safety1Description))
                    .addComponent(lbl_Safety1Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                        .addComponent(lbl_Safety2Title)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Safety2Description))
                    .addComponent(lbl_Safety2Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_SafetyTitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_SafetyTitleLayout.createSequentialGroup()
                        .addComponent(lbl_Safety3Title)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Safety3Description))
                    .addComponent(lbl_Safety3Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lbl_VisitingHours.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_VisitingHours.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_VisitingHours.setText("Visiting Hours");

        pnl_VisitingHours.setBackground(new java.awt.Color(224, 240, 253));
        pnl_VisitingHours.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_VisitingHours.setToolTipText("");
        pnl_VisitingHours.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_VisitingHours.setOpaque(false);
        pnl_VisitingHours.putClientProperty("FlatLaf.style", "arc: 30;");

        tbl_VisitingHours.setAutoCreateRowSorter(true);
        tbl_VisitingHours.setBackground(new java.awt.Color(224, 240, 253));
        tbl_VisitingHours.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tbl_VisitingHours.setModel(new javax.swing.table.DefaultTableModel(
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
    tbl_VisitingHours.setGridColor(new java.awt.Color(211, 211, 211));
    tbl_VisitingHours.setShowGrid(true);
    tbl_VisitingHours.setShowHorizontalLines(true);
    tbl_VisitingHours.setShowVerticalLines(true);
    tbl_VisitingHours.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_VisitingHours.setRowHeight(30);
    tbl_VisitingHours.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_VisitingHours.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_VisitingHours.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_VisitingHours.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // light gray
    pnl_VisitingHours.setViewportView(tbl_VisitingHours);

    lbl_VisitorGuidelines.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
    lbl_VisitorGuidelines.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbl_VisitorGuidelines.setText("Visitor Guidelines");

    pnl_block.setBackground(new java.awt.Color(224, 240, 253));
    pnl_block.putClientProperty("FlatLaf.style", "arc: 30;");

    lbl_RestrictIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    lbl_Restrict.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_Restrict.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Restrict.setText("<html>   <ul>     <li>No smoking anywhere on hospital premises</li>     <li>No bringing of outside food without prior approval</li>     <li>Visitors with contagious illnesses should not visit</li>     <li>No flowers in ICU, CCU, and certain other units</li>     <li>No pets allowed (except certified service animals)</li>     <li>Photography and video recording are prohibited without permission</li>     <li>Visitors may be asked to leave during medical procedures</li>   </ul> </html> ");
    lbl_Restrict.setVerticalAlignment(javax.swing.SwingConstants.TOP);

    javax.swing.GroupLayout pnl_blockLayout = new javax.swing.GroupLayout(pnl_block);
    pnl_block.setLayout(pnl_blockLayout);
    pnl_blockLayout.setHorizontalGroup(
        pnl_blockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_blockLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_blockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_Restrict, javax.swing.GroupLayout.DEFAULT_SIZE, 438, Short.MAX_VALUE)
                .addGroup(pnl_blockLayout.createSequentialGroup()
                    .addComponent(lbl_RestrictIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
            .addContainerGap())
    );
    pnl_blockLayout.setVerticalGroup(
        pnl_blockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_blockLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_RestrictIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(lbl_Restrict)
            .addContainerGap())
    );

    lbl_SafetyMeasures.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
    lbl_SafetyMeasures.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbl_SafetyMeasures.setText("Safety Measures");

    pnl_Amenities.setBackground(new java.awt.Color(224, 240, 253));
    pnl_Amenities.putClientProperty("FlatLaf.style", "arc: 30;");

    lbl_Amenities1Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    lbl_Amenities1Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
    lbl_Amenities1Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities1Title.setText("Cafeteria");

    lbl_Amenities1Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_Amenities1Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities1Description.setText("<html> Located on the ground floor<br> Open: 7:00 AM - 8:00 PM </html>");
    lbl_Amenities1Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

    lbl_Amenities2Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    lbl_Amenities2Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
    lbl_Amenities2Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities2Title.setText("Coffee Shop");

    lbl_Amenities2Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_Amenities2Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities2Description.setText("<html> Located in the main lobby<br> Open: 6:30 AM - 7:00 PM </html>");
    lbl_Amenities2Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

    lbl_Amenities3Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    lbl_Amenities3Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
    lbl_Amenities3Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities3Title.setText("Gift Shop");

    lbl_Amenities3Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_Amenities3Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities3Description.setText("<html> Located near the main entrance<br> Open: 9:00 AM - 6:00 PM </html>");
    lbl_Amenities3Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

    lbl_Amenities4Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    lbl_Amenities4Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
    lbl_Amenities4Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities4Title.setText("Chapel");

    lbl_Amenities4Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_Amenities4Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    lbl_Amenities4Description.setText("<html> Located on the 2nd floor<br> Open 24 hours </html>");
    lbl_Amenities4Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

    javax.swing.GroupLayout pnl_AmenitiesLayout = new javax.swing.GroupLayout(pnl_Amenities);
    pnl_Amenities.setLayout(pnl_AmenitiesLayout);
    pnl_AmenitiesLayout.setHorizontalGroup(
        pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
            .addGap(19, 19, 19)
            .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                    .addComponent(lbl_Amenities1Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbl_Amenities1Title)
                        .addComponent(lbl_Amenities1Description, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                    .addComponent(lbl_Amenities2Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbl_Amenities2Description, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbl_Amenities2Title))))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                    .addComponent(lbl_Amenities4Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbl_Amenities4Title)
                        .addComponent(lbl_Amenities4Description)))
                .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                    .addComponent(lbl_Amenities3Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbl_Amenities3Title)
                        .addComponent(lbl_Amenities3Description, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGap(21, 21, 21))
    );
    pnl_AmenitiesLayout.setVerticalGroup(
        pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
            .addGap(17, 17, 17)
            .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                            .addComponent(lbl_Amenities3Title)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lbl_Amenities3Description))
                        .addComponent(lbl_Amenities3Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                            .addComponent(lbl_Amenities4Title)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lbl_Amenities4Description))
                        .addComponent(lbl_Amenities4Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                            .addComponent(lbl_Amenities1Title)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lbl_Amenities1Description))
                        .addComponent(lbl_Amenities1Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addGroup(pnl_AmenitiesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(pnl_AmenitiesLayout.createSequentialGroup()
                            .addComponent(lbl_Amenities2Title)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lbl_Amenities2Description))
                        .addComponent(lbl_Amenities2Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addContainerGap(18, Short.MAX_VALUE))
    );

    lbl_VisitorAmenities.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
    lbl_VisitorAmenities.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbl_VisitorAmenities.setText("Visitor Amenities");

    pnl_Question.setBackground(new java.awt.Color(224, 240, 253));
    pnl_Question.putClientProperty("FlatLaf.style", "arc: 30;");

    lbl_QnA.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
    lbl_QnA.setText("<html>   <b>1. Can I stay overnight with a patient?</b><br>   Overnight stays are generally allowed for one family member in private rooms and pediatric wards. In general wards, overnight stays require special permission from the nursing staff. Reclining chairs are provided for overnight visitors.<br><br>      <b>2. Where can I park my vehicle?</b><br>   Visitor parking is available in Parking Lots A and B. Parking fees apply at a rate of RM2 per hour with a maximum daily rate of RM10. Weekly passes are available at the security office for RM50.<br><br>      <b>3. What items can I bring for patients?</b><br>   Patients may appreciate personal items such as toiletries, comfortable clothing, books, and electronic devices with headphones. Please check with nursing staff before bringing food, flowers, or balloons as some units have restrictions.<br><br>      <b>4. Is Wi-Fi available for visitors?</b><br>   Yes, complimentary Wi-Fi is available throughout the hospital. Connect to the \"Hospital-Guest\" network. No password is required, but you will need to accept the terms and conditions on the login page.<br><br>      <b>5. How do I find a patient's room?</b><br>   Please check in at the main reception desk or information kiosk in the lobby. Our staff will verify that the patient has approved visitors and provide you with the room number and directions. </html> ");

    javax.swing.GroupLayout pnl_QuestionLayout = new javax.swing.GroupLayout(pnl_Question);
    pnl_Question.setLayout(pnl_QuestionLayout);
    pnl_QuestionLayout.setHorizontalGroup(
        pnl_QuestionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_QuestionLayout.createSequentialGroup()
            .addGap(14, 14, 14)
            .addComponent(lbl_QnA, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addContainerGap())
    );
    pnl_QuestionLayout.setVerticalGroup(
        pnl_QuestionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_QuestionLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_QnA, javax.swing.GroupLayout.PREFERRED_SIZE, 451, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    lbl_Question.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
    lbl_Question.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbl_Question.setText("Frequently Asked Questions");

    javax.swing.GroupLayout pnl_contentLayout = new javax.swing.GroupLayout(pnl_content);
    pnl_content.setLayout(pnl_contentLayout);
    pnl_contentLayout.setHorizontalGroup(
        pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_contentLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_SafetyMeasures, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnl_contentLayout.createSequentialGroup()
                    .addComponent(pnl_allow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnl_block, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(pnl_SafetyTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbl_VisitorGuidelines, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_VisitingHours)
                .addComponent(lbl_VisitingHours, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_Amenities, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbl_VisitorAmenities, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_Question, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbl_Question, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    pnl_contentLayout.setVerticalGroup(
        pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_contentLayout.createSequentialGroup()
            .addGap(17, 17, 17)
            .addComponent(lbl_VisitingHours)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_VisitingHours, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(lbl_VisitorGuidelines)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(pnl_allow, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_block, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(18, 18, 18)
            .addComponent(lbl_SafetyMeasures)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_SafetyTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(lbl_VisitorAmenities)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_Amenities, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(lbl_Question)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_Question, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(17, Short.MAX_VALUE))
    );

    jScrollPane1.setViewportView(pnl_content);

    btn_home.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    btn_home.setText("Home");
    btn_home.setBorder(null);
    btn_home.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_home.setOpaque(true);
    btn_home.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_homeActionPerformed(evt);
        }
    });

    btn_services.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    btn_services.setText("Services");
    btn_services.setBorder(null);
    btn_services.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_services.setOpaque(true);
    btn_services.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_servicesActionPerformed(evt);
        }
    });

    btn_VisitorInfo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    btn_VisitorInfo.setForeground(new java.awt.Color(66, 142, 206));
    btn_VisitorInfo.setText("<html><u>Visitor Info</u></html>");
    btn_VisitorInfo.setBorder(null);
    btn_VisitorInfo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_VisitorInfo.setOpaque(true);
    btn_VisitorInfo.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_VisitorInfoActionPerformed(evt);
        }
    });

    btn_programs.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    btn_programs.setText("Programs");
    btn_programs.setBorder(null);
    btn_programs.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_programs.setOpaque(true);
    btn_programs.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_programsActionPerformed(evt);
        }
    });

    btnAboutUs.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    btnAboutUs.setText("About Us");
    btnAboutUs.setBorder(null);
    btnAboutUs.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btnAboutUs.setOpaque(true);
    btnAboutUs.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btnAboutUsActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_centreLayout = new javax.swing.GroupLayout(pnl_centre);
    pnl_centre.setLayout(pnl_centreLayout);
    pnl_centreLayout.setHorizontalGroup(
        pnl_centreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_centreLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jScrollPane1)
            .addContainerGap())
        .addGroup(pnl_centreLayout.createSequentialGroup()
            .addGap(22, 22, 22)
            .addComponent(btn_home, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(btn_services, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(btn_VisitorInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(btn_programs, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(btnAboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    pnl_centreLayout.setVerticalGroup(
        pnl_centreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_centreLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_centreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btn_home, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_services, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_VisitorInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_programs, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnAboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 556, Short.MAX_VALUE)
            .addContainerGap())
    );

    javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
    pnl_background.setLayout(pnl_backgroundLayout);
    pnl_backgroundLayout.setHorizontalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addGap(47, 47, 47)
            .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addComponent(pnl_centre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_navigation, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnl_header, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap(45, Short.MAX_VALUE))
    );
    pnl_backgroundLayout.setVerticalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_backgroundLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_centre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_navigation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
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

    private void btn_backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_backActionPerformed
        // TODO add your handling code here:
        new ServicesFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_backActionPerformed

    private void btn_nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nextActionPerformed
        new ProgramsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_nextActionPerformed

    private void btn_homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_homeActionPerformed
        // TODO add your handling code here:
        new HomepageFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_homeActionPerformed

    private void btn_servicesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_servicesActionPerformed
        // TODO add your handling code here:
        new ServicesFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_servicesActionPerformed

    private void btn_VisitorInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_VisitorInfoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_VisitorInfoActionPerformed

    private void btn_programsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_programsActionPerformed
        // TODO add your handling code here:
        new ProgramsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_programsActionPerformed

    private void btnAboutUsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAboutUsActionPerformed
        // TODO add your handling code here:
        new AboutUsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnAboutUsActionPerformed

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_loginActionPerformed
        // TODO add your handling code here:
        new LoginFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_loginActionPerformed

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registerActionPerformed
        // TODO add your handling code here:
        new RegisterPatientFrame().setVisible(true);
    }//GEN-LAST:event_btn_registerActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new VisitorInfoFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAboutUs;
    private javax.swing.JButton btn_VisitorInfo;
    private javax.swing.JButton btn_back;
    private javax.swing.JButton btn_home;
    private javax.swing.JButton btn_login;
    private javax.swing.JButton btn_next;
    private javax.swing.JButton btn_programs;
    private javax.swing.JButton btn_register;
    private javax.swing.JButton btn_services;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_Allow;
    private javax.swing.JLabel lbl_AllowIcon;
    private javax.swing.JLabel lbl_Amenities1Description;
    private javax.swing.JLabel lbl_Amenities1Icon;
    private javax.swing.JLabel lbl_Amenities1Title;
    private javax.swing.JLabel lbl_Amenities2Description;
    private javax.swing.JLabel lbl_Amenities2Icon;
    private javax.swing.JLabel lbl_Amenities2Title;
    private javax.swing.JLabel lbl_Amenities3Description;
    private javax.swing.JLabel lbl_Amenities3Icon;
    private javax.swing.JLabel lbl_Amenities3Title;
    private javax.swing.JLabel lbl_Amenities4Description;
    private javax.swing.JLabel lbl_Amenities4Icon;
    private javax.swing.JLabel lbl_Amenities4Title;
    private javax.swing.JLabel lbl_QnA;
    private javax.swing.JLabel lbl_Question;
    private javax.swing.JLabel lbl_Restrict;
    private javax.swing.JLabel lbl_RestrictIcon;
    private javax.swing.JLabel lbl_Safety1Description;
    private javax.swing.JLabel lbl_Safety1Icon;
    private javax.swing.JLabel lbl_Safety1Title;
    private javax.swing.JLabel lbl_Safety2Description;
    private javax.swing.JLabel lbl_Safety2Icon;
    private javax.swing.JLabel lbl_Safety2Title;
    private javax.swing.JLabel lbl_Safety3Description;
    private javax.swing.JLabel lbl_Safety3Icon;
    private javax.swing.JLabel lbl_Safety3Title;
    private javax.swing.JLabel lbl_SafetyMeasures;
    private javax.swing.JLabel lbl_VisitingHours;
    private javax.swing.JLabel lbl_VisitorAmenities;
    private javax.swing.JLabel lbl_VisitorGuidelines;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_path;
    private javax.swing.JPanel pnl_Amenities;
    private javax.swing.JPanel pnl_Question;
    private javax.swing.JPanel pnl_SafetyTitle;
    private javax.swing.JScrollPane pnl_VisitingHours;
    private javax.swing.JPanel pnl_allow;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_block;
    private javax.swing.JPanel pnl_centre;
    private javax.swing.JPanel pnl_content;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JPanel pnl_navigation;
    private javax.swing.JTable tbl_VisitingHours;
    // End of variables declaration//GEN-END:variables
}
