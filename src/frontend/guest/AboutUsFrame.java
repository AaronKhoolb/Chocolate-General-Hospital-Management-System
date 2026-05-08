/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.guest;

import backend.utility.FileHelper;
import frontend.login.*;
import frontend.admin.RegisterPatientFrame;
import backend.utility.IconHelper;
import java.util.List;

/**
 * Login form for user authentication
 * @author Aaron
 */
public class AboutUsFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AboutUsFrame.class.getName());
    
    /**
     * Creates new form LoginFrame
     */
    public AboutUsFrame() {
        initComponents();
        setupUI();
        initAwards();
        initReviews();
        initContactUs();
    }

    private void setupUI() {
        setLocationRelativeTo(null);
        setResizable(false);
        
        lbl_logo.setIcon(IconHelper.resizeIcon(IconHelper.getLogoIcon(), 50, 50));
        
        // set tab width
        jTabbedPane1.putClientProperty("JTabbedPane.minimumTabWidth", 50);
        jTabbedPane1.putClientProperty("JTabbedPane.maximumTabWidth", 50);
        
        // Remove the content separator line
        jTabbedPane1.putClientProperty("JTabbedPane.showContentSeparator", false);
        
        lbl_MainLineIcon.setIcon(IconHelper.getPhoneIcon());
        lbl_WhatsappIcon.setIcon(IconHelper.getWhatsAppIcon());
        lbl_AmbulanceIcon.setIcon(IconHelper.getAmbulanceIcon());
        lbl_EmailIcon.setIcon(IconHelper.getEmailIcon());
        lbl_LocationIcon.setIcon(IconHelper.getLoactionIcon());
        
        lbl_Awards1Icon.setIcon(IconHelper.resizeIcon(IconHelper.getAwards1Icon(), 250, 120));
        lbl_Awards2Icon.setIcon(IconHelper.resizeIcon(IconHelper.getAwards2Icon(), 250, 120));
        lbl_Awards3Icon.setIcon(IconHelper.resizeIcon(IconHelper.getAwards3Icon(), 250, 120));
        
        lbl_ProfilePicture5.setIcon(IconHelper.resizeIcon(IconHelper.getKhoolbIcon(), 171, 161));
        lbl_ProfilePicture2.setIcon(IconHelper.resizeIcon(IconHelper.getRayIcon(), 171, 161));
        lbl_ProfilePicture3.setIcon(IconHelper.resizeIcon(IconHelper.getJCIcon(), 171, 161));
        lbl_ProfilePicture4.setIcon(IconHelper.resizeIcon(IconHelper.getKSIcon(), 171, 161));
    }
    
    private void initAwards() {
        List<String> AwardsList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Awards.txt");
        String A1title = AwardsList.get(1);
        String A1description = AwardsList.get(2);
        lbl_Awards1Title.setText(A1title);
        lbl_Awards1Description.setText(A1description);
        
        String A2title = AwardsList.get(4);
        String A2description = AwardsList.get(5);
        lbl_Awards2Title.setText(A2title);
        lbl_Awards2Description.setText(A2description);
        
        String A3title = AwardsList.get(7);
        String A3description = AwardsList.get(8);
        lbl_Awards3Title.setText(A3title);
        lbl_Awards3Description.setText(A3description);
    }
    
    private void initReviews() {
        List<String> ReviewsList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Review.txt");

        // Build PatientID -> Name map from Patient.txt
        java.util.Map<String, String> idToName = new java.util.HashMap<>();
        try {
            java.util.List<String> patientLines = FileHelper.readAllLinesToList(FileHelper.getBaseDirectory() + "user/Patient.txt");
            if (patientLines != null && patientLines.size() > 1) {
                for (int i = 1; i < patientLines.size(); i++) {
                    String line = patientLines.get(i);
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    if (p.length >= 4) {
                        idToName.put(p[0].trim(), p[3].trim()); // ID -> Name
                    }
                }
            }
        } catch (Exception ex) {
            logger.warning("Failed to load Patient.txt for review name resolution: " + ex.getMessage());
        }
        
        String Reviews1 = ReviewsList.get(1);
        String[] R1parts = Reviews1.split("~");
        String R1id = R1parts[0].trim();
        String R1name = idToName.getOrDefault(R1id, R1id);
        String R1comment = R1parts[1];
        String R1dt = R1parts[2];
        lbl_Rname1.setText(R1name);
        lbl_review1.setText(R1comment);
        lbl_Rdate1.setText(R1dt);
        
        String Reviews2 = ReviewsList.get(2);
        String[] R2parts = Reviews2.split("~");
        String R2id = R2parts[0].trim();
        String R2name = idToName.getOrDefault(R2id, R2id);
        String R2comment = R2parts[1];
        String R2dt = R2parts[2];
        lbl_Rname6.setText(R2name);
        lbl_review6.setText(R2comment);
        lbl_Rdate6.setText(R2dt);
        
        String Reviews3 = ReviewsList.get(3);
        String[] R3parts = Reviews3.split("~");
        String R3id = R3parts[0].trim();
        String R3name = idToName.getOrDefault(R3id, R3id);
        String R3comment = R3parts[1];
        String R3dt = R3parts[2];
        lbl_Rname7.setText(R3name);
        lbl_review7.setText(R3comment);
        lbl_Rdate7.setText(R3dt);
        
        String Reviews4 = ReviewsList.get(4);
        String[] R4parts = Reviews4.split("~");
        String R4id = R4parts[0].trim();
        String R4name = idToName.getOrDefault(R4id, R4id);
        String R4comment = R4parts[1];
        String R4dt = R4parts[2];
        lbl_Rname8.setText(R4name);
        lbl_review8.setText(R4comment);
        lbl_Rdate8.setText(R4dt);
        
        String Reviews5 = ReviewsList.get(5);
        String[] R5parts = Reviews5.split("~");
        String R5id = R5parts[0].trim();
        String R5name = idToName.getOrDefault(R5id, R5id);
        String R5comment = R5parts[1];
        String R5dt = R5parts[2];
        lbl_Rname9.setText(R5name);
        lbl_review9.setText(R5comment);
        lbl_Rdate9.setText(R5dt);
    }
    
    private void initContactUs() {
        List<String> GeneralList = FileHelper.readAllLinesToList("src/assets/data/Hospital/General.txt");
        String MainLine = GeneralList.get(11);
        String WhatsApp = GeneralList.get(13);
        String Ambulance = GeneralList.get(15);
        String Email = GeneralList.get(17);
        String Location = GeneralList.get(19);
        
        lbl_MailLine.setText(MainLine);
        lbl_WhatsApp.setText(WhatsApp);
        lbl_Anbulance.setText(Ambulance);
        lbl_Email.setText(Email);
        lbl_Location.setText(Location);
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
        pnl_Program1 = new javax.swing.JPanel();
        lbl_Awards1Icon = new javax.swing.JLabel();
        lbl_Awards1Title = new javax.swing.JLabel();
        lbl_Awards1Description = new javax.swing.JLabel();
        lbl_Awards2Icon = new javax.swing.JLabel();
        lbl_Awards2Title = new javax.swing.JLabel();
        lbl_Awards2Description = new javax.swing.JLabel();
        lbl_Awards3Icon = new javax.swing.JLabel();
        lbl_Awards3Title = new javax.swing.JLabel();
        lbl_Awards3Description = new javax.swing.JLabel();
        lbl_Heading1 = new javax.swing.JLabel();
        lbl_Heading2 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        pnl_Review1 = new javax.swing.JPanel();
        lbl_Rname1 = new javax.swing.JLabel();
        lbl_Rdate1 = new javax.swing.JLabel();
        btn_Rback = new javax.swing.JButton();
        btnRnext = new javax.swing.JButton();
        lbl_review1 = new javax.swing.JLabel();
        pnl_Review6 = new javax.swing.JPanel();
        lbl_Rname6 = new javax.swing.JLabel();
        lbl_Rdate6 = new javax.swing.JLabel();
        btn_Rback5 = new javax.swing.JButton();
        btnRnext5 = new javax.swing.JButton();
        lbl_review6 = new javax.swing.JLabel();
        pnl_Review7 = new javax.swing.JPanel();
        lbl_Rname7 = new javax.swing.JLabel();
        lbl_Rdate7 = new javax.swing.JLabel();
        btn_Rback6 = new javax.swing.JButton();
        btnRnext6 = new javax.swing.JButton();
        lbl_review7 = new javax.swing.JLabel();
        pnl_Review8 = new javax.swing.JPanel();
        lbl_Rname8 = new javax.swing.JLabel();
        lbl_Rdate8 = new javax.swing.JLabel();
        btn_Rback7 = new javax.swing.JButton();
        btnRnext7 = new javax.swing.JButton();
        lbl_review8 = new javax.swing.JLabel();
        pnl_Review9 = new javax.swing.JPanel();
        lbl_Rname9 = new javax.swing.JLabel();
        lbl_Rdate9 = new javax.swing.JLabel();
        btn_Rback8 = new javax.swing.JButton();
        btnRnext8 = new javax.swing.JButton();
        lbl_review9 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lbl_LocationTitle = new javax.swing.JLabel();
        lbl_MainLineTitle = new javax.swing.JLabel();
        lbl_Location = new javax.swing.JLabel();
        lbl_MailLine = new javax.swing.JLabel();
        lbl_LocationIcon = new javax.swing.JLabel();
        lbl_MainLineIcon = new javax.swing.JLabel();
        lbl_WhatsappIcon = new javax.swing.JLabel();
        lbl_Header18 = new javax.swing.JLabel();
        lbl_WhatsApp = new javax.swing.JLabel();
        lbl_AmbulanceIcon = new javax.swing.JLabel();
        lbl_AmbulanceTitle = new javax.swing.JLabel();
        lbl_Anbulance = new javax.swing.JLabel();
        lbl_EmailIcon = new javax.swing.JLabel();
        lbl_EmailTitle = new javax.swing.JLabel();
        lbl_Email = new javax.swing.JLabel();
        lbl_Heading3 = new javax.swing.JLabel();
        lbl_Heading4 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        lbl_ProfilePicture2 = new javax.swing.JLabel();
        lbl_Name1 = new javax.swing.JLabel();
        lbl_Name2 = new javax.swing.JLabel();
        lbl_ProfilePicture3 = new javax.swing.JLabel();
        lbl_Name3 = new javax.swing.JLabel();
        lbl_ProfilePicture4 = new javax.swing.JLabel();
        lbl_Name4 = new javax.swing.JLabel();
        lbl_ProfilePicture5 = new javax.swing.JLabel();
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
        btn_next.setEnabled(false);
        btn_next.putClientProperty("FlatLaf.style", "arc: 70;");
        btn_next.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nextActionPerformed(evt);
            }
        });

        lbl_path.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_path.setForeground(new java.awt.Color(66, 142, 206));
        lbl_path.setText("Page 5 of 5: About Us");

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
        pnl_content.setPreferredSize(new java.awt.Dimension(910, 1305));

        pnl_Program1.setBackground(new java.awt.Color(224, 240, 253));
        pnl_Program1.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Awards1Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Awards1Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Awards1Title.setText("International Hospital Federation Awards 2019");
        lbl_Awards1Title.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Awards1Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Awards1Description.setText("<html>Recognized for providing exceptional and compassionate patient care.</html>");
        lbl_Awards1Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Awards2Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Awards2Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Awards2Title.setText("Best Patient Care Award 2024");
        lbl_Awards2Title.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Awards2Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Awards2Description.setText("<html>Recognized for delivering exceptional patient care and ensuring a superior healthcare experience.</html>");
        lbl_Awards2Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Awards3Icon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Awards3Title.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Awards3Title.setText("Top Healthcare Facility 2020");
        lbl_Awards3Title.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Awards3Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Awards3Description.setText("<html>Awarded for outstanding service quality and patient satisfaction.</html>");
        lbl_Awards3Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Program1Layout = new javax.swing.GroupLayout(pnl_Program1);
        pnl_Program1.setLayout(pnl_Program1Layout);
        pnl_Program1Layout.setHorizontalGroup(
            pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Program1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Program1Layout.createSequentialGroup()
                        .addComponent(lbl_Awards1Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Program1Layout.createSequentialGroup()
                                .addComponent(lbl_Awards1Title, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(lbl_Awards1Description)))
                    .addGroup(pnl_Program1Layout.createSequentialGroup()
                        .addComponent(lbl_Awards2Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Program1Layout.createSequentialGroup()
                                .addComponent(lbl_Awards2Title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(319, 319, 319))
                            .addComponent(lbl_Awards2Description, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                    .addGroup(pnl_Program1Layout.createSequentialGroup()
                        .addComponent(lbl_Awards3Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Program1Layout.createSequentialGroup()
                                .addComponent(lbl_Awards3Title, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(lbl_Awards3Description))))
                .addContainerGap())
        );
        pnl_Program1Layout.setVerticalGroup(
            pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Program1Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Awards1Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnl_Program1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(lbl_Awards1Title)
                        .addGap(18, 18, 18)
                        .addComponent(lbl_Awards1Description, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Awards2Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnl_Program1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(lbl_Awards2Title)
                        .addGap(18, 18, 18)
                        .addComponent(lbl_Awards2Description, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnl_Program1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Awards3Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnl_Program1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(lbl_Awards3Title)
                        .addGap(18, 18, 18)
                        .addComponent(lbl_Awards3Description, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lbl_Heading1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_Heading1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Heading1.setText("Awards");

        lbl_Heading2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_Heading2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Heading2.setText("Top Patient Reviews");

        jTabbedPane1.setBackground(new java.awt.Color(248, 252, 255));
        jTabbedPane1.setTabPlacement(javax.swing.JTabbedPane.BOTTOM);
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        pnl_Review1.setBackground(new java.awt.Color(224, 240, 253));
        pnl_Review1.setPreferredSize(new java.awt.Dimension(905, 115));
        pnl_Review1.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Rname1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Rname1.setText("NAME");
        lbl_Rname1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Rdate1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Rdate1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_Rdate1.setText("2025-08-07 11:30:50");
        lbl_Rdate1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_Rback.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btn_Rback.setForeground(new java.awt.Color(66, 142, 206));
        btn_Rback.setText("←");
        btn_Rback.setBorder(null);
        btn_Rback.setBorderPainted(false);
        btn_Rback.setContentAreaFilled(false);
        btn_Rback.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Rback.setEnabled(false);
        btn_Rback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_RbackActionPerformed(evt);
            }
        });

        btnRnext.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnRnext.setForeground(new java.awt.Color(66, 142, 206));
        btnRnext.setText("→");
        btnRnext.setBorder(null);
        btnRnext.setBorderPainted(false);
        btnRnext.setContentAreaFilled(false);
        btnRnext.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRnext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRnextActionPerformed(evt);
            }
        });

        lbl_review1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_review1.setText("<html> Fast emergency response and top-quality facilities. I was impressed with how quickly they diagnosed and treated my condition. <html>");
        lbl_review1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Review1Layout = new javax.swing.GroupLayout(pnl_Review1);
        pnl_Review1.setLayout(pnl_Review1Layout);
        pnl_Review1Layout.setHorizontalGroup(
            pnl_Review1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Review1Layout.createSequentialGroup()
                .addComponent(btn_Rback, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_Review1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Review1Layout.createSequentialGroup()
                        .addComponent(lbl_Rname1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_Rdate1, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbl_review1, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(btnRnext, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnl_Review1Layout.setVerticalGroup(
            pnl_Review1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRnext, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_Review1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnl_Review1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Rname1)
                    .addComponent(lbl_Rdate1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_review1, javax.swing.GroupLayout.DEFAULT_SIZE, 56, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(btn_Rback, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("1", pnl_Review1);

        pnl_Review6.setBackground(new java.awt.Color(224, 240, 253));
        pnl_Review6.setPreferredSize(new java.awt.Dimension(905, 115));
        pnl_Review6.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Rname6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Rname6.setText("NAME");
        lbl_Rname6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Rdate6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Rdate6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_Rdate6.setText("2025-08-07 11:30:50");
        lbl_Rdate6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_Rback5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btn_Rback5.setForeground(new java.awt.Color(66, 142, 206));
        btn_Rback5.setText("←");
        btn_Rback5.setBorder(null);
        btn_Rback5.setBorderPainted(false);
        btn_Rback5.setContentAreaFilled(false);
        btn_Rback5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Rback5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Rback5ActionPerformed(evt);
            }
        });

        btnRnext5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnRnext5.setForeground(new java.awt.Color(66, 142, 206));
        btnRnext5.setText("→");
        btnRnext5.setBorder(null);
        btnRnext5.setBorderPainted(false);
        btnRnext5.setContentAreaFilled(false);
        btnRnext5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRnext5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRnext5ActionPerformed(evt);
            }
        });

        lbl_review6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_review6.setText("<html> Fast emergency response and top-quality facilities. I was impressed with how quickly they diagnosed and treated my condition. <html>");
        lbl_review6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Review6Layout = new javax.swing.GroupLayout(pnl_Review6);
        pnl_Review6.setLayout(pnl_Review6Layout);
        pnl_Review6Layout.setHorizontalGroup(
            pnl_Review6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Review6Layout.createSequentialGroup()
                .addComponent(btn_Rback5, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_Review6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Review6Layout.createSequentialGroup()
                        .addComponent(lbl_Rname6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_Rdate6, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbl_review6, javax.swing.GroupLayout.PREFERRED_SIZE, 726, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(btnRnext5, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnl_Review6Layout.setVerticalGroup(
            pnl_Review6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRnext5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_Review6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnl_Review6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Rname6)
                    .addComponent(lbl_Rdate6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_review6, javax.swing.GroupLayout.DEFAULT_SIZE, 56, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(btn_Rback5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("2", pnl_Review6);

        pnl_Review7.setBackground(new java.awt.Color(224, 240, 253));
        pnl_Review7.setPreferredSize(new java.awt.Dimension(905, 115));
        pnl_Review7.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Rname7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Rname7.setText("NAME");
        lbl_Rname7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Rdate7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Rdate7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_Rdate7.setText("2025-08-07 11:30:50");
        lbl_Rdate7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_Rback6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btn_Rback6.setForeground(new java.awt.Color(66, 142, 206));
        btn_Rback6.setText("←");
        btn_Rback6.setBorder(null);
        btn_Rback6.setBorderPainted(false);
        btn_Rback6.setContentAreaFilled(false);
        btn_Rback6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Rback6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Rback6ActionPerformed(evt);
            }
        });

        btnRnext6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnRnext6.setForeground(new java.awt.Color(66, 142, 206));
        btnRnext6.setText("→");
        btnRnext6.setBorder(null);
        btnRnext6.setBorderPainted(false);
        btnRnext6.setContentAreaFilled(false);
        btnRnext6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRnext6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRnext6ActionPerformed(evt);
            }
        });

        lbl_review7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_review7.setText("<html> Fast emergency response and top-quality facilities. I was impressed with how quickly they diagnosed and treated my condition. <html>");
        lbl_review7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Review7Layout = new javax.swing.GroupLayout(pnl_Review7);
        pnl_Review7.setLayout(pnl_Review7Layout);
        pnl_Review7Layout.setHorizontalGroup(
            pnl_Review7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Review7Layout.createSequentialGroup()
                .addComponent(btn_Rback6, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_Review7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Review7Layout.createSequentialGroup()
                        .addComponent(lbl_Rname7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_Rdate7, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbl_review7, javax.swing.GroupLayout.PREFERRED_SIZE, 722, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addComponent(btnRnext6, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnl_Review7Layout.setVerticalGroup(
            pnl_Review7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRnext6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_Review7Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnl_Review7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Rname7)
                    .addComponent(lbl_Rdate7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_review7, javax.swing.GroupLayout.DEFAULT_SIZE, 56, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(btn_Rback6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("3", pnl_Review7);

        pnl_Review8.setBackground(new java.awt.Color(224, 240, 253));
        pnl_Review8.setPreferredSize(new java.awt.Dimension(905, 115));
        pnl_Review8.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Rname8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Rname8.setText("NAME");
        lbl_Rname8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Rdate8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Rdate8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_Rdate8.setText("2025-08-07 11:30:50");
        lbl_Rdate8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_Rback7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btn_Rback7.setForeground(new java.awt.Color(66, 142, 206));
        btn_Rback7.setText("←");
        btn_Rback7.setBorder(null);
        btn_Rback7.setBorderPainted(false);
        btn_Rback7.setContentAreaFilled(false);
        btn_Rback7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Rback7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Rback7ActionPerformed(evt);
            }
        });

        btnRnext7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnRnext7.setForeground(new java.awt.Color(66, 142, 206));
        btnRnext7.setText("→");
        btnRnext7.setBorder(null);
        btnRnext7.setBorderPainted(false);
        btnRnext7.setContentAreaFilled(false);
        btnRnext7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRnext7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRnext7ActionPerformed(evt);
            }
        });

        lbl_review8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_review8.setText("<html> Fast emergency response and top-quality facilities. I was impressed with how quickly they diagnosed and treated my condition. <html>");
        lbl_review8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Review8Layout = new javax.swing.GroupLayout(pnl_Review8);
        pnl_Review8.setLayout(pnl_Review8Layout);
        pnl_Review8Layout.setHorizontalGroup(
            pnl_Review8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Review8Layout.createSequentialGroup()
                .addComponent(btn_Rback7, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_Review8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Review8Layout.createSequentialGroup()
                        .addComponent(lbl_Rname8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_Rdate8, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbl_review8, javax.swing.GroupLayout.PREFERRED_SIZE, 719, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                .addComponent(btnRnext7, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnl_Review8Layout.setVerticalGroup(
            pnl_Review8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRnext7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_Review8Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnl_Review8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Rname8)
                    .addComponent(lbl_Rdate8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_review8, javax.swing.GroupLayout.DEFAULT_SIZE, 56, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(btn_Rback7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("4", pnl_Review8);

        pnl_Review9.setBackground(new java.awt.Color(224, 240, 253));
        pnl_Review9.setPreferredSize(new java.awt.Dimension(905, 115));
        pnl_Review9.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Rname9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_Rname9.setText("NAME");
        lbl_Rname9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Rdate9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Rdate9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_Rdate9.setText("2025-08-07 11:30:50");
        lbl_Rdate9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btn_Rback8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btn_Rback8.setForeground(new java.awt.Color(66, 142, 206));
        btn_Rback8.setText("←");
        btn_Rback8.setBorder(null);
        btn_Rback8.setBorderPainted(false);
        btn_Rback8.setContentAreaFilled(false);
        btn_Rback8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Rback8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Rback8ActionPerformed(evt);
            }
        });

        btnRnext8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnRnext8.setForeground(new java.awt.Color(66, 142, 206));
        btnRnext8.setText("→");
        btnRnext8.setBorder(null);
        btnRnext8.setBorderPainted(false);
        btnRnext8.setContentAreaFilled(false);
        btnRnext8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRnext8.setEnabled(false);
        btnRnext8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRnext8ActionPerformed(evt);
            }
        });

        lbl_review9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_review9.setText("<html> Fast emergency response and top-quality facilities. I was impressed with how quickly they diagnosed and treated my condition. <html>");
        lbl_review9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Review9Layout = new javax.swing.GroupLayout(pnl_Review9);
        pnl_Review9.setLayout(pnl_Review9Layout);
        pnl_Review9Layout.setHorizontalGroup(
            pnl_Review9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Review9Layout.createSequentialGroup()
                .addComponent(btn_Rback8, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_Review9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Review9Layout.createSequentialGroup()
                        .addComponent(lbl_Rname9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_Rdate9, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbl_review9, javax.swing.GroupLayout.PREFERRED_SIZE, 732, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(btnRnext8, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnl_Review9Layout.setVerticalGroup(
            pnl_Review9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRnext8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnl_Review9Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnl_Review9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Rname9)
                    .addComponent(lbl_Rdate9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_review9, javax.swing.GroupLayout.DEFAULT_SIZE, 56, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(btn_Rback8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("5", pnl_Review9);

        jPanel5.setBackground(new java.awt.Color(224, 240, 253));
        jPanel5.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_LocationTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_LocationTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_LocationTitle.setText("Location");
        lbl_LocationTitle.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_MainLineTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_MainLineTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_MainLineTitle.setText("Main Line");
        lbl_MainLineTitle.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Location.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Location.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Location.setText("<html>666, Chocolate General Hospital, Jalan Shuai Bi, Pulau Pinang, Malaysia<html>");
        lbl_Location.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_MailLine.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_MailLine.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_MailLine.setText("+6011-1738 2732");
        lbl_MailLine.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_LocationIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_MainLineIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_WhatsappIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Header18.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Header18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Header18.setText("WhatsApp");
        lbl_Header18.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WhatsApp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WhatsApp.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WhatsApp.setText("+6011-1738 2732");
        lbl_WhatsApp.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_AmbulanceIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_AmbulanceTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_AmbulanceTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_AmbulanceTitle.setText("Ambulance Service");
        lbl_AmbulanceTitle.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Anbulance.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Anbulance.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Anbulance.setText("+6011-1738 2732");
        lbl_Anbulance.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_EmailIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_EmailTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_EmailTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_EmailTitle.setText("Email");
        lbl_EmailTitle.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email.setText("Chocolate@hospital.com");
        lbl_Email.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Anbulance, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lbl_AmbulanceIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_AmbulanceTitle))
                    .addComponent(lbl_WhatsApp, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_MailLine, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lbl_MainLineIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_MainLineTitle))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lbl_WhatsappIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Header18)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Email, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lbl_EmailIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_EmailTitle))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lbl_LocationIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_LocationTitle))
                    .addComponent(lbl_Location, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(78, 78, 78))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_MainLineIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_MainLineTitle))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_MailLine)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_WhatsappIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Header18))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_WhatsApp)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_AmbulanceIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_AmbulanceTitle))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Anbulance))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(lbl_EmailIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lbl_Email)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_LocationIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbl_LocationTitle)))
                            .addComponent(lbl_EmailTitle))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Location, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        lbl_Heading3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_Heading3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Heading3.setText("Contact Us");

        lbl_Heading4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_Heading4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Heading4.setText("System Developer");

        jPanel6.setBackground(new java.awt.Color(224, 240, 253));
        jPanel6.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_ProfilePicture2.setBackground(new java.awt.Color(255, 255, 255));
        lbl_ProfilePicture2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_ProfilePicture2.setOpaque(true);
        lbl_ProfilePicture2.putClientProperty("FlatLaf.style", "arc: 50;");

        lbl_Name1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Name1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Name1.setText("Khoo Lay Bin TP083872");
        lbl_Name1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Name2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Name2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Name2.setText("Chong Ray Han TP083321");
        lbl_Name2.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ProfilePicture3.setBackground(new java.awt.Color(255, 255, 255));
        lbl_ProfilePicture3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_ProfilePicture3.setOpaque(true);
        lbl_ProfilePicture3.putClientProperty("FlatLaf.style", "arc: 50;");

        lbl_Name3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Name3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Name3.setText("Ng Jiunn Chyn TP084769");
        lbl_Name3.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ProfilePicture4.setBackground(new java.awt.Color(255, 255, 255));
        lbl_ProfilePicture4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_ProfilePicture4.setOpaque(true);
        lbl_ProfilePicture4.putClientProperty("FlatLaf.style", "arc: 50;");

        lbl_Name4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Name4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Name4.setText("Gan Kai Siang TP083621");
        lbl_Name4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ProfilePicture5.setBackground(new java.awt.Color(255, 255, 255));
        lbl_ProfilePicture5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_ProfilePicture5.setOpaque(true);
        lbl_ProfilePicture5.putClientProperty("FlatLaf.style", "arc: 50;");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_Name1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ProfilePicture5, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_Name2)
                    .addComponent(lbl_ProfilePicture2, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(lbl_ProfilePicture3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(41, 41, 41))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(lbl_Name3)
                        .addGap(43, 43, 43)))
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_ProfilePicture4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_Name4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(39, 39, 39))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_ProfilePicture3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ProfilePicture4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ProfilePicture2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_ProfilePicture5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Name1)
                    .addComponent(lbl_Name2)
                    .addComponent(lbl_Name3)
                    .addComponent(lbl_Name4))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout pnl_contentLayout = new javax.swing.GroupLayout(pnl_content);
        pnl_content.setLayout(pnl_contentLayout);
        pnl_contentLayout.setHorizontalGroup(
            pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_contentLayout.createSequentialGroup()
                .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(pnl_Program1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnl_contentLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Heading4)
                            .addComponent(lbl_Heading1)
                            .addComponent(lbl_Heading2)
                            .addComponent(lbl_Heading3)))
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnl_contentLayout.setVerticalGroup(
            pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_contentLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lbl_Heading1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_Program1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Heading2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Heading3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Heading4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
        btn_VisitorInfo.setText("Visitor Info");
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
        btnAboutUs.setForeground(new java.awt.Color(66, 142, 206));
        btnAboutUs.setText("<html><u>About Us</u></html>");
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
        new ProgramsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_backActionPerformed

    private void btn_nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nextActionPerformed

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
        new VisitorInfoFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_VisitorInfoActionPerformed

    private void btn_programsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_programsActionPerformed
        // TODO add your handling code here:
        new ProgramsFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_programsActionPerformed

    private void btnAboutUsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAboutUsActionPerformed
        // TODO add your handling code here:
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

    private void btnRnextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRnextActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_btnRnextActionPerformed

    private void btn_RbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_RbackActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_RbackActionPerformed

    private void btn_Rback5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Rback5ActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(0);
    }//GEN-LAST:event_btn_Rback5ActionPerformed

    private void btnRnext5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRnext5ActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_btnRnext5ActionPerformed

    private void btn_Rback6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Rback6ActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_btn_Rback6ActionPerformed

    private void btnRnext6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRnext6ActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_btnRnext6ActionPerformed

    private void btn_Rback7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Rback7ActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_btn_Rback7ActionPerformed

    private void btnRnext7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRnext7ActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(4);
    }//GEN-LAST:event_btnRnext7ActionPerformed

    private void btn_Rback8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Rback8ActionPerformed
        // TODO add your handling code here:
        jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_btn_Rback8ActionPerformed

    private void btnRnext8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRnext8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRnext8ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new AboutUsFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAboutUs;
    private javax.swing.JButton btnRnext;
    private javax.swing.JButton btnRnext5;
    private javax.swing.JButton btnRnext6;
    private javax.swing.JButton btnRnext7;
    private javax.swing.JButton btnRnext8;
    private javax.swing.JButton btn_Rback;
    private javax.swing.JButton btn_Rback5;
    private javax.swing.JButton btn_Rback6;
    private javax.swing.JButton btn_Rback7;
    private javax.swing.JButton btn_Rback8;
    private javax.swing.JButton btn_VisitorInfo;
    private javax.swing.JButton btn_back;
    private javax.swing.JButton btn_home;
    private javax.swing.JButton btn_login;
    private javax.swing.JButton btn_next;
    private javax.swing.JButton btn_programs;
    private javax.swing.JButton btn_register;
    private javax.swing.JButton btn_services;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lbl_AmbulanceIcon;
    private javax.swing.JLabel lbl_AmbulanceTitle;
    private javax.swing.JLabel lbl_Anbulance;
    private javax.swing.JLabel lbl_Awards1Description;
    private javax.swing.JLabel lbl_Awards1Icon;
    private javax.swing.JLabel lbl_Awards1Title;
    private javax.swing.JLabel lbl_Awards2Description;
    private javax.swing.JLabel lbl_Awards2Icon;
    private javax.swing.JLabel lbl_Awards2Title;
    private javax.swing.JLabel lbl_Awards3Description;
    private javax.swing.JLabel lbl_Awards3Icon;
    private javax.swing.JLabel lbl_Awards3Title;
    private javax.swing.JLabel lbl_Email;
    private javax.swing.JLabel lbl_EmailIcon;
    private javax.swing.JLabel lbl_EmailTitle;
    private javax.swing.JLabel lbl_Header18;
    private javax.swing.JLabel lbl_Heading1;
    private javax.swing.JLabel lbl_Heading2;
    private javax.swing.JLabel lbl_Heading3;
    private javax.swing.JLabel lbl_Heading4;
    private javax.swing.JLabel lbl_Location;
    private javax.swing.JLabel lbl_LocationIcon;
    private javax.swing.JLabel lbl_LocationTitle;
    private javax.swing.JLabel lbl_MailLine;
    private javax.swing.JLabel lbl_MainLineIcon;
    private javax.swing.JLabel lbl_MainLineTitle;
    private javax.swing.JLabel lbl_Name1;
    private javax.swing.JLabel lbl_Name2;
    private javax.swing.JLabel lbl_Name3;
    private javax.swing.JLabel lbl_Name4;
    private javax.swing.JLabel lbl_ProfilePicture2;
    private javax.swing.JLabel lbl_ProfilePicture3;
    private javax.swing.JLabel lbl_ProfilePicture4;
    private javax.swing.JLabel lbl_ProfilePicture5;
    private javax.swing.JLabel lbl_Rdate1;
    private javax.swing.JLabel lbl_Rdate6;
    private javax.swing.JLabel lbl_Rdate7;
    private javax.swing.JLabel lbl_Rdate8;
    private javax.swing.JLabel lbl_Rdate9;
    private javax.swing.JLabel lbl_Rname1;
    private javax.swing.JLabel lbl_Rname6;
    private javax.swing.JLabel lbl_Rname7;
    private javax.swing.JLabel lbl_Rname8;
    private javax.swing.JLabel lbl_Rname9;
    private javax.swing.JLabel lbl_WhatsApp;
    private javax.swing.JLabel lbl_WhatsappIcon;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_path;
    private javax.swing.JLabel lbl_review1;
    private javax.swing.JLabel lbl_review6;
    private javax.swing.JLabel lbl_review7;
    private javax.swing.JLabel lbl_review8;
    private javax.swing.JLabel lbl_review9;
    private javax.swing.JPanel pnl_Program1;
    private javax.swing.JPanel pnl_Review1;
    private javax.swing.JPanel pnl_Review6;
    private javax.swing.JPanel pnl_Review7;
    private javax.swing.JPanel pnl_Review8;
    private javax.swing.JPanel pnl_Review9;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_centre;
    private javax.swing.JPanel pnl_content;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JPanel pnl_navigation;
    // End of variables declaration//GEN-END:variables
}
