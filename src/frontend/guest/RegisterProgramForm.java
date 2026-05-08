/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.guest;

import frontend.login.*;
import backend.utility.IconHelper;
import frontend.admin.RegisterPatientFrame;
import backend.utility.FileHelper;
import backend.models.HealthcarePrograms.Registration;
import java.util.List;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

/**
 * Login form for user authentication
 * @author Aaron
 */
public class RegisterProgramForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegisterProgramForm.class.getName());
    
    /**
     * Creates new form LoginFrame
     */
    public RegisterProgramForm() {
        initComponents();
        setupUI();
        initProgramUI();
        // Initialize: disable the combo box until a date is selected
        cbo_slot.setEnabled(false);
        // Listen for date changes, validate not past, and dynamically refresh available time slots
        jDateChooser.addPropertyChangeListener("date", evt -> {
            validateNotPastDate();
            updateSlotComboBox();
        });
    }
    
    private String SelectedProgramID;
    
    // Fixed time slot list
    private static final List<String> FIXED_TIME_SLOTS = Arrays.asList(
        "08:00-09:00",
        "09:00-10:00",
        "10:00-11:00",
        "11:00-12:00",
        "13:00-14:00",
        "14:00-15:00",
        "15:00-16:00",
        "16:00-17:00"
    );

    private void setupUI() {
        setLocationRelativeTo(null);
        setResizable(false);
        
        lbl_logo.setIcon(IconHelper.resizeIcon(IconHelper.getLogoIcon(), 50, 50));
        // Optional: set date display format to improve UX
        jDateChooser.setDateFormatString("d MMM yyyy");
        
        // Restrict date selection to today or future dates
        java.time.LocalDate today = java.time.LocalDate.now();
        java.util.Date minDate = java.util.Date.from(today.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant());
        jDateChooser.setMinSelectableDate(minDate);
        
        lbl_status.setVisible(false);
    }

    private void initProgramUI() {
        SelectedProgramID = Registration.getProgramID();
        List<String> ProgramsList = FileHelper.readAllLinesToList("src/assets/data/Program/ProgramsInfo.txt");
        String Title = null;
        
        for (String ProgramLine : ProgramsList) {
            String[] parts = ProgramLine.split("~");
            String FileID = parts[0];
            
            if (SelectedProgramID.equals(FileID)) {
                Title = parts[1];
            }
        }
        
        lbl_ProgramName.setText(Title);
        
        switch (SelectedProgramID) {
            case "1":
                lbl_ProgramPic.setIcon(IconHelper.resizeIcon(IconHelper.getHP1Icon(), 135, 135));
                break;
            case "2":
                lbl_ProgramPic.setIcon(IconHelper.resizeIcon(IconHelper.getHP2Icon(), 135, 135));
                break;
            case "3":
                lbl_ProgramPic.setIcon(IconHelper.resizeIcon(IconHelper.getHP3Icon(), 135, 135));
                break;
            case "4":
                lbl_ProgramPic.setIcon(IconHelper.resizeIcon(IconHelper.getHP4Icon(), 135, 135));
                break;
        }
        
    }

    // Dynamically refresh available time slots (based on selected date and existing bookings)
    private void updateSlotComboBox() {
        Date utilDate = jDateChooser.getDate();
        if (utilDate == null) {
            // No date selected: clear and disable
            cbo_slot.removeAllItems();
            cbo_slot.addItem("Select an available slot");
            cbo_slot.setEnabled(false);
            return;
        }
        // Date selected: enable and populate
        cbo_slot.setEnabled(true);
        cbo_slot.removeAllItems();
        cbo_slot.addItem("Select an available slot");

        LocalDate selected = utilToLocalDate(utilDate);
        // Read bookings from Participants.txt: ProgramID~PatientID~Date~Available Slot
        String path = FileHelper.getBaseDirectory() + "Program/Participants.txt";
        List<String> lines = FileHelper.readDataToList(path); // skip header

        // Collect occupied time slots (same ProgramID and same date)
        Set<String> booked = new HashSet<>();
        if (lines != null) {
            for (String line : lines) {
                if (line == null || line.trim().isEmpty()) continue;
                String[] parts = line.split("~", -1);
                if (parts.length < 4) continue;
                String pid = parts[0].trim();
                String dateStr = parts[2].trim();
                String slot = parts[3].trim();
                if (!SelectedProgramID.equals(pid)) continue;
                LocalDate d = parseDateToLocalDate(dateStr);
                if (d != null && d.equals(selected)) {
                    booked.add(slot);
                }
            }
        }

        // Fill only the unoccupied time slots
        for (String slot : FIXED_TIME_SLOTS) {
            if (!booked.contains(slot)) {
                cbo_slot.addItem(slot);
            }
        }
    }

    private static LocalDate utilToLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private static LocalDate parseDateToLocalDate(String s) {
        if (s == null) return null;
        String v = s.trim().replaceAll("\\s+", " ");
        v = v.replace("Sept ", "Sep ");
        DateTimeFormatter[] fmts = new DateTimeFormatter[]{
            DateTimeFormatter.ofPattern("d MMM uuuu", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.ENGLISH)
        };
        for (DateTimeFormatter f : fmts) {
            try {
                return LocalDate.parse(v, f);
            } catch (DateTimeParseException ignore) {}
        }
        return null;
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
        lbl_hospital = new javax.swing.JLabel();
        pnl_content = new javax.swing.JPanel();
        btn_back = new javax.swing.JButton();
        btn_submit = new javax.swing.JButton();
        lbl_Heading = new javax.swing.JLabel();
        txt_password = new javax.swing.JPasswordField();
        lbl_username = new javax.swing.JLabel();
        txt_username = new javax.swing.JTextField();
        lbl_password = new javax.swing.JLabel();
        lbl_date = new javax.swing.JLabel();
        jDateChooser = new com.toedter.calendar.JDateChooser();
        lbl_slot = new javax.swing.JLabel();
        cbo_slot = new javax.swing.JComboBox<>();
        lbl_ProgramPic = new javax.swing.JLabel();
        lbl_ProgramName = new javax.swing.JLabel();
        lbl_status = new javax.swing.JLabel();
        lbl_NoAcc = new javax.swing.JLabel();
        btn_SignUp = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(224, 240, 253));

        pnl_header.putClientProperty("FlatLaf.style", "arc: 30;");
        pnl_header.setBackground(new java.awt.Color(255, 255, 255));

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_hospital.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbl_hospital.setText("CHOCOLATE GENERAL HOSPITAL MANAGEMENT SYSTEM");

        javax.swing.GroupLayout pnl_headerLayout = new javax.swing.GroupLayout(pnl_header);
        pnl_header.setLayout(pnl_headerLayout);
        pnl_headerLayout.setHorizontalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_headerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_hospital, javax.swing.GroupLayout.PREFERRED_SIZE, 507, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnl_headerLayout.setVerticalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lbl_logo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lbl_hospital, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)
        );

        pnl_content.putClientProperty("FlatLaf.style", "arc: 30;");
        pnl_content.setBackground(new java.awt.Color(255, 255, 255));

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

        btn_submit.setBackground(new java.awt.Color(64, 157, 255));
        btn_submit.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btn_submit.setForeground(new java.awt.Color(255, 255, 255));
        btn_submit.setText("Submit");
        btn_submit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_submit.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_submitActionPerformed(evt);
            }
        });

        lbl_Heading.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lbl_Heading.setForeground(new java.awt.Color(66, 142, 206));
        lbl_Heading.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Heading.setText("Healthcare Program");

        txt_password.putClientProperty(
            "FlatLaf.style",
            "arc:20; showRevealButton:true"
        );
        txt_password.putClientProperty("JTextField.placeholderText", "Enter password");
        txt_password.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_password.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        lbl_username.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_username.setText("Username:");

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

        lbl_password.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_password.setText("Password:");

        lbl_date.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_date.setText("Date:");

        jDateChooser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lbl_slot.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_slot.setText("Available Slot:");

        cbo_slot.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_slot.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select an available slot" }));
        cbo_slot.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_slot.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_slot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_slotActionPerformed(evt);
            }
        });

        lbl_ProgramPic.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_ProgramName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ProgramName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_ProgramName.setText("Cardiac Rehabilitation");

        lbl_status.putClientProperty("FlatLaf.style", "arc:30");
        lbl_status.setBackground(new java.awt.Color(0, 204, 51));
        lbl_status.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_status.setForeground(new java.awt.Color(255, 255, 255));
        lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/success.png"))); // NOI18N
        lbl_status.setText("   Login Failed! Incorrect username or password!");
        lbl_status.setOpaque(true);

        lbl_NoAcc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_NoAcc.setForeground(new java.awt.Color(102, 102, 102));
        lbl_NoAcc.setText("Don't have an account?");

        btn_SignUp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_SignUp.setForeground(new java.awt.Color(66, 142, 206));
        btn_SignUp.setText("Sign up");
        btn_SignUp.setBorder(null);
        btn_SignUp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_SignUp.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btn_SignUp.setOpaque(true);
        btn_SignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SignUpActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_contentLayout = new javax.swing.GroupLayout(pnl_content);
        pnl_content.setLayout(pnl_contentLayout);
        pnl_contentLayout.setHorizontalGroup(
            pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_contentLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Heading, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_contentLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbl_status, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnl_contentLayout.createSequentialGroup()
                        .addComponent(btn_back)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbl_NoAcc, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btn_SignUp, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(btn_submit, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_contentLayout.createSequentialGroup()
                        .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnl_contentLayout.createSequentialGroup()
                                .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_password)
                                    .addComponent(lbl_username)
                                    .addComponent(lbl_date))
                                .addGap(36, 36, 36)
                                .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_username, javax.swing.GroupLayout.DEFAULT_SIZE, 252, Short.MAX_VALUE)
                                    .addComponent(txt_password, javax.swing.GroupLayout.DEFAULT_SIZE, 252, Short.MAX_VALUE)
                                    .addComponent(jDateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(pnl_contentLayout.createSequentialGroup()
                                .addComponent(lbl_slot)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cbo_slot, 0, 252, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_ProgramName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbl_ProgramPic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(16, 16, 16))
        );
        pnl_contentLayout.setVerticalGroup(
            pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_contentLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Heading)
                .addGap(18, 18, 18)
                .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_contentLayout.createSequentialGroup()
                        .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_username)
                            .addComponent(txt_username, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_password)
                            .addComponent(txt_password, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jDateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                            .addComponent(lbl_date, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(lbl_ProgramPic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_ProgramName)
                    .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_slot)
                        .addComponent(cbo_slot, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_NoAcc)
                        .addComponent(btn_SignUp))
                    .addGroup(pnl_contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_submit, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_back)))
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnl_content, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnl_header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnl_backgroundLayout.setVerticalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_content, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void btn_backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_backActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btn_backActionPerformed

    private void btn_submitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_submitActionPerformed
        // 1) Get user inputs
        String username = txt_username.getText().trim();
        String password = new String(txt_password.getPassword());
    
        // 2) Validate user
        boolean valid = Registration.validateUser(username, password);
    
        lbl_status.setVisible(true);
        if (!valid) {
            lbl_status.setBackground(new java.awt.Color(221, 113, 111)); // Red
            lbl_status.setIcon(IconHelper.getErrorIcon());
            lbl_status.setText("   Invalid username or password");
            return;
        } else {
            lbl_status.setBackground(new java.awt.Color(0, 204, 51)); // Green
            lbl_status.setIcon(IconHelper.getSuccessIcon());
            lbl_status.setText("   Validation successful!");
        }
    
        // 3) Get appointment info
        java.util.Date utilDate = jDateChooser.getDate();
        if (utilDate == null) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Please select a date before submitting.",
                "Missing date",
                javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        // Defensive check: block past date selection
        java.time.LocalDate selectedLocal = utilToLocalDate(utilDate);
        java.time.LocalDate today = java.time.LocalDate.now();
        if (selectedLocal.isBefore(today)) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "You can only select today or a future date.",
                "Invalid date",
                javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }
    
        Object sel = cbo_slot.getSelectedItem();
        String slot = sel == null ? null : sel.toString();
        if (slot == null || slot.trim().isEmpty() || "Select an available slot".equals(slot)) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Please select an available time slot before submitting.",
                "Missing time slot",
                javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }
    
        String programId = SelectedProgramID;
        String patientId = Registration.getPatientID();
    
        // Format date as: d MMM uuuu (e.g., 5 Sep 2025)
        java.time.LocalDate localDate = utilToLocalDate(utilDate);
        String dateStr = localDate.format(java.time.format.DateTimeFormatter.ofPattern("d MMM uuuu", java.util.Locale.ENGLISH));
    
        // Append to Participants.txt: ProgramID~PatientID~Date~Available Slot
        String path = FileHelper.getBaseDirectory() + "Program/Participants.txt";
        String newLine = programId + "~" + patientId + "~" + dateStr + "~" + slot;
        FileHelper.appendStringToFile(path, newLine);
    
        // Feedback and close after 1 second
        lbl_status.setBackground(new java.awt.Color(0, 204, 51));
        lbl_status.setIcon(IconHelper.getSuccessIcon());
        lbl_status.setText("   Registration successful!");
    
        btn_submit.setEnabled(false);
        javax.swing.Timer t = new javax.swing.Timer(1000, e2 -> {
            ((javax.swing.Timer) e2.getSource()).stop();
            this.dispose();
        });
        t.setRepeats(false);
        t.start();
    }//GEN-LAST:event_btn_submitActionPerformed

    private void txt_usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_usernameActionPerformed

    private void cbo_slotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_slotActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_slotActionPerformed

    private void btn_SignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SignUpActionPerformed
        // TODO add your handling code here:
        new RegisterPatientFrame().setVisible(true);
    }//GEN-LAST:event_btn_SignUpActionPerformed

    private boolean validateNotPastDate() {
        java.util.Date utilDate = jDateChooser.getDate();
        if (utilDate == null) {
            return true;
        }
        java.time.LocalDate selected = utilToLocalDate(utilDate);
        java.time.LocalDate today = java.time.LocalDate.now();
        if (selected.isBefore(today)) {
            // Reset to today and warn
            jDateChooser.setDate(java.sql.Date.valueOf(today));
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "You can only select today or a future date.",
                "Invalid date",
                javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return false;
        }
        return true;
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
        java.awt.EventQueue.invokeLater(() -> new RegisterProgramForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_SignUp;
    private javax.swing.JButton btn_back;
    private javax.swing.JButton btn_submit;
    private javax.swing.JComboBox<String> cbo_slot;
    private com.toedter.calendar.JDateChooser jDateChooser;
    private javax.swing.JLabel lbl_Heading;
    private javax.swing.JLabel lbl_NoAcc;
    private javax.swing.JLabel lbl_ProgramName;
    private javax.swing.JLabel lbl_ProgramPic;
    private javax.swing.JLabel lbl_date;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_password;
    private javax.swing.JLabel lbl_slot;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JLabel lbl_username;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_content;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_username;
    // End of variables declaration//GEN-END:variables
}
