/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.admin;

import backend.models.UserManagememt.UIComponentSetup;
import backend.models.UserManagememt.UserInputValidation;
import backend.utility.IconHelper;
import backend.utility.DateTime;
import backend.utility.FileHelper;
import backend.models.assistance.ActivityLogger;
import backend.models.inventory.InventoryService;
import javax.swing.SpinnerNumberModel;

/**
 *
 * @author Aaron
 */
public class RegisterDoctorFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegisterDoctorFrame.class.getName());
    private String GeneratedID;

    /**
     * Creates new form RegisterDoctorFrame
     */
    public RegisterDoctorFrame() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        initSwingComponent();
    }
    
    private void initSwingComponent() {
        lbl_logo.setIcon(IconHelper.resizeIcon(IconHelper.getdefaultDoctorIcon(), 50, 44));
        DateTime.setup30MinuteTimeSpinner(spn_Consultation1);
        DateTime.setup30MinuteTimeSpinner(spn_Consultation2);
        SpinnerNumberModel experience = (SpinnerNumberModel) spn_experience.getModel();
        experience.setMinimum(0);
        setupPhoneFields();
        setupICFields();
        UIComponentSetup.setSpinnerNumericOnly(spn_experience);
        
        // Generate unique ID and display
        generateID();
        lbl_ID.setText("ID: " + GeneratedID);
        
        // Default profile picture
        int w = lbl_ProfilePic.getWidth();
        int h = lbl_ProfilePic.getHeight();
        if (w <= 0) w = lbl_ProfilePic.getPreferredSize().width;
        if (h <= 0) h = lbl_ProfilePic.getPreferredSize().height;
        lbl_ProfilePic.setIcon(IconHelper.resizeIcon(IconHelper.getProfileIcon(), w, h));
    }
    
    // ====== Phone fields setup ======
    private void setupPhoneFields() {
        // Malaysia phone: 3 - 4 - 4
        setupAutoJump(txt_phone1, txt_phone2, null, 3);   // Part1: 3 digits
        setupAutoJump(txt_phone2, txt_phone3, txt_phone1, 4); // Part2: 4 digits
        setupAutoJump(txt_phone3, null, txt_phone2, 4);   // Part3: 4 digits
    }

    // ====== IC fields setup ======
    private void setupICFields() {
        // Malaysia IC: 6 - 2 - 4 (XXXXXX-XX-XXXX)
        setupAutoJump(txt_ic1, txt_ic2, null, 6);   // Part1: 6 digits
        setupAutoJump(txt_ic2, txt_ic3, txt_ic1, 2); // Part2: 2 digits
        setupAutoJump(txt_ic3, null, txt_ic2, 4);   // Part3: 4 digits
    }
    
    // Generate next available positive integer ID based on Doctor.txt
    private void generateID() {
        try {
            String path = FileHelper.getBaseDirectory() + "user/Doctor.txt";
            java.util.List<String> lines = FileHelper.readDataToList(path);
            java.util.Set<Integer> used = new java.util.HashSet<>();
            for (String line : lines) {
                if (line == null || line.isEmpty()) continue;
                String[] parts = line.split("~");
                if (parts.length == 0) continue;
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    // ignore default id 0
                    if (id > 0) used.add(id);
                } catch (NumberFormatException ex) {
                    // skip
                }
            }
            int next = 1;
            while (used.contains(next)) next++;
            this.GeneratedID = String.valueOf(next);
        } catch (Exception ex) {
            this.GeneratedID = "1";
            logger.warning("Failed to generate ID, default to 1: " + ex.getMessage());
        }
    }

    /**
     * Generic method to setup auto-jump/segment behavior for digit-only fields.
     * - currentField: current JTextField
     * - nextField: next JTextField to receive overflow (can be null)
     * - prevField: previous JTextField for backspace navigation (can be null)
     * - limit: maximum digits allowed in currentField
     */
    private void setupAutoJump(final javax.swing.JTextField currentField,
                               final javax.swing.JTextField nextField,
                               final javax.swing.JTextField prevField,
                               final int limit) {

        // Document filter to enforce digit-only input and auto-forward overflow
        javax.swing.text.AbstractDocument doc =
                (javax.swing.text.AbstractDocument) currentField.getDocument();

        doc.setDocumentFilter(new javax.swing.text.DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String text, javax.swing.text.AttributeSet attr)
                    throws javax.swing.text.BadLocationException {
                handleAutoJump(fb, offset, text, attr, currentField, nextField, limit);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, javax.swing.text.AttributeSet attrs)
                    throws javax.swing.text.BadLocationException {
                handleAutoJump(fb, offset, text, attrs, currentField, nextField, limit);
            }
        });

        // Key listener to support Backspace navigation to previous field when empty
        currentField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_BACK_SPACE
                    && currentField.getText().isEmpty()
                    && prevField != null) {
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        prevField.requestFocusInWindow();
                        prevField.setCaretPosition(prevField.getText().length());
                    });
                }
            }
        });
    }

    /**
     * Core insertion handler: enforces digits only, fills current field up to limit,
     * and forwards any remaining characters to the next field (appended, caret set to end).
     */
    private void handleAutoJump(javax.swing.text.DocumentFilter.FilterBypass fb,
                                int offset, String text, javax.swing.text.AttributeSet attrs,
                                javax.swing.JTextField currentField,
                                javax.swing.JTextField nextField,
                                int limit)
            throws javax.swing.text.BadLocationException {

        if (text == null) return;

        // Allow only digits
        if (!text.matches("\\d+")) return;

        int currentLength = fb.getDocument().getLength();
        int totalLength = currentLength + text.length();

        if (totalLength <= limit) {
            // Insert normally if within limit
            fb.insertString(offset, text, attrs);
        } else {
            // Fill up to the limit
            int allowed = limit - currentLength;
            if (allowed > 0) {
                fb.insertString(offset, text.substring(0, allowed), attrs);
            }

            // Forward remaining characters to nextField without selecting (append)
            if (nextField != null) {
                String remaining = text.substring(allowed);
                javax.swing.SwingUtilities.invokeLater(() -> {
                    nextField.setText(nextField.getText() + remaining);
                    nextField.setCaretPosition(nextField.getText().length());
                    nextField.requestFocusInWindow();
                });
            }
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

        btnGrp_Gender = new javax.swing.ButtonGroup();
        pnl_background = new javax.swing.JPanel();
        pnl_header = new javax.swing.JPanel();
        lbl_logo = new javax.swing.JLabel();
        lbl_title = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnl_doctor = new javax.swing.JPanel();
        lbl_ID = new javax.swing.JLabel();
        lbl_username = new javax.swing.JLabel();
        lbl_name = new javax.swing.JLabel();
        txt_username = new javax.swing.JTextField();
        lbl_IC = new javax.swing.JLabel();
        lbl_email = new javax.swing.JLabel();
        lbl_PhoneNo = new javax.swing.JLabel();
        lbl_address = new javax.swing.JLabel();
        lbl_picture = new javax.swing.JLabel();
        pnl_picture = new javax.swing.JPanel();
        lbl_ProfilePic = new javax.swing.JLabel();
        btn_upload = new javax.swing.JButton();
        btn_cancel = new javax.swing.JButton();
        btn_add = new javax.swing.JButton();
        txt_password = new javax.swing.JTextField();
        txt_name = new javax.swing.JTextField();
        lbl_password = new javax.swing.JLabel();
        txt_email = new javax.swing.JTextField();
        txt_phone1 = new javax.swing.JTextField();
        lbl_SecurityQ = new javax.swing.JLabel();
        txt_securityAns = new javax.swing.JTextField();
        lbl_qualification = new javax.swing.JLabel();
        lbl_experience = new javax.swing.JLabel();
        lbl_languages = new javax.swing.JLabel();
        lbl_WorkingDays = new javax.swing.JLabel();
        lbl_ConsultationHours = new javax.swing.JLabel();
        lbl_DOB = new javax.swing.JLabel();
        lbl_Gender = new javax.swing.JLabel();
        cbo_securityQ = new javax.swing.JComboBox<>();
        txt_qualification = new javax.swing.JTextField();
        rbo_Male = new javax.swing.JRadioButton();
        rbo_Female = new javax.swing.JRadioButton();
        lbl_specialization = new javax.swing.JLabel();
        lbl_status = new javax.swing.JLabel();
        jDateChooser = new com.toedter.calendar.JDateChooser();
        spn_Consultation1 = new javax.swing.JSpinner();
        spn_Consultation2 = new javax.swing.JSpinner();
        jLabel1 = new javax.swing.JLabel();
        cbo_WorkingD1 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cbo_WorkingD2 = new javax.swing.JComboBox<>();
        pnl_languages = new javax.swing.JScrollPane();
        lst_languages = new javax.swing.JList<>();
        spn_experience = new javax.swing.JSpinner();
        cbo_specialization = new javax.swing.JComboBox<>();
        pnl_address = new javax.swing.JScrollPane();
        txt_address = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        txt_phone2 = new javax.swing.JTextField();
        txt_phone3 = new javax.swing.JTextField();
        txt_ic1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txt_ic2 = new javax.swing.JTextField();
        txt_ic3 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(248, 252, 255));

        pnl_header.putClientProperty("FlatLaf.style", "arc: 50;");
        pnl_header.setBackground(new java.awt.Color(54, 152, 254));

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_logo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_title.setForeground(new java.awt.Color(255, 255, 255));
        lbl_title.setText("Register Doctor");

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.putClientProperty("FlatLaf.style", "arc: 50;");

        pnl_doctor.setBackground(new java.awt.Color(254, 255, 255));
        pnl_doctor.setPreferredSize(new java.awt.Dimension(660, 1240));

        lbl_ID.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ID.setText("ID: ");

        lbl_username.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_username.setText("Username:");

        lbl_name.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_name.setText("Name:");

        txt_username.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_username.putClientProperty("JTextField.showClearButton", true);
        txt_username.putClientProperty("JTextField.placeholderText", "Enter username");
        txt_username.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_username.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_usernameActionPerformed(evt);
            }
        });

        lbl_IC.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_IC.setText("IC:");

        lbl_email.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_email.setText("Email:");

        lbl_PhoneNo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_PhoneNo.setText("Phone Number:");

        lbl_address.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_address.setText("Address:");

        lbl_picture.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_picture.setText("Profile Picture");

        pnl_picture.setBackground(new java.awt.Color(223, 241, 255));
        pnl_picture.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_ProfilePic.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_upload.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_upload.setText("Upload Picture");
        btn_upload.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_upload.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_upload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_uploadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_pictureLayout = new javax.swing.GroupLayout(pnl_picture);
        pnl_picture.setLayout(pnl_pictureLayout);
        pnl_pictureLayout.setHorizontalGroup(
            pnl_pictureLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_pictureLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_pictureLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_upload, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_ProfilePic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_pictureLayout.setVerticalGroup(
            pnl_pictureLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_pictureLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_ProfilePic, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_upload, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        btn_cancel.setBackground(new java.awt.Color(221, 113, 111));
        btn_cancel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_cancel.setForeground(new java.awt.Color(255, 255, 255));
        btn_cancel.setText("CANCEL");
        btn_cancel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_cancel.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cancelActionPerformed(evt);
            }
        });

        btn_add.setBackground(new java.awt.Color(64, 157, 255));
        btn_add.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_add.setForeground(new java.awt.Color(255, 255, 255));
        btn_add.setText("ADD");
        btn_add.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_add.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_addActionPerformed(evt);
            }
        });

        txt_password.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_password.putClientProperty("JTextField.showClearButton", true);
        txt_password.putClientProperty("JTextField.placeholderText", "Enter password");
        txt_password.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_password.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        txt_name.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_name.putClientProperty("JTextField.showClearButton", true);
        txt_name.putClientProperty("JTextField.placeholderText", "Enter name");
        txt_name.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_name.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_nameActionPerformed(evt);
            }
        });

        lbl_password.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_password.setText("Password:");

        txt_email.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_email.putClientProperty("JTextField.showClearButton", true);
        txt_email.putClientProperty("JTextField.placeholderText", "Enter email");
        txt_email.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_email.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_emailActionPerformed(evt);
            }
        });

        txt_phone1.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_phone1.putClientProperty("JTextField.placeholderText", "XXX");
        txt_phone1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_phone1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txt_phone1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_phone1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_phone1ActionPerformed(evt);
            }
        });

        lbl_SecurityQ.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_SecurityQ.setText("Security Question:");

        txt_securityAns.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_securityAns.putClientProperty("JTextField.showClearButton", true);
        txt_securityAns.putClientProperty("JTextField.placeholderText", "Enter answer");
        txt_securityAns.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_securityAns.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_securityAns.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_securityAnsActionPerformed(evt);
            }
        });

        lbl_qualification.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_qualification.setText("Qualification:");

        lbl_experience.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_experience.setText("Experience:");

        lbl_languages.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_languages.setText("Languages:");

        lbl_WorkingDays.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_WorkingDays.setText("Working Days:");

        lbl_ConsultationHours.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ConsultationHours.setText("Consultation Hours:");

        lbl_DOB.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_DOB.setText("DOB:");
        lbl_DOB.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Gender.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Gender.setText("Gender:");

        cbo_securityQ.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_securityQ.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a question", "1. What is your father's name?", "2. What is your pet's name?", "3. What is your car's license plate number?" }));
        cbo_securityQ.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_securityQ.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_securityQ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_securityQActionPerformed(evt);
            }
        });

        txt_qualification.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_qualification.putClientProperty("JTextField.showClearButton", true);
        txt_qualification.putClientProperty("JTextField.placeholderText", "Enter qualification");
        txt_qualification.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_qualification.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_qualification.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_qualificationActionPerformed(evt);
            }
        });

        btnGrp_Gender.add(rbo_Male);
        rbo_Male.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rbo_Male.setText("Male");
        rbo_Male.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnGrp_Gender.add(rbo_Female);
        rbo_Female.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rbo_Female.setText("Female");
        rbo_Female.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        lbl_specialization.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_specialization.setText("Specialization:");

        lbl_status.putClientProperty("FlatLaf.style", "arc:30");
        lbl_status.setBackground(new java.awt.Color(0, 204, 51));
        lbl_status.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_status.setForeground(new java.awt.Color(255, 255, 255));
        lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/success.png"))); // NOI18N
        lbl_status.setText("   Login Failed! Incorrect username or password!");
        lbl_status.setOpaque(true);

        jDateChooser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        spn_Consultation1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spn_Consultation1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        spn_Consultation1.putClientProperty("JComponent.roundRect", true);
        spn_Consultation1.putClientProperty("FlatLaf.style", "arc:999");

        spn_Consultation2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spn_Consultation2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        spn_Consultation2.putClientProperty("JComponent.roundRect", true);
        spn_Consultation2.putClientProperty("FlatLaf.style", "arc:999");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("-");

        cbo_WorkingD1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_WorkingD1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" }));
        cbo_WorkingD1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_WorkingD1.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_WorkingD1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_WorkingD1ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("-");

        cbo_WorkingD2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_WorkingD2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" }));
        cbo_WorkingD2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_WorkingD2.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_WorkingD2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_WorkingD2ActionPerformed(evt);
            }
        });

        pnl_languages.putClientProperty("FlatLaf.style", "arc: 15;");

        lst_languages.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lst_languages.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "English", "Malay", "Mandarin", "Cantonese", "Tamil", "Hindi", "Arabic", "Japanese", "Korean", "French", "German", "Spanish" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lst_languages.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lst_languages.setFixedCellHeight(25);
        lst_languages.putClientProperty("FlatLaf.style", "selectionArc: 8;");
        pnl_languages.setViewportView(lst_languages);

        spn_experience.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spn_experience.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        spn_experience.putClientProperty("JComponent.roundRect", true);
        spn_experience.putClientProperty("FlatLaf.style", "arc:999");

        cbo_specialization.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_specialization.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a specialization", "Cardiology", "Neurology", "Orthopedics", "Pediatrics", "Surgery" }));
        cbo_specialization.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_specialization.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_specialization.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_specializationActionPerformed(evt);
            }
        });

        pnl_address.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_address.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_address.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_address.setColumns(20);
        txt_address.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_address.setLineWrap(true);
        txt_address.setRows(5);
        txt_address.setWrapStyleWord(true);
        pnl_address.setViewportView(txt_address);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("-");

        txt_phone2.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_phone2.putClientProperty("JTextField.placeholderText", "XXXX");
        txt_phone2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_phone2.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txt_phone2.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_phone2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_phone2ActionPerformed(evt);
            }
        });

        txt_phone3.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_phone3.putClientProperty("JTextField.placeholderText", "XXXX");
        txt_phone3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_phone3.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txt_phone3.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_phone3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_phone3ActionPerformed(evt);
            }
        });

        txt_ic1.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_ic1.putClientProperty("JTextField.placeholderText", "XXXXXX");
        txt_ic1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_ic1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_ic1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_ic1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ic1ActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("-");

        txt_ic2.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_ic2.putClientProperty("JTextField.placeholderText", "XX");
        txt_ic2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_ic2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_ic2.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_ic2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ic2ActionPerformed(evt);
            }
        });

        txt_ic3.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_ic3.putClientProperty("JTextField.placeholderText", "XXXX");
        txt_ic3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_ic3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_ic3.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_ic3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ic3ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("-");

        javax.swing.GroupLayout pnl_doctorLayout = new javax.swing.GroupLayout(pnl_doctor);
        pnl_doctor.setLayout(pnl_doctorLayout);
        pnl_doctorLayout.setHorizontalGroup(
            pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_doctorLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_doctorLayout.createSequentialGroup()
                                .addComponent(lbl_ConsultationHours)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(spn_Consultation1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(spn_Consultation2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnl_doctorLayout.createSequentialGroup()
                                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_qualification)
                                    .addComponent(lbl_experience)
                                    .addComponent(lbl_languages)
                                    .addComponent(lbl_WorkingDays))
                                .addGap(18, 18, 18)
                                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                                        .addComponent(cbo_WorkingD1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_WorkingD2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(pnl_languages, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(spn_experience, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_qualification, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnl_doctorLayout.createSequentialGroup()
                                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_Gender)
                                    .addComponent(lbl_DOB))
                                .addGap(98, 98, 98)
                                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                                        .addComponent(rbo_Male)
                                        .addGap(18, 18, 18)
                                        .addComponent(rbo_Female)))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_doctorLayout.createSequentialGroup()
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnl_doctorLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btn_cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_add, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lbl_status, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_doctorLayout.createSequentialGroup()
                                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_email)
                                            .addComponent(lbl_IC))
                                        .addGap(39, 39, 39)
                                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(pnl_doctorLayout.createSequentialGroup()
                                                .addComponent(txt_ic1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel4)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txt_ic2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel5)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txt_ic3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_username)
                                            .addComponent(lbl_password)
                                            .addComponent(lbl_name))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txt_username, javax.swing.GroupLayout.DEFAULT_SIZE, 252, Short.MAX_VALUE)
                                            .addComponent(txt_password)
                                            .addComponent(txt_name)))
                                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                                        .addComponent(lbl_PhoneNo)
                                        .addGap(18, 18, 18)
                                        .addComponent(txt_phone1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txt_phone2, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txt_phone3, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 86, Short.MAX_VALUE)
                                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnl_picture, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbl_picture)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_doctorLayout.createSequentialGroup()
                                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lbl_ID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_doctorLayout.createSequentialGroup()
                                        .addComponent(lbl_address)
                                        .addGap(18, 18, 18)
                                        .addComponent(pnl_address, javax.swing.GroupLayout.PREFERRED_SIZE, 428, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_doctorLayout.createSequentialGroup()
                                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_SecurityQ)
                                            .addComponent(lbl_specialization))
                                        .addGap(18, 18, 18)
                                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cbo_specialization, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txt_securityAns)
                                                .addComponent(cbo_securityQ, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(22, 22, 22))))
        );
        pnl_doctorLayout.setVerticalGroup(
            pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_doctorLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(lbl_ID)
                .addGap(18, 18, 18)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_username)
                            .addComponent(txt_username, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(13, 13, 13)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_password)
                            .addComponent(txt_password, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_name)
                            .addComponent(txt_name, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_IC)
                            .addComponent(txt_ic1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(txt_ic2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_ic3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_email)
                            .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_PhoneNo)
                            .addComponent(txt_phone1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(txt_phone2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_phone3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                        .addComponent(lbl_picture)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnl_picture, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_address)
                    .addComponent(pnl_address, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_SecurityQ)
                    .addComponent(cbo_securityQ, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_securityAns, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_specialization)
                    .addComponent(cbo_specialization, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnl_doctorLayout.createSequentialGroup()
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_qualification)
                            .addComponent(txt_qualification, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_experience)
                            .addComponent(spn_experience, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_languages)
                            .addComponent(pnl_languages, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_WorkingDays)
                            .addComponent(cbo_WorkingD1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addComponent(cbo_WorkingD2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_ConsultationHours)
                            .addComponent(spn_Consultation1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spn_Consultation2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addGap(18, 18, 18)
                        .addComponent(jDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbl_DOB, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Gender)
                    .addComponent(rbo_Male)
                    .addComponent(rbo_Female))
                .addGap(18, 18, 18)
                .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_doctorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_add, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(pnl_doctor);

        javax.swing.GroupLayout pnl_headerLayout = new javax.swing.GroupLayout(pnl_header);
        pnl_header.setLayout(pnl_headerLayout);
        pnl_headerLayout.setHorizontalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_headerLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_title)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnl_headerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 704, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnl_headerLayout.setVerticalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_headerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_logo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 592, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );
        pnl_backgroundLayout.setVerticalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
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

    private void txt_usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_usernameActionPerformed

    private void btn_uploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_uploadActionPerformed
         UploadProfilePicForm form = new UploadProfilePicForm();
         form.setRole("Doctor");
         if (GeneratedID != null && !GeneratedID.trim().isEmpty()) {
             form.setFileName(GeneratedID);
         }
         form.addWindowListener(new java.awt.event.WindowAdapter() {
             @Override
             public void windowClosed(java.awt.event.WindowEvent e) {
                 if (!form.isUploadSuccess()) return;
                 String ext = form.getSelectedFileExtension(); // returns like ".png"
                 if (ext != null && !ext.trim().isEmpty()) {
                     int w = lbl_ProfilePic.getWidth();
                     int h = lbl_ProfilePic.getHeight();
                     if (w <= 0) w = lbl_ProfilePic.getPreferredSize().width;
                     if (h <= 0) h = lbl_ProfilePic.getPreferredSize().height;
                     lbl_ProfilePic.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(GeneratedID + ext), w, h));
                     lbl_ProfilePic.revalidate();
                     lbl_ProfilePic.repaint();
                 }
             }
         });
         form.setVisible(true);
     }//GEN-LAST:event_btn_uploadActionPerformed

    private void btn_cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancelActionPerformed
        this.dispose();
    }//GEN-LAST:event_btn_cancelActionPerformed

    private void btn_addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addActionPerformed
        java.util.function.BiConsumer<String, Boolean> showStatus = (msg, ok) -> {
            lbl_status.setVisible(true);
            lbl_status.setOpaque(true);
            if (ok) {
                lbl_status.setBackground(new java.awt.Color(0, 204, 51));
                lbl_status.setIcon(IconHelper.getSuccessIcon());
            } else {
                lbl_status.setBackground(new java.awt.Color(221, 113, 111));
                lbl_status.setIcon(IconHelper.getErrorIcon());
            }
            lbl_status.setText("   " + msg);
        };

        try {
            // Gather basic fields
            String id = (GeneratedID == null) ? "" : GeneratedID.trim();
            String username = txt_username.getText() == null ? "" : txt_username.getText().trim();
            String password = txt_password.getText() == null ? "" : txt_password.getText().trim();
            String name = txt_name.getText() == null ? "" : txt_name.getText().trim();
            String email = txt_email.getText() == null ? "" : txt_email.getText().trim();
            String address = txt_address.getText() == null ? "" : txt_address.getText().trim();
            String qualification = txt_qualification.getText() == null ? "" : txt_qualification.getText().trim();

            // Basic validations
            if (username.isEmpty()) { showStatus.accept("Username is required.", false); return; }
            if (!UserInputValidation.isPasswordValid(password)) { showStatus.accept("Password must be at least 6 characters.", false); return; }
            if (name.isEmpty() || !UserInputValidation.isNotPureNumber(name)) { showStatus.accept("Name is required and cannot be purely numeric.", false); return; }
            if (!UserInputValidation.isEmailValid(email)) { showStatus.accept("Invalid email address.", false); return; }
            if (address.isEmpty()) { showStatus.accept("Address is required.", false); return; }
            if (qualification.isEmpty()) { showStatus.accept("Qualification is required.", false); return; }

            // IC parts
            String ic1 = txt_ic1.getText() == null ? "" : txt_ic1.getText().trim();
            String ic2 = txt_ic2.getText() == null ? "" : txt_ic2.getText().trim();
            String ic3 = txt_ic3.getText() == null ? "" : txt_ic3.getText().trim();
            if (!(ic1.matches("\\d{6}") && ic2.matches("\\d{2}") && ic3.matches("\\d{4}"))) { showStatus.accept("IC must be XXXXXX-XX-XXXX.", false); return; }
            String ic = ic1 + "-" + ic2 + "-" + ic3;

            // Phone parts
            String p1 = txt_phone1.getText() == null ? "" : txt_phone1.getText().trim();
            String p2 = txt_phone2.getText() == null ? "" : txt_phone2.getText().trim();
            String p3 = txt_phone3.getText() == null ? "" : txt_phone3.getText().trim();
            if (!(p1.matches("\\d{3}") && p2.matches("\\d{3,4}") && p3.matches("\\d{3,4}"))) { showStatus.accept("Phone must be 3-3/4-3/4 digits.", false); return; }
            String phone = p1 + "-" + p2 + " " + p3;

            // Profile picture filename (if uploaded exist), else default
            String profilePic = "DefaultDoctor.png";
            String baseImg = "src/assets/images/user/Doctor/";
            for (String ext : new String[]{".png", ".jpg", ".jpeg"}) {
                java.io.File f = new java.io.File(baseImg + GeneratedID + ext);
                if (f.exists()) { profilePic = GeneratedID + ext; break; }
            }

            // Security question and answer
            int secIdx = cbo_securityQ.getSelectedIndex();
            String secAns = txt_securityAns.getText() == null ? "" : txt_securityAns.getText().trim();
            if (secIdx <= 0) { showStatus.accept("Please select a security question.", false); return; }
            if (secAns.isEmpty()) { showStatus.accept("Please provide a security answer.", false); return; }
            String security = secIdx + "-" + secAns;

            // Last login for a new account
            String lastLogin = DateTime.getDT();

            // Specialization
            String specialization = String.valueOf(cbo_specialization.getSelectedItem());
            if (specialization == null || specialization.trim().isEmpty()) { showStatus.accept("Please select a specialization.", false); return; }

            // Experience
            int years = 0;
            try { years = ((Number) spn_experience.getValue()).intValue(); } catch (Exception ignore) {}
            if (years < 0) years = 0;
            String experienceStr = years + " years";

            // Languages
            java.util.List<String> langs = lst_languages.getSelectedValuesList();
            if (langs == null || langs.isEmpty()) { showStatus.accept("Please select at least one language.", false); return; }
            String languages = String.join(", ", langs);

            // Working days
            String wd1 = String.valueOf(cbo_WorkingD1.getSelectedItem());
            String wd2 = String.valueOf(cbo_WorkingD2.getSelectedItem());
            if (!UserInputValidation.isWorkingDaysValid(wd1, wd2)) { showStatus.accept("Invalid working days range.", false); return; }
            String workingDays = wd1 + "-" + wd2;

            // Consultation hours
            String ch1 = String.valueOf(spn_Consultation1.getValue());
            String ch2 = String.valueOf(spn_Consultation2.getValue());
            if (!UserInputValidation.isConsultationHoursValid(ch1, ch2)) { showStatus.accept("Invalid consultation hours.", false); return; }
            String consultationHours = ch1 + "-" + ch2;

            // DOB -> yyyy-MM-dd
            java.util.Date dobDate = jDateChooser.getDate();
            if (dobDate == null) { showStatus.accept("Please select date of birth.", false); return; }
            java.time.LocalDate dobLocal = dobDate.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            String dob = dobLocal.toString();

            // Gender
            String gender = rbo_Male.isSelected() ? "Male" : (rbo_Female.isSelected() ? "Female" : null);
            if (gender == null) { showStatus.accept("Please select gender.", false); return; }

            // Serialize in the expected order
            StringBuilder sb = new StringBuilder();
            sb.append(id).append("~")
              .append(username).append("~")
              .append(password).append("~")
              .append(name).append("~")
              .append(ic).append("~")
              .append(email).append("~")
              .append(phone).append("~")
              .append(address).append("~")
              .append(profilePic).append("~")
              .append(security).append("~")
              .append(lastLogin).append("~")
              .append(specialization).append("~")
              .append(qualification).append("~")
              .append(experienceStr).append("~")
              .append(languages).append("~")
              .append(workingDays).append("~")
              .append(consultationHours).append("~")
              .append(dob).append("~")
              .append(gender);

            String path = backend.utility.FileHelper.getBaseDirectory() + "user/Doctor.txt";
            backend.utility.FileHelper.appendStringToFile(path, sb.toString());

            // Log admin action similar to AddItemsForm
            String adminName = InventoryService.getCurrentAdminName();
            if (adminName == null || adminName.trim().isEmpty()) {
                adminName = "Unknown Admin";
            }
            ActivityLogger.logAdminAction(adminName, "Added Doctor.txt data for ID: " + id);

            // Success feedback
            showStatus.accept("Doctor added successfully.", true);

            // Auto close after 1 second
            javax.swing.Timer t = new javax.swing.Timer(1000, e -> {
                ((javax.swing.Timer) e.getSource()).stop();
                this.dispose();
            });
            t.setRepeats(false);
            t.start();

            // Reset form for next entry
            generateID();
            lbl_ID.setText("ID: " + GeneratedID);
            txt_username.setText("");
            txt_password.setText("");
            txt_name.setText("");
            txt_email.setText("");
            txt_address.setText("");
            txt_ic1.setText(""); txt_ic2.setText(""); txt_ic3.setText("");
            txt_phone1.setText(""); txt_phone2.setText(""); txt_phone3.setText("");
            cbo_securityQ.setSelectedIndex(0); txt_securityAns.setText("");
            cbo_specialization.setSelectedIndex(0);
            txt_qualification.setText("");
            spn_experience.setValue(0);
            lst_languages.clearSelection();
            cbo_WorkingD1.setSelectedIndex(0);
            cbo_WorkingD2.setSelectedIndex(0);
            try { spn_Consultation1.setValue("09:00"); } catch (Exception ignore) {}
            try { spn_Consultation2.setValue("17:00"); } catch (Exception ignore) {}
            jDateChooser.setDate(null);
            btnGrp_Gender.clearSelection();
            int w = lbl_ProfilePic.getWidth();
            int h = lbl_ProfilePic.getHeight();
            if (w <= 0) w = lbl_ProfilePic.getPreferredSize().width;
            if (h <= 0) h = lbl_ProfilePic.getPreferredSize().height;
            lbl_ProfilePic.setIcon(IconHelper.resizeIcon(IconHelper.getProfileIcon(), w, h));
        } catch (Exception ex) {
            logger.warning("Failed to add doctor: " + ex.getMessage());
            showStatus.accept("An unexpected error occurred. Please try again.", false);
        }
    }//GEN-LAST:event_btn_addActionPerformed

    private void txt_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_nameActionPerformed

    private void txt_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_emailActionPerformed

    private void txt_phone1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_phone1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_phone1ActionPerformed

    private void txt_securityAnsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_securityAnsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_securityAnsActionPerformed

    private void cbo_securityQActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_securityQActionPerformed

    }//GEN-LAST:event_cbo_securityQActionPerformed

    private void txt_qualificationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_qualificationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_qualificationActionPerformed

    private void cbo_WorkingD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_WorkingD1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_WorkingD1ActionPerformed

    private void cbo_WorkingD2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_WorkingD2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_WorkingD2ActionPerformed

    private void cbo_specializationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_specializationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_specializationActionPerformed

    private void txt_phone2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_phone2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_phone2ActionPerformed

    private void txt_phone3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_phone3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_phone3ActionPerformed

    private void txt_ic1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ic1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_ic1ActionPerformed

    private void txt_ic2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ic2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_ic2ActionPerformed

    private void txt_ic3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ic3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_ic3ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new RegisterDoctorFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btnGrp_Gender;
    private javax.swing.JButton btn_add;
    private javax.swing.JButton btn_cancel;
    private javax.swing.JButton btn_upload;
    private javax.swing.JComboBox<String> cbo_WorkingD1;
    private javax.swing.JComboBox<String> cbo_WorkingD2;
    private javax.swing.JComboBox<String> cbo_securityQ;
    private javax.swing.JComboBox<String> cbo_specialization;
    private com.toedter.calendar.JDateChooser jDateChooser;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_ConsultationHours;
    private javax.swing.JLabel lbl_DOB;
    private javax.swing.JLabel lbl_Gender;
    private javax.swing.JLabel lbl_IC;
    private javax.swing.JLabel lbl_ID;
    private javax.swing.JLabel lbl_PhoneNo;
    private javax.swing.JLabel lbl_ProfilePic;
    private javax.swing.JLabel lbl_SecurityQ;
    private javax.swing.JLabel lbl_WorkingDays;
    private javax.swing.JLabel lbl_address;
    private javax.swing.JLabel lbl_email;
    private javax.swing.JLabel lbl_experience;
    private javax.swing.JLabel lbl_languages;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_password;
    private javax.swing.JLabel lbl_picture;
    private javax.swing.JLabel lbl_qualification;
    private javax.swing.JLabel lbl_specialization;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JLabel lbl_username;
    private javax.swing.JList<String> lst_languages;
    private javax.swing.JScrollPane pnl_address;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_doctor;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JScrollPane pnl_languages;
    private javax.swing.JPanel pnl_picture;
    private javax.swing.JRadioButton rbo_Female;
    private javax.swing.JRadioButton rbo_Male;
    private javax.swing.JSpinner spn_Consultation1;
    private javax.swing.JSpinner spn_Consultation2;
    private javax.swing.JSpinner spn_experience;
    private javax.swing.JTextArea txt_address;
    private javax.swing.JTextField txt_email;
    private javax.swing.JTextField txt_ic1;
    private javax.swing.JTextField txt_ic2;
    private javax.swing.JTextField txt_ic3;
    private javax.swing.JTextField txt_name;
    private javax.swing.JTextField txt_password;
    private javax.swing.JTextField txt_phone1;
    private javax.swing.JTextField txt_phone2;
    private javax.swing.JTextField txt_phone3;
    private javax.swing.JTextField txt_qualification;
    private javax.swing.JTextField txt_securityAns;
    private javax.swing.JTextField txt_username;
    // End of variables declaration//GEN-END:variables
}
