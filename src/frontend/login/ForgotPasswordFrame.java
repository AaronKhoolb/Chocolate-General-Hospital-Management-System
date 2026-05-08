
package frontend.login;

import backend.utility.FileHelper;
import backend.utility.IconHelper;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;
import java.util.ArrayList;

public class ForgotPasswordFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ForgotPasswordFrame.class.getName());
    
    /**
     * Creates new form ForgotPasswordFrame
     */
    public ForgotPasswordFrame() {
        initComponents();
        setupUI();
        addListeners();
    }
    
    private void setupUI() {
        // Initially hide status label
        lbl_status.setVisible(false);
        
        // Set forgot password icon
        ImageIcon fpIcon = IconHelper.getForgotPasswordIcon();
        if (fpIcon != null) {
            lbl_user.setIcon(IconHelper.resizeIcon(fpIcon, 300, 290));
        }
        
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void addListeners() {
        // Back button listener
        btn_back.addActionListener(e -> returnToLogin());
        
        // Username field real-time validation
        txt_username.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {}
            
            @Override
            public void keyReleased(KeyEvent e) {
                validateUsernameRealTime();
            }
            
            @Override
            public void keyTyped(KeyEvent e) {}
        });
        
        // Enter key listeners for smooth navigation
        txt_username.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    cbo_SecurityQuestion.requestFocus();
                }
            }
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyReleased(KeyEvent e) {}
        });
        
        txt_answer.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btn_loginActionPerformed(null);
                }
            }
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyReleased(KeyEvent e) {}
        });
    }
    
    private void validateUsernameRealTime() {
        String role = (String) cbo_SelectRole.getSelectedItem();
        String username = txt_username.getText().trim();
        
        // Clear status if username is empty or role not selected
        if (username.isEmpty() || role == null || "Select Role".equals(role)) {
            lbl_status.setVisible(false);
            return;
        }
        
        // Check if username exists in the selected role's data file
        if (!isUsernameValid(role, username)) {
            showStatus("User not found in " + role + " records!", false);
        } else {
            lbl_status.setVisible(false);
        }
    }
    
    private boolean isUsernameValid(String role, String username) {
        if ("Superuser".equals(role)) {
            return "superuser".equals(username);
        }
        
        String filePath = getFilePathForRole(role);
        if (filePath == null) return false;
        
        List<String> lines = FileHelper.readAllLinesToList(filePath);
        if (lines.isEmpty()) return false;
        
        int[] indices = getColumnIndicesForRole(role);
        int usernameIdx = indices[0];
        
        // Skip header line
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            
            String[] parts = line.split("~", -1);
            if (parts.length > usernameIdx && username.equals(parts[usernameIdx])) {
                return true;
            }
        }
        
        return false;
    }
    
    private void showStatus(String message, boolean isSuccess) {
        lbl_status.setVisible(true);
        if (isSuccess) {
            lbl_status.setBackground(new java.awt.Color(0, 204, 51));
            lbl_status.setIcon(IconHelper.getSuccessIcon());
        } else {
            lbl_status.setBackground(new java.awt.Color(221, 113, 111));
            lbl_status.setIcon(IconHelper.getErrorIcon());
        }
        lbl_status.setText("   " + message);
    }
    
    private void returnToLogin() {
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setVisible(true);
        this.dispose();
    }
    
    private String getFilePathForRole(String role) {
        String base = FileHelper.getBaseDirectory() + "user/";
        switch (role) {
            case "Admin":
                return base + "Admin.txt";
            case "Doctor":
                return base + "Doctor.txt";
            case "Patient":
                return base + "Patient.txt";
            default:
                return null;
        }
    }
    
    private int[] getColumnIndicesForRole(String role) {
        // Return indices: [usernameIdx, passwordIdx, idIdx, nameIdx, profileIdx, lastLoginIdx, securityQuestionIdx, securityAnswerIdx]
        int usernameIdx = 1;
        int passwordIdx = 2;
        int idIdx = 0;
        int nameIdx = 3;
        int profileIdx;
        int lastLoginIdx;
        int securityQuestionIdx;
        int securityAnswerIdx;
        
        switch (role) {
            case "Admin":
                profileIdx = 8;
                securityQuestionIdx = 9;
                lastLoginIdx = 10;
                securityAnswerIdx = 9; // Security question contains both question number and answer
                break;
            case "Doctor":
                profileIdx = 8;
                securityQuestionIdx = 9;
                lastLoginIdx = 10;
                securityAnswerIdx = 9; // Security question contains both question number and answer
                break;
            case "Patient":
                profileIdx = 10;
                securityQuestionIdx = 11;
                lastLoginIdx = 12;
                securityAnswerIdx = 11; // Security question contains both question number and answer
                break;
            default:
                profileIdx = 8;
                securityQuestionIdx = 9;
                lastLoginIdx = 10;
                securityAnswerIdx = 9;
        }
        return new int[]{usernameIdx, passwordIdx, idIdx, nameIdx, profileIdx, lastLoginIdx, securityQuestionIdx, securityAnswerIdx};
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
        pnl_login = new javax.swing.JPanel();
        btn_back = new javax.swing.JButton();
        lbl_user = new javax.swing.JLabel();
        cbo_SelectRole = new javax.swing.JComboBox<>();
        txt_username = new javax.swing.JTextField();
        btn_login = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cbo_SecurityQuestion = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_answer = new javax.swing.JTextField();
        lbl_logo = new javax.swing.JLabel();
        lbl_hospital = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(248, 252, 255));

        pnl_header.putClientProperty("FlatLaf.style", "arc: 50;");
        pnl_header.setBackground(new java.awt.Color(54, 152, 254));

        pnl_login.putClientProperty("FlatLaf.style", "arc: 50;");
        pnl_login.setBackground(new java.awt.Color(254, 255, 255));

        btn_back.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_back.setForeground(new java.awt.Color(66, 142, 206));
        btn_back.setText("← Back");
        btn_back.setBorder(null);
        btn_back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_back.setOpaque(true);

        lbl_user.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_user.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/ForgotPassword.png"))); // NOI18N

        cbo_SelectRole.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_SelectRole.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cbo_SelectRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Role", "Admin", "Doctor", "Patient", "Superuser" }));
        cbo_SelectRole.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        txt_username.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_username.putClientProperty("JTextField.showClearButton", true);
        txt_username.putClientProperty("JTextField.placeholderText", "Username");
        txt_username.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_username.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        btn_login.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_login.setBackground(new java.awt.Color(64, 157, 255));
        btn_login.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btn_login.setForeground(new java.awt.Color(255, 255, 255));
        btn_login.setText("Reset Password");
        btn_login.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_loginActionPerformed(evt);
            }
        });

        lbl_status.putClientProperty("FlatLaf.style", "arc:30");
        lbl_status.setBackground(new java.awt.Color(0, 204, 51));
        lbl_status.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_status.setForeground(new java.awt.Color(255, 255, 255));
        lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/success.png"))); // NOI18N
        lbl_status.setText("   Login Failed! Incorrect username or password!");
        lbl_status.setOpaque(true);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Forgot Password?");

        cbo_SelectRole.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_SecurityQuestion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cbo_SecurityQuestion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a question", "1. What is your father's name?", "2. What is your pet's name?", "3. What is your car's license plate number?" }));
        cbo_SecurityQuestion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Security Question");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Role");

        txt_answer.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_answer.putClientProperty("JTextField.showClearButton", true);
        txt_answer.putClientProperty("JTextField.placeholderText", "Answer");
        txt_answer.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_answer.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        javax.swing.GroupLayout pnl_loginLayout = new javax.swing.GroupLayout(pnl_login);
        pnl_login.setLayout(pnl_loginLayout);
        pnl_loginLayout.setHorizontalGroup(
            pnl_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_loginLayout.createSequentialGroup()
                .addGroup(pnl_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnl_loginLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btn_back, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(99, 99, 99))
                    .addGroup(pnl_loginLayout.createSequentialGroup()
                        .addContainerGap(71, Short.MAX_VALUE)
                        .addComponent(lbl_user, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(65, 65, 65)
                        .addGroup(pnl_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cbo_SelectRole, 0, 430, Short.MAX_VALUE)
                            .addComponent(txt_username)
                            .addComponent(btn_login, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbl_status, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbo_SecurityQuestion, 0, 430, Short.MAX_VALUE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(txt_answer))))
                .addGap(71, 71, 71))
        );
        pnl_loginLayout.setVerticalGroup(
            pnl_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_loginLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(pnl_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_back)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnl_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_loginLayout.createSequentialGroup()
                        .addGap(0, 12, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbo_SelectRole, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txt_username, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbo_SecurityQuestion, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)
                        .addComponent(txt_answer, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_login, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21))
                    .addGroup(pnl_loginLayout.createSequentialGroup()
                        .addComponent(lbl_user, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))))
        );

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/logo/logo(60x60).png"))); // NOI18N
        lbl_logo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        lbl_hospital.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_hospital.setForeground(new java.awt.Color(255, 255, 255));
        lbl_hospital.setText("CHOCOLATE GENERAL HOSPITAL MANAGEMENT SYSTEM");

        javax.swing.GroupLayout pnl_headerLayout = new javax.swing.GroupLayout(pnl_header);
        pnl_header.setLayout(pnl_headerLayout);
        pnl_headerLayout.setHorizontalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_headerLayout.createSequentialGroup()
                .addGroup(pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_headerLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbl_hospital))
                    .addGroup(pnl_headerLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnl_login, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnl_headerLayout.setVerticalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_headerLayout.createSequentialGroup()
                .addGroup(pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnl_headerLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_hospital, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_login, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );
        pnl_backgroundLayout.setVerticalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_loginActionPerformed
        String role = (String) cbo_SelectRole.getSelectedItem();
        String username = txt_username.getText().trim();
        String selectedQuestion = (String) cbo_SecurityQuestion.getSelectedItem();
        String answer = txt_answer.getText().trim();
        
        // Input validation
        if (role == null || "Select Role".equals(role)) {
            showStatus("Please select a role!", false);
            return;
        }
        
        if (username.isEmpty()) {
            showStatus("Please enter username!", false);
            return;
        }
        
        if (selectedQuestion == null || "Select a question".equals(selectedQuestion)) {
            showStatus("Please select a security question!", false);
            return;
        }
        
        if (answer.isEmpty()) {
            showStatus("Please enter your answer!", false);
            return;
        }
        
        // Superuser cannot reset via this screen (hardcoded credentials)
        if ("Superuser".equals(role)) {
            if ("superuser".equals(username)) {
                showStatus("Superuser password cannot be reset here.", false);
            } else {
                showStatus("User not found in Superuser records!", false);
            }
            return;
        }
        
        // Check if username exists first
        if (!isUsernameValid(role, username)) {
            showStatus("User not found in " + role + " records!", false);
            return;
        }
        
        // Extract question number from selection (1, 2, or 3)
        String questionNumber = selectedQuestion.substring(0, 1);
        
        // Verify security question and answer
        if (verifySecurityAnswer(role, username, questionNumber, answer)) {
            // Show password reset dialog
            showPasswordResetDialog(role, username);
        } else {
            showStatus("Incorrect security answer!", false);
        }
    }//GEN-LAST:event_btn_loginActionPerformed
    
    private boolean verifySecurityAnswer(String role, String username, String questionNumber, String answer) {
        if ("Superuser".equals(role)) {
            // For Superuser, we can hardcode or skip security verification
            return "superuser".equals(username);
        }
        
        String filePath = getFilePathForRole(role);
        if (filePath == null) return false;
        
        List<String> lines = FileHelper.readAllLinesToList(filePath);
        if (lines.isEmpty()) return false;
        
        int[] indices = getColumnIndicesForRole(role);
        int usernameIdx = indices[0];
        int securityIdx = indices[6]; // security question index
        
        // Skip header line
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            
            String[] parts = line.split("~", -1);
            if (parts.length > Math.max(usernameIdx, securityIdx) && username.equals(parts[usernameIdx])) {
                // Security data format: "questionNumber-answer"
                String securityData = parts[securityIdx];
                String[] securityParts = securityData.split("-", 2);
                
                if (securityParts.length == 2) {
                    String storedQuestionNumber = securityParts[0];
                    String storedAnswer = securityParts[1];
                    
                    return questionNumber.equals(storedQuestionNumber) && answer.equalsIgnoreCase(storedAnswer);
                }
            }
        }
        
        return false;
    }
    
    private void showPasswordResetDialog(String role, String username) {
        JDialog resetDialog = new JDialog(this, "Reset Password", true);
        resetDialog.setSize(400, 200);
        resetDialog.setLocationRelativeTo(this);
        resetDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridBagLayout());
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        
        // New password field
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new java.awt.Insets(10, 10, 5, 5);
        panel.add(new JLabel("New Password:"), gbc);
        
        JPasswordField newPasswordField = new JPasswordField(20);
        gbc.gridx = 1; gbc.gridy = 0; gbc.insets = new java.awt.Insets(10, 5, 5, 10);
        panel.add(newPasswordField, gbc);
        
        // Confirm password field
        gbc.gridx = 0; gbc.gridy = 1; gbc.insets = new java.awt.Insets(5, 10, 10, 5);
        panel.add(new JLabel("Confirm Password:"), gbc);
        
        JPasswordField confirmPasswordField = new JPasswordField(20);
        gbc.gridx = 1; gbc.gridy = 1; gbc.insets = new java.awt.Insets(5, 5, 10, 10);
        panel.add(confirmPasswordField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton confirmButton = new JButton("Confirm");
        JButton cancelButton = new JButton("Cancel");
        
        confirmButton.addActionListener(e -> {
            String newPassword = new String(newPasswordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());
            
            if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(resetDialog, "Please fill in both password fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(resetDialog, "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (newPassword.length() < 6) {
                JOptionPane.showMessageDialog(resetDialog, "Password must be at least 6 characters long!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Update password in data file
            if (updatePasswordInFile(role, username, newPassword)) {
                resetDialog.dispose();
                showStatus("Reset successful, redirecting to Login in 2 seconds...", true);
                
                // Auto-redirect after 2 seconds
                Timer timer = new Timer(2000, event -> returnToLogin());
                timer.setRepeats(false);
                timer.start();
            } else {
                JOptionPane.showMessageDialog(resetDialog, "Failed to update password. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cancelButton.addActionListener(e -> resetDialog.dispose());
        
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.insets = new java.awt.Insets(10, 10, 10, 10);
        panel.add(buttonPanel, gbc);
        
        resetDialog.add(panel);
        resetDialog.setVisible(true);
    }
    
    private boolean updatePasswordInFile(String role, String username, String newPassword) {
        if ("Superuser".equals(role)) {
            // Superuser password is hardcoded, cannot be changed via file
            return false;
        }
        
        String filePath = getFilePathForRole(role);
        if (filePath == null) return false;
        
        List<String> lines = FileHelper.readAllLinesToList(filePath);
        if (lines.isEmpty()) return false;
        
        int[] indices = getColumnIndicesForRole(role);
        int usernameIdx = indices[0];
        int passwordIdx = indices[1];
        
        boolean updated = false;
        List<String> newLines = new ArrayList<>();
        
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (i == 0) {
                newLines.add(line); // header
                continue;
            }
            
            if (line.trim().isEmpty()) {
                newLines.add(line);
                continue;
            }
            
            String[] parts = line.split("~", -1);
            if (parts.length > Math.max(usernameIdx, passwordIdx) && username.equals(parts[usernameIdx])) {
                parts[passwordIdx] = newPassword;
                updated = true;
                newLines.add(String.join("~", parts));
            } else {
                newLines.add(line);
            }
        }
        
        if (updated) {
            FileHelper.editAndOverwriteFile(filePath, newLines);
        }
        
        return updated;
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
        java.awt.EventQueue.invokeLater(() -> new ForgotPasswordFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_back;
    private javax.swing.JButton btn_login;
    private javax.swing.JComboBox<String> cbo_SecurityQuestion;
    private javax.swing.JComboBox<String> cbo_SelectRole;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JLabel lbl_user;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JPanel pnl_login;
    private javax.swing.JTextField txt_answer;
    private javax.swing.JTextField txt_username;
    // End of variables declaration//GEN-END:variables
}
