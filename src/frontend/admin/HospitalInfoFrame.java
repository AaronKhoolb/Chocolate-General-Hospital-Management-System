/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.admin;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.JOptionPane;

import backend.utility.IconHelper;
import backend.utility.FileHelper;
import backend.models.assistance.ActivityLogger;
import backend.models.SessionContext;
import frontend.guest.HomepageFrame;

import java.util.ArrayList;
import java.util.List;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 *
 * @author Aaron
 */
public class HospitalInfoFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HospitalInfoFrame.class.getName());

    /**
     * Creates new form NewJFrame
     */
    public HospitalInfoFrame() {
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
        initServicesTab();
        initVisitorInfoTab();
        ReadData2VisitingHours();
        ReadData2General();
        initServices_cbo();
        ReadData2Services();
        ReadData2Guidelines();
        ReadData2Precaution();
        ReadData2Amenities();
        ReadData2FAQ();
        ReadData2Awards();
        ReadData2Reviews();
        initAwards_PatientNameCBO();
    }
    
    private static String SelectedServicesIconName;
    
    public static String getSelectedServicesIconName() {
        return SelectedServicesIconName;
    }
    
    // Doctor tab data and helpers
    private final List<String[]> doctorMaster = new ArrayList<>(); // Each String[] holds: ID, Name, Specialization, Qualification, Experience, Languages, Working Days, Consultation Hours, Last Login
    private TableRowSorter<DefaultTableModel> doctorSorter;
    private boolean doctorListenersWired = false;

    // ===== Patient tab data and helpers =====
    private final List<String[]> patientMaster = new ArrayList<>(); // Each: ID, Name, Gender, DOB, Phone Number, Blood Type, Last Login
    private TableRowSorter<DefaultTableModel> patientSorter;
    private boolean patientListenersWired = false;
    private String selectedPatientID;
    
    // Settings for my Flatlaf theme UI compponent
    private void initAllUI() {
        // set the icon placement ABOVE the title
        jTabbedPane1.putClientProperty("JTabbedPane.tabIconPlacement", SwingConstants.TOP);

        // set icon for the first tab
        jTabbedPane1.setIconAt(0, IconHelper.resizeIcon(IconHelper.getGeneralSettingsIcon(), 25, 25));
        jTabbedPane1.setIconAt(1, IconHelper.resizeIcon(IconHelper.getH1Icon(), 25, 25));
        jTabbedPane1.setIconAt(2, IconHelper.resizeIcon(IconHelper.getH2Icon(), 25, 25));
        jTabbedPane1.setIconAt(3, IconHelper.resizeIcon(IconHelper.getAwardsIcon(), 25, 25));
        jTabbedPane1.setIconAt(4, IconHelper.resizeIcon(IconHelper.getReviewIcon(), 25, 25));
        
        // set tab width
        jTabbedPane1.putClientProperty("JTabbedPane.minimumTabWidth", 100);
        jTabbedPane1.putClientProperty("JTabbedPane.maximumTabWidth", 100);
        
        lbl_Sdoctor13.setIcon(IconHelper.resizeIcon(IconHelper.getAllowIcon(), 30, 40));
        lbl_Sdoctor14.setIcon(IconHelper.resizeIcon(IconHelper.getRestrictIcon(), 30, 40));
    }
    
    private void initServicesTab() {
        // set the icon placement ABOVE the title
        jTabbedPane2.putClientProperty("JTabbedPane.tabIconPlacement", SwingConstants.TOP);
        
        // set tab icon
        jTabbedPane2.setIconAt(0, IconHelper.resizeIcon(IconHelper.getCardiologyIcon(), 40, 40));
        jTabbedPane2.setIconAt(1, IconHelper.resizeIcon(IconHelper.getNeurologyIcon(), 40, 40));
        jTabbedPane2.setIconAt(2, IconHelper.resizeIcon(IconHelper.getOrthopedicsIcon(), 40, 40));
        jTabbedPane2.setIconAt(3, IconHelper.resizeIcon(IconHelper.getPediatricsIcon(), 40, 40));
        jTabbedPane2.setIconAt(4, IconHelper.resizeIcon(IconHelper.getSurgeryIcon(), 40, 40));
        
        // Remove the content separator line
        jTabbedPane2.putClientProperty("JTabbedPane.showContentSeparator", false);
        
        lbl_Simage1.setIcon(IconHelper.resizeIcon(IconHelper.getCardiologyIcon(), 200, 150));
        lbl_Simage2.setIcon(IconHelper.resizeIcon(IconHelper.getNeurologyIcon(), 200, 150));
        lbl_Simage4.setIcon(IconHelper.resizeIcon(IconHelper.getOrthopedicsIcon(), 200, 150));
        lbl_Simage6.setIcon(IconHelper.resizeIcon(IconHelper.getPediatricsIcon(), 200, 150));
        lbl_Simage8.setIcon(IconHelper.resizeIcon(IconHelper.getSurgeryIcon(), 200, 150));
    }
    
    private void initVisitorInfoTab() {
        // set the icon placement ABOVE the title
        jTabbedPane3.putClientProperty("JTabbedPane.tabIconPlacement", SwingConstants.TOP);
        
        // set tab icon
        jTabbedPane3.setIconAt(0, IconHelper.resizeIcon(IconHelper.getCalendarIcon(), 35, 35));
        jTabbedPane3.setIconAt(1, IconHelper.resizeIcon(IconHelper.getGuidelinesIcon(), 40, 40));
        jTabbedPane3.setIconAt(2, IconHelper.resizeIcon(IconHelper.getSafetyMeasuresIcon(), 40, 40));
        jTabbedPane3.setIconAt(3, IconHelper.resizeIcon(IconHelper.getAmenitiesIcon(), 40, 40));
        jTabbedPane3.setIconAt(4, IconHelper.resizeIcon(IconHelper.getFAQIcon(), 40, 40));
        
        // Remove the content separator line
        jTabbedPane3.putClientProperty("JTabbedPane.showContentSeparator", false);
    }
    
    private void ReadData2General() {
        List<String> GeneralList = FileHelper.readAllLinesToList("src/assets/data/Hospital/General.txt");
        String HospitalName = GeneralList.get(1);
        String Slogan = GeneralList.get(3);
        String Services_Doctor = GeneralList.get(5);
        String VisitorInformation = GeneralList.get(7);
        String HealthPrograms = GeneralList.get(9);
        String MainLine = GeneralList.get(11);
        String WhatsApp = GeneralList.get(13);
        String Ambulance = GeneralList.get(15);
        String Email = GeneralList.get(17);
        String Location = GeneralList.get(19);
        
        txt_HospitalName.setText(HospitalName);
        txt_Slogan.setText(Slogan);
        txt_SercicesDescription.setText(Services_Doctor);
        txt_InfoDescription.setText(VisitorInformation);
        txt_ProgramsDescription.setText(HealthPrograms);
        txt_MainLine.setText(MainLine);
        txtWhatsApp.setText(WhatsApp);
        txt_Ambulance.setText(Ambulance);
        txt_Email.setText(Email);
        txt_Location.setText(Location);
    }
    
    private void ReadData2VisitingHours() {
        try {
            String filePath = "src/assets/data/Hospital/VisitingHours.txt";
            List<String> lines = FileHelper.readDataToList(filePath); // skip header line

            String[] columns = new String[] {
                "Department", "Morning Hours", "Afternoon Hours", "Evening Hours", "Notes"
            };

            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return true; // All cells editable
                }
            };

            for (String line : lines) {
                if (line == null) continue;
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("~", -1);
                String[] row = new String[5];
                for (int i = 0; i < 5; i++) {
                    row[i] = i < parts.length ? parts[i].trim() : "";
                }
                model.addRow(row);
            }

            tbl_VisitingHours.setModel(model);
        } catch (Exception ex) {
            logger.warning("Failed to initialize visiting hours (admin): " + ex.getMessage());
        }
    }
    
    private void initServices_cbo() {
        // Clear all related combo boxes first
        cbo_Sdoctor1.removeAllItems();
        cbo_Sdoctor2.removeAllItems();
        cbo_Sdoctor3.removeAllItems();
        cbo_Sdoctor4.removeAllItems();
        cbo_Sdoctor5.removeAllItems();
        cbo_Sdoctor6.removeAllItems();
        cbo_Sdoctor7.removeAllItems();
        cbo_Sdoctor8.removeAllItems();
        cbo_Sdoctor9.removeAllItems();
        cbo_Sdoctor10.removeAllItems();

        // Read Doctor.txt (include header) and populate per specialization
        String doctorPath = FileHelper.getBaseDirectory() + "user/Doctor.txt";
        List<String> lines = FileHelper.readAllLinesToList(doctorPath);

        int startIdx = 0;
        if (!lines.isEmpty()) {
            String first = lines.get(0) == null ? "" : lines.get(0).trim();
            if (!first.isEmpty() && first.toLowerCase().startsWith("id~")) {
                startIdx = 1; // skip header line
            }
        }

        for (int i = startIdx; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line == null) continue;
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("~");
            if (parts.length < 12) continue; // ensure we have Specialization index

            String id = parts[0].trim();
            String name = parts[3].trim();
            String specialization = parts[11].trim();
            String item = id + " ~ " + name; // Format: DoctorID ~ DoctorName

            if (specialization.equalsIgnoreCase("Cardiology")) {
                cbo_Sdoctor1.addItem(item);
                cbo_Sdoctor2.addItem(item);
            } else if (specialization.equalsIgnoreCase("Neurology")) {
                cbo_Sdoctor3.addItem(item);
                cbo_Sdoctor4.addItem(item);
            } else if (specialization.equalsIgnoreCase("Orthopedics")) {
                cbo_Sdoctor5.addItem(item);
                cbo_Sdoctor6.addItem(item);
            } else if (specialization.equalsIgnoreCase("Pediatrics")) {
                cbo_Sdoctor7.addItem(item);
                cbo_Sdoctor8.addItem(item);
            } else if (specialization.equalsIgnoreCase("Surgery")) {
                cbo_Sdoctor9.addItem(item);
                cbo_Sdoctor10.addItem(item);
            }
        }
    }
    
    // Helper: select item in combo box by matching Doctor ID against items formatted as "ID ~ Name"
    private void selectComboByDoctorId(javax.swing.JComboBox<String> combo, String doctorId) {
        if (combo == null) return;
        if (doctorId == null) return;
        String target = doctorId.trim();
        if (target.isEmpty()) return;
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (item == null) continue;
            String txt = item.trim();
            if (txt.startsWith(target + " ~") || txt.equals(target)) {
                combo.setSelectedIndex(i);
                return;
            }
            String[] sp = txt.split("~");
            if (sp.length > 0 && sp[0].trim().equals(target)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }
    
    private void ReadData2Services() {
        // Refresh service icons (in case an icon was uploaded)
        lbl_Simage1.setIcon(IconHelper.resizeIcon(IconHelper.getCardiologyIcon(), 200, 150));
        lbl_Simage2.setIcon(IconHelper.resizeIcon(IconHelper.getNeurologyIcon(), 200, 150));
        lbl_Simage4.setIcon(IconHelper.resizeIcon(IconHelper.getOrthopedicsIcon(), 200, 150));
        lbl_Simage6.setIcon(IconHelper.resizeIcon(IconHelper.getPediatricsIcon(), 200, 150));
        lbl_Simage8.setIcon(IconHelper.resizeIcon(IconHelper.getSurgeryIcon(), 200, 150));
        List<String> ServicesList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Services.txt");
        // Expect index 0 as header, services 1..5 as entries
        for (int no = 1; no <= 5; no++) {
            if (ServicesList == null || ServicesList.size() <= no) continue;
            String line = ServicesList.get(no);
            if (line == null) continue;
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("~", -1); // keep empty fields
            String title = parts.length > 1 ? parts[1].trim() : "";
            String desc = parts.length > 2 ? parts[2].trim() : "";
            String details = parts.length > 3 ? parts[3].trim() : "";
            String d1 = parts.length > 4 ? parts[4].trim() : "";
            String d2 = parts.length > 5 ? parts[5].trim() : "";

            switch (no) {
                case 1:
                    lbl_Stitlename1.setText(title);
                    txt_Sdescription1.setText(desc);
                    txt_Sdetails1.setText(details);
                    selectComboByDoctorId(cbo_Sdoctor1, d1);
                    selectComboByDoctorId(cbo_Sdoctor2, d2);
                    break;
                case 2:
                    lbl_Stitlename2.setText(title);
                    txt_Sdescription2.setText(desc);
                    txt_Sdetails2.setText(details);
                    selectComboByDoctorId(cbo_Sdoctor3, d1);
                    selectComboByDoctorId(cbo_Sdoctor4, d2);
                    break;
                case 3:
                    lbl_Stitlename3.setText(title);
                    txt_Sdescription3.setText(desc);
                    txt_Sdetails3.setText(details);
                    selectComboByDoctorId(cbo_Sdoctor5, d1);
                    selectComboByDoctorId(cbo_Sdoctor6, d2);
                    break;
                case 4:
                    lbl_Stitlename4.setText(title);
                    txt_Sdescription4.setText(desc);
                    txt_Sdetails4.setText(details);
                    selectComboByDoctorId(cbo_Sdoctor7, d1);
                    selectComboByDoctorId(cbo_Sdoctor8, d2);
                    break;
                case 5:
                    lbl_Stitlename5.setText(title);
                    txt_Sdescription5.setText(desc);
                    txt_Sdetails5.setText(details);
                    selectComboByDoctorId(cbo_Sdoctor9, d1);
                    selectComboByDoctorId(cbo_Sdoctor10, d2);
                    break;
                default:
                    break;
            }
        }
    }
    
    private void ReadData2Guidelines() {
        List<String> ServicesList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Guidelines.txt");
        String Allowances = ServicesList.get(0);
        String Restriction = ServicesList.get(1);
        
        txt_Sdetails7.setText(Allowances);
        txt_Sdetails11.setText(Restriction);
    }
    
    private String PrecautionIconName;
    
    // Safety Measures
    private void ReadData2Precaution() {
        List<String> PrecautionsList = FileHelper.readAllLinesToList("src/assets/data/Hospital/SafetyMeasures.txt");
        int SelectedPrecautionID = cbo_Sdoctor15.getSelectedIndex();
        String Title = null, Description = null;
        
        switch (SelectedPrecautionID) {
            case 0:
                Title = PrecautionsList.get(1);
                Description = PrecautionsList.get(2);
                lbl_Simage20.setIcon(IconHelper.resizeIcon(IconHelper.getSM1Icon(), 200, 150));
                PrecautionIconName = "1";
                break;
            case 1:
                Title = PrecautionsList.get(4);
                Description = PrecautionsList.get(5);
                lbl_Simage20.setIcon(IconHelper.resizeIcon(IconHelper.getSM2Icon(), 200, 150));
                PrecautionIconName = "2";
                break;
            case 2:
                Title = PrecautionsList.get(7);
                Description = PrecautionsList.get(8);
                lbl_Simage20.setIcon(IconHelper.resizeIcon(IconHelper.getSM3Icon(), 200, 150));
                PrecautionIconName = "3";
                break;
        }
        
        txt_Slogan1.setText(Title);
        txt_Sdescription8.setText(Description);
    }
    
    public String getPrecautionIconName() {
        return PrecautionIconName;
    }
    
    private String AmenitiesIconName;
    
    // Safety Measures
    private void ReadData2Amenities() {
        List<String> AmenitiesList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Amenities.txt");
        int SelectedAmenitiesID = cbo_Sdoctor16.getSelectedIndex();
        String Title = null, Description = null;
        
        switch (SelectedAmenitiesID) {
            case 0:
                Title = AmenitiesList.get(1);
                Description = AmenitiesList.get(2);
                lbl_Simage21.setIcon(IconHelper.resizeIcon(IconHelper.getA1Icon(), 200, 150));
                AmenitiesIconName = "1";
                break;
            case 1:
                Title = AmenitiesList.get(4);
                Description = AmenitiesList.get(5);
                lbl_Simage21.setIcon(IconHelper.resizeIcon(IconHelper.getA2Icon(), 200, 150));
                AmenitiesIconName = "2";
                break;
            case 2:
                Title = AmenitiesList.get(7);
                Description = AmenitiesList.get(8);
                lbl_Simage21.setIcon(IconHelper.resizeIcon(IconHelper.getA3Icon(), 200, 150));
                AmenitiesIconName = "3";
                break;
            case 3:
                Title = AmenitiesList.get(7);
                Description = AmenitiesList.get(8);
                lbl_Simage21.setIcon(IconHelper.resizeIcon(IconHelper.getA4Icon(), 200, 150));
                AmenitiesIconName = "4";
                break;
        }
        
        txt_Slogan2.setText(Title);
        txt_Sdescription11.setText(Description);
    }
    
    public String getAmenitiesIconName() {
        return AmenitiesIconName;
    }
    
    // Frequently Asked Question
    private void ReadData2FAQ() {
        List<String> QuestionList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Question.txt");
        txt_Sdescription12.setText(QuestionList.get(0));
    }
    
    private String AwardsIconName;
    
    // Awards
    private void ReadData2Awards() {
        List<String> AwardsList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Awards.txt");
        int SelectedAwardsID = cbo_awards.getSelectedIndex();
        String Title = null, Description = null;
        
        switch (SelectedAwardsID) {
            case 0:
                Title = AwardsList.get(1);
                Description = AwardsList.get(2);
                lbl_AwardsPic.setIcon(IconHelper.resizeIcon(IconHelper.getAwards1Icon(), 200, 150));
                AwardsIconName = "1";
                break;
            case 1:
                Title = AwardsList.get(4);
                Description = AwardsList.get(5);
                lbl_AwardsPic.setIcon(IconHelper.resizeIcon(IconHelper.getAwards2Icon(), 200, 150));
                AwardsIconName = "2";
                break;
            case 2:
                Title = AwardsList.get(7);
                Description = AwardsList.get(8);
                lbl_AwardsPic.setIcon(IconHelper.resizeIcon(IconHelper.getAwards3Icon(), 200, 150));
                AwardsIconName = "3";
                break;
        }
        
        txt_Atitle.setText(Title);
        txt_Adescription.setText(Description);
    }
    
    public String getAwardsIconName() {
        return AwardsIconName;
    }
    
    private void initAwards_PatientNameCBO() {
        try {
            // Reset combo box and add a default prompt
            cbo_patient.removeAllItems();
            cbo_patient.addItem("Select a patient");

            String path = FileHelper.getBaseDirectory() + "user/Patient.txt";
            java.util.List<String> lines = FileHelper.readDataToList(path); // skips header
            for (String line : lines) {
                if (line == null || line.trim().isEmpty()) continue;
                String[] t = line.split("~");
                if (t.length > 3) {
                    String id = t[0].trim();
                    String name = t[3].trim();
                    if (!id.isEmpty() && !name.isEmpty()) {
                        cbo_patient.addItem(id + " ~ " + name);
                    }
                }
            }

            // Auto-select previously saved patient if available
            if (selectedPatientID != null && !selectedPatientID.trim().isEmpty()) {
                boolean found = false;
                for (int i = 0; i < cbo_patient.getItemCount(); i++) {
                    String item = cbo_patient.getItemAt(i);
                    if (item == null) continue;
                    String[] parts = item.split("~", -1);
                    String idPart = parts.length > 0 ? parts[0].trim() : "";
                    if (selectedPatientID.equals(idPart)) {
                        cbo_patient.setSelectedIndex(i);
                        found = true;
                        break;
                    }
                }
                if (!found && cbo_patient.getItemCount() > 0) {
                    cbo_patient.setSelectedIndex(0);
                }
            } else if (cbo_patient.getItemCount() > 0) {
                cbo_patient.setSelectedIndex(0);
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.WARNING, "Failed to populate patient combo: " + ex.getMessage(), ex);
        }
    }
    
    private void ReadData2Reviews() {
        try {
            int idx = cbo_reviews.getSelectedIndex(); // 0..4 for Reviews 1..5
            if (idx < 0) idx = 0;

            java.util.List<String> reviews = FileHelper.readAllLinesToList(FileHelper.getBaseDirectory() + "Hospital/Review.txt");
            // header at index 0; data lines start at 1
            int dataLineIndex = idx + 1;

            if (reviews == null || reviews.size() <= dataLineIndex) {
                selectedPatientID = null;
                if (cbo_patient.getItemCount() > 0) {
                    cbo_patient.setSelectedIndex(0);
                }
                txt_feedback.setText("");
                lbl_date.setText("Posted On: -");
                return;
            }

            String line = reviews.get(dataLineIndex);
            if (line == null) line = "";
            String[] parts = line.split("~", -1);
            String pid = parts.length > 0 ? parts[0].trim() : "";
            String feedback = parts.length > 1 ? parts[1] : "";
            String date = parts.length > 2 ? parts[2] : "";

            // Update UI
            txt_feedback.setText(feedback);
            lbl_date.setText("Posted On: " + (date == null || date.trim().isEmpty() ? "-" : date.trim()));

            // Save and select patient
            selectedPatientID = pid;
            if (pid != null && !pid.isEmpty()) {
                boolean found = false;
                for (int i = 0; i < cbo_patient.getItemCount(); i++) {
                    String item = cbo_patient.getItemAt(i);
                    if (item == null) continue;
                    String[] p = item.split("~", -1);
                    String idPart = p.length > 0 ? p[0].trim() : "";
                    if (pid.equals(idPart)) {
                        cbo_patient.setSelectedIndex(i);
                        found = true;
                        break;
                    }
                }
                if (!found && cbo_patient.getItemCount() > 0) {
                    cbo_patient.setSelectedIndex(0);
                }
            } else if (cbo_patient.getItemCount() > 0) {
                cbo_patient.setSelectedIndex(0);
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.WARNING, "Failed to read reviews: " + ex.getMessage(), ex);
            txt_feedback.setText("");
            lbl_date.setText("Posted On: -");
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
        pnl_GeneralSettings = new javax.swing.JScrollPane();
        pnl_GeneralBackground = new javax.swing.JPanel();
        btn_save = new javax.swing.JButton();
        txt_HospitalName = new javax.swing.JTextField();
        lbl_HospitalName = new javax.swing.JLabel();
        lbl_Slogan = new javax.swing.JLabel();
        txt_Slogan = new javax.swing.JTextField();
        lbl_ServicesDescription = new javax.swing.JLabel();
        lbl_InfoDescription = new javax.swing.JLabel();
        txt_SercicesDescription = new javax.swing.JTextField();
        txt_InfoDescription = new javax.swing.JTextField();
        lbl_ProgramsDescription = new javax.swing.JLabel();
        txt_ProgramsDescription = new javax.swing.JTextField();
        lbl_MainLine = new javax.swing.JLabel();
        txt_MainLine = new javax.swing.JTextField();
        lbl_WhatsApp = new javax.swing.JLabel();
        txtWhatsApp = new javax.swing.JTextField();
        lbl_Ambualnce = new javax.swing.JLabel();
        txt_Ambulance = new javax.swing.JTextField();
        lbl_Email = new javax.swing.JLabel();
        txt_Email = new javax.swing.JTextField();
        lbl_Location = new javax.swing.JLabel();
        txt_Location = new javax.swing.JTextField();
        pnl_Services = new javax.swing.JPanel();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnl_Sbackground1 = new javax.swing.JPanel();
        lbl_Stitle1 = new javax.swing.JLabel();
        pnl_Image = new javax.swing.JPanel();
        lbl_Simage1 = new javax.swing.JLabel();
        btn_Supload1 = new javax.swing.JButton();
        lbl_Simage = new javax.swing.JLabel();
        pnl_Sdescription1 = new javax.swing.JScrollPane();
        txt_Sdescription1 = new javax.swing.JTextArea();
        lbl_Sdescription1 = new javax.swing.JLabel();
        lbl_Sdetails = new javax.swing.JLabel();
        pnl_Sdetails1 = new javax.swing.JScrollPane();
        txt_Sdetails1 = new javax.swing.JTextArea();
        lbl_Sdoctor1 = new javax.swing.JLabel();
        cbo_Sdoctor1 = new javax.swing.JComboBox<>();
        lbl_Sdoctor2 = new javax.swing.JLabel();
        cbo_Sdoctor2 = new javax.swing.JComboBox<>();
        btn_Ssave = new javax.swing.JButton();
        lbl_Stitlename1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnl_Sbackground2 = new javax.swing.JPanel();
        lbl_Stitle2 = new javax.swing.JLabel();
        pnl_Image1 = new javax.swing.JPanel();
        lbl_Simage2 = new javax.swing.JLabel();
        btn_Supload2 = new javax.swing.JButton();
        lbl_Simage3 = new javax.swing.JLabel();
        pnl_Sdescription2 = new javax.swing.JScrollPane();
        txt_Sdescription2 = new javax.swing.JTextArea();
        lbl_Sdescription2 = new javax.swing.JLabel();
        lbl_Sdetails1 = new javax.swing.JLabel();
        pnl_Sdetails2 = new javax.swing.JScrollPane();
        txt_Sdetails2 = new javax.swing.JTextArea();
        lbl_Sdoctor3 = new javax.swing.JLabel();
        cbo_Sdoctor3 = new javax.swing.JComboBox<>();
        lbl_Sdoctor4 = new javax.swing.JLabel();
        cbo_Sdoctor4 = new javax.swing.JComboBox<>();
        btn_Ssave1 = new javax.swing.JButton();
        lbl_Stitlename2 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        pnl_Sbackground3 = new javax.swing.JPanel();
        lbl_Stitle3 = new javax.swing.JLabel();
        pnl_Image2 = new javax.swing.JPanel();
        lbl_Simage4 = new javax.swing.JLabel();
        btn_Supload3 = new javax.swing.JButton();
        lbl_Simage5 = new javax.swing.JLabel();
        pnl_Sdescription3 = new javax.swing.JScrollPane();
        txt_Sdescription3 = new javax.swing.JTextArea();
        lbl_Sdescription3 = new javax.swing.JLabel();
        lbl_Sdetails2 = new javax.swing.JLabel();
        pnl_Sdetails3 = new javax.swing.JScrollPane();
        txt_Sdetails3 = new javax.swing.JTextArea();
        lbl_Sdoctor5 = new javax.swing.JLabel();
        cbo_Sdoctor5 = new javax.swing.JComboBox<>();
        lbl_Sdoctor6 = new javax.swing.JLabel();
        cbo_Sdoctor6 = new javax.swing.JComboBox<>();
        btn_Ssave2 = new javax.swing.JButton();
        lbl_Stitlename3 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        pnl_Sbackground4 = new javax.swing.JPanel();
        lbl_Stitle4 = new javax.swing.JLabel();
        pnl_Image3 = new javax.swing.JPanel();
        lbl_Simage6 = new javax.swing.JLabel();
        btn_Supload4 = new javax.swing.JButton();
        lbl_Simage7 = new javax.swing.JLabel();
        pnl_Sdescription4 = new javax.swing.JScrollPane();
        txt_Sdescription4 = new javax.swing.JTextArea();
        lbl_Sdescription4 = new javax.swing.JLabel();
        lbl_Sdetails3 = new javax.swing.JLabel();
        pnl_Sdetails4 = new javax.swing.JScrollPane();
        txt_Sdetails4 = new javax.swing.JTextArea();
        lbl_Sdoctor7 = new javax.swing.JLabel();
        cbo_Sdoctor7 = new javax.swing.JComboBox<>();
        lbl_Sdoctor8 = new javax.swing.JLabel();
        cbo_Sdoctor8 = new javax.swing.JComboBox<>();
        btn_Ssave3 = new javax.swing.JButton();
        lbl_Stitlename4 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        pnl_Sbackground5 = new javax.swing.JPanel();
        lbl_Stitle5 = new javax.swing.JLabel();
        pnl_Image4 = new javax.swing.JPanel();
        lbl_Simage8 = new javax.swing.JLabel();
        btn_Supload5 = new javax.swing.JButton();
        lbl_Simage9 = new javax.swing.JLabel();
        pnl_Sdescription5 = new javax.swing.JScrollPane();
        txt_Sdescription5 = new javax.swing.JTextArea();
        lbl_Sdescription5 = new javax.swing.JLabel();
        lbl_Sdetails4 = new javax.swing.JLabel();
        pnl_Sdetails5 = new javax.swing.JScrollPane();
        txt_Sdetails5 = new javax.swing.JTextArea();
        lbl_Sdoctor9 = new javax.swing.JLabel();
        cbo_Sdoctor9 = new javax.swing.JComboBox<>();
        lbl_Sdoctor10 = new javax.swing.JLabel();
        cbo_Sdoctor10 = new javax.swing.JComboBox<>();
        btn_Ssave4 = new javax.swing.JButton();
        lbl_Stitlename5 = new javax.swing.JLabel();
        pnl_Services1 = new javax.swing.JPanel();
        jTabbedPane3 = new javax.swing.JTabbedPane();
        jScrollPane6 = new javax.swing.JScrollPane();
        pnl_Sbackground6 = new javax.swing.JPanel();
        btn_Ssave5 = new javax.swing.JButton();
        pnl_VisitingHours = new javax.swing.JScrollPane();
        tbl_VisitingHours = new javax.swing.JTable();
        jScrollPane7 = new javax.swing.JScrollPane();
        pnl_Sbackground7 = new javax.swing.JPanel();
        pnl_Sdetails7 = new javax.swing.JScrollPane();
        txt_Sdetails7 = new javax.swing.JTextArea();
        lbl_Sdoctor13 = new javax.swing.JLabel();
        lbl_Sdoctor14 = new javax.swing.JLabel();
        btn_Ssave6 = new javax.swing.JButton();
        pnl_Sdetails11 = new javax.swing.JScrollPane();
        txt_Sdetails11 = new javax.swing.JTextArea();
        jScrollPane8 = new javax.swing.JScrollPane();
        pnl_Sbackground8 = new javax.swing.JPanel();
        pnl_Sdescription8 = new javax.swing.JScrollPane();
        txt_Sdescription8 = new javax.swing.JTextArea();
        lbl_Sdescription8 = new javax.swing.JLabel();
        cbo_Sdoctor15 = new javax.swing.JComboBox<>();
        btn_Ssave7 = new javax.swing.JButton();
        pnl_Image10 = new javax.swing.JPanel();
        lbl_Simage20 = new javax.swing.JLabel();
        btn_Supload11 = new javax.swing.JButton();
        lbl_Sdescription11 = new javax.swing.JLabel();
        lbl_Slogan1 = new javax.swing.JLabel();
        txt_Slogan1 = new javax.swing.JTextField();
        jScrollPane9 = new javax.swing.JScrollPane();
        pnl_Sbackground9 = new javax.swing.JPanel();
        btn_Ssave8 = new javax.swing.JButton();
        pnl_Sdescription11 = new javax.swing.JScrollPane();
        txt_Sdescription11 = new javax.swing.JTextArea();
        lbl_Sdescription12 = new javax.swing.JLabel();
        cbo_Sdoctor16 = new javax.swing.JComboBox<>();
        pnl_Image11 = new javax.swing.JPanel();
        lbl_Simage21 = new javax.swing.JLabel();
        btn_Supload12 = new javax.swing.JButton();
        lbl_Sdescription13 = new javax.swing.JLabel();
        lbl_Slogan2 = new javax.swing.JLabel();
        txt_Slogan2 = new javax.swing.JTextField();
        jScrollPane10 = new javax.swing.JScrollPane();
        pnl_Sbackground11 = new javax.swing.JPanel();
        btn_Ssave10 = new javax.swing.JButton();
        pnl_Sdescription12 = new javax.swing.JScrollPane();
        txt_Sdescription12 = new javax.swing.JTextArea();
        lbl_Sdescription14 = new javax.swing.JLabel();
        pnl_Sbackground10 = new javax.swing.JPanel();
        btn_saveAwards = new javax.swing.JButton();
        pnl_Adescription = new javax.swing.JScrollPane();
        txt_Adescription = new javax.swing.JTextArea();
        lbl_Adescription = new javax.swing.JLabel();
        cbo_awards = new javax.swing.JComboBox<>();
        pnl_Awards = new javax.swing.JPanel();
        lbl_AwardsPic = new javax.swing.JLabel();
        btn_UploadAwards = new javax.swing.JButton();
        lbl_Aimage = new javax.swing.JLabel();
        lbl_Atitle = new javax.swing.JLabel();
        txt_Atitle = new javax.swing.JTextField();
        pnl_Sbackground12 = new javax.swing.JPanel();
        btn_Ssave11 = new javax.swing.JButton();
        pnl_feedback = new javax.swing.JScrollPane();
        txt_feedback = new javax.swing.JTextArea();
        lbl_feedback = new javax.swing.JLabel();
        cbo_reviews = new javax.swing.JComboBox<>();
        lbl_patient = new javax.swing.JLabel();
        lbl_date = new javax.swing.JLabel();
        cbo_patient = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(248, 252, 255));

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        lbl_title.setText("Hospital Information Management");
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

        btn_HospitalInfo.setBackground(new java.awt.Color(107, 181, 255));
        btn_HospitalInfo.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btn_HospitalInfo.setForeground(new java.awt.Color(0, 58, 117));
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
        jTabbedPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTabbedPane1.setPreferredSize(new java.awt.Dimension(772, 526));

        pnl_GeneralSettings.setBorder(null);

        pnl_GeneralBackground.setBackground(new java.awt.Color(248, 252, 255));
        pnl_GeneralBackground.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_GeneralBackground.setPreferredSize(new java.awt.Dimension(750, 685));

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

        txt_HospitalName.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_HospitalName.putClientProperty("JTextField.showClearButton", true);
        txt_HospitalName.putClientProperty("JTextField.placeholderText", "Enter hospital name");
        txt_HospitalName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_HospitalName.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_HospitalName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_HospitalNameActionPerformed(evt);
            }
        });

        lbl_HospitalName.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_HospitalName.setText("Hospital Name:");

        lbl_Slogan.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Slogan.setText("Slogan:");

        txt_Slogan.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_Slogan.putClientProperty("JTextField.showClearButton", true);
        txt_Slogan.putClientProperty("JTextField.placeholderText", "Enter slogan");
        txt_Slogan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Slogan.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_Slogan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SloganActionPerformed(evt);
            }
        });

        lbl_ServicesDescription.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ServicesDescription.setText("Services & Doctor Description: ");

        lbl_InfoDescription.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_InfoDescription.setText("Visitor Information Description:");

        txt_SercicesDescription.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_SercicesDescription.putClientProperty("JTextField.showClearButton", true);
        txt_SercicesDescription.putClientProperty("JTextField.placeholderText", "Enter description");
        txt_SercicesDescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_SercicesDescription.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_SercicesDescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SercicesDescriptionActionPerformed(evt);
            }
        });

        txt_InfoDescription.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_InfoDescription.putClientProperty("JTextField.showClearButton", true);
        txt_InfoDescription.putClientProperty("JTextField.placeholderText", "Enter description");
        txt_InfoDescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_InfoDescription.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_InfoDescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_InfoDescriptionActionPerformed(evt);
            }
        });

        lbl_ProgramsDescription.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ProgramsDescription.setText("Health Programs Description: ");

        txt_ProgramsDescription.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_ProgramsDescription.putClientProperty("JTextField.showClearButton", true);
        txt_ProgramsDescription.putClientProperty("JTextField.placeholderText", "Enter description");
        txt_ProgramsDescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_ProgramsDescription.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_ProgramsDescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ProgramsDescriptionActionPerformed(evt);
            }
        });

        lbl_MainLine.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_MainLine.setText("Main Line:");

        txt_MainLine.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_MainLine.putClientProperty("JTextField.showClearButton", true);
        txt_MainLine.putClientProperty("JTextField.placeholderText", "Enter main line");
        txt_MainLine.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_MainLine.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_MainLine.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_MainLineActionPerformed(evt);
            }
        });

        lbl_WhatsApp.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_WhatsApp.setText("WhatsApp:");

        txtWhatsApp.putClientProperty("FlatLaf.style", "arc: 20;");
        txtWhatsApp.putClientProperty("JTextField.showClearButton", true);
        txtWhatsApp.putClientProperty("JTextField.placeholderText", "Enter whatsapp");
        txtWhatsApp.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtWhatsApp.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txtWhatsApp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtWhatsAppActionPerformed(evt);
            }
        });

        lbl_Ambualnce.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Ambualnce.setText("Ambulance Service:");

        txt_Ambulance.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_Ambulance.putClientProperty("JTextField.showClearButton", true);
        txt_Ambulance.putClientProperty("JTextField.placeholderText", "Enter ambulance");
        txt_Ambulance.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Ambulance.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_Ambulance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_AmbulanceActionPerformed(evt);
            }
        });

        lbl_Email.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Email.setText("Email:");

        txt_Email.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_Email.putClientProperty("JTextField.showClearButton", true);
        txt_Email.putClientProperty("JTextField.placeholderText", "Enter email");
        txt_Email.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Email.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_Email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_EmailActionPerformed(evt);
            }
        });

        lbl_Location.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Location.setText("Location:");

        txt_Location.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_Location.putClientProperty("JTextField.showClearButton", true);
        txt_Location.putClientProperty("JTextField.placeholderText", "Enter location");
        txt_Location.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Location.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_Location.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_LocationActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_GeneralBackgroundLayout = new javax.swing.GroupLayout(pnl_GeneralBackground);
        pnl_GeneralBackground.setLayout(pnl_GeneralBackgroundLayout);
        pnl_GeneralBackgroundLayout.setHorizontalGroup(
            pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_InfoDescription)
                    .addComponent(txt_ProgramsDescription, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_GeneralBackgroundLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                        .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_HospitalName)
                            .addComponent(lbl_Slogan)
                            .addComponent(lbl_MainLine)
                            .addComponent(lbl_WhatsApp)
                            .addComponent(lbl_Ambualnce)
                            .addComponent(lbl_Email)
                            .addComponent(lbl_Location))
                        .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(txt_Location))
                            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_Email))
                            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_Ambulance))
                            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtWhatsApp))
                            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_MainLine))
                            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_Slogan))
                            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_HospitalName))))
                    .addComponent(txt_SercicesDescription)
                    .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                        .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_ProgramsDescription)
                            .addComponent(lbl_InfoDescription)
                            .addComponent(lbl_ServicesDescription))
                        .addGap(0, 503, Short.MAX_VALUE)))
                .addGap(18, 18, 18))
        );
        pnl_GeneralBackgroundLayout.setVerticalGroup(
            pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_GeneralBackgroundLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_HospitalName)
                    .addComponent(txt_HospitalName, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Slogan)
                    .addComponent(txt_Slogan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_MainLine)
                    .addComponent(txt_MainLine, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_WhatsApp)
                    .addComponent(txtWhatsApp, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Ambualnce)
                    .addComponent(txt_Ambulance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Email)
                    .addComponent(txt_Email, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_GeneralBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Location)
                    .addComponent(txt_Location, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lbl_ServicesDescription)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_SercicesDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_InfoDescription)
                .addGap(12, 12, 12)
                .addComponent(txt_InfoDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_ProgramsDescription)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_ProgramsDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pnl_GeneralSettings.setViewportView(pnl_GeneralBackground);

        jTabbedPane1.addTab("General", pnl_GeneralSettings);

        pnl_Services.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Services.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_Services.setPreferredSize(new java.awt.Dimension(750, 685));

        jTabbedPane2.setBackground(new java.awt.Color(248, 252, 255));
        jTabbedPane2.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        jTabbedPane2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Sbackground1.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Sbackground1.setPreferredSize(new java.awt.Dimension(655, 750));

        lbl_Stitle1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Stitle1.setText("Title:");

        pnl_Image.setBackground(new java.awt.Color(223, 241, 255));
        pnl_Image.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Simage1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_Supload1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Supload1.setText("Change Image");
        btn_Supload1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Supload1.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_Supload1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Supload1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_ImageLayout = new javax.swing.GroupLayout(pnl_Image);
        pnl_Image.setLayout(pnl_ImageLayout);
        pnl_ImageLayout.setHorizontalGroup(
            pnl_ImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_ImageLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_ImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Supload1, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_Simage1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_ImageLayout.setVerticalGroup(
            pnl_ImageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_ImageLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Simage1, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_Supload1, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        lbl_Simage.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Simage.setText("Image:");

        pnl_Sdescription1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdescription1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdescription1.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdescription1.setColumns(20);
        txt_Sdescription1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdescription1.setLineWrap(true);
        txt_Sdescription1.setRows(5);
        txt_Sdescription1.setWrapStyleWord(true);
        pnl_Sdescription1.setViewportView(txt_Sdescription1);

        lbl_Sdescription1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdescription1.setText("Description:");

        lbl_Sdetails.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdetails.setText("Details:");

        pnl_Sdetails1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdetails1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdetails1.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdetails1.setColumns(20);
        txt_Sdetails1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdetails1.setLineWrap(true);
        txt_Sdetails1.setRows(5);
        txt_Sdetails1.setWrapStyleWord(true);
        pnl_Sdetails1.setViewportView(txt_Sdetails1);

        lbl_Sdoctor1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor1.setText("Sample Doctor 1:");

        cbo_Sdoctor1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor1.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor1ActionPerformed(evt);
            }
        });

        lbl_Sdoctor2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor2.setText("Sample Doctor 2:");

        cbo_Sdoctor2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor2.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor2ActionPerformed(evt);
            }
        });

        btn_Ssave.setBackground(new java.awt.Color(64, 157, 255));
        btn_Ssave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Ssave.setForeground(new java.awt.Color(255, 255, 255));
        btn_Ssave.setText("SAVE");
        btn_Ssave.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Ssave.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_Ssave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SsaveActionPerformed(evt);
            }
        });

        lbl_Stitlename1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Stitlename1.setText("Cardiology");

        javax.swing.GroupLayout pnl_Sbackground1Layout = new javax.swing.GroupLayout(pnl_Sbackground1);
        pnl_Sbackground1.setLayout(pnl_Sbackground1Layout);
        pnl_Sbackground1Layout.setHorizontalGroup(
            pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_Sdescription1)
                                    .addComponent(lbl_Sdetails))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnl_Sdescription1, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
                                    .addComponent(pnl_Sdetails1)))
                            .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                                        .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_Simage)
                                            .addComponent(lbl_Stitle1))
                                        .addGap(47, 47, 47)
                                        .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(pnl_Image, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lbl_Stitlename1))))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Ssave, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnl_Sbackground1Layout.setVerticalGroup(
            pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Stitle1)
                    .addComponent(lbl_Stitlename1))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Simage)
                    .addComponent(pnl_Image, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdescription1)
                    .addComponent(pnl_Sdescription1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdetails)
                    .addComponent(pnl_Sdetails1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor1)
                    .addComponent(cbo_Sdoctor1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor2)
                    .addComponent(cbo_Sdoctor2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btn_Ssave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(pnl_Sbackground1);

        jTabbedPane2.addTab("Cardiology", jScrollPane1);

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Sbackground2.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Sbackground2.setPreferredSize(new java.awt.Dimension(655, 750));

        lbl_Stitle2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Stitle2.setText("Title:");

        pnl_Image1.setBackground(new java.awt.Color(223, 241, 255));
        pnl_Image1.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Simage2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_Supload2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Supload2.setText("Change Image");
        btn_Supload2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Supload2.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_Supload2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Supload2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_Image1Layout = new javax.swing.GroupLayout(pnl_Image1);
        pnl_Image1.setLayout(pnl_Image1Layout);
        pnl_Image1Layout.setHorizontalGroup(
            pnl_Image1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Image1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Supload2, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_Simage2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_Image1Layout.setVerticalGroup(
            pnl_Image1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Simage2, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_Supload2, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        lbl_Simage3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Simage3.setText("Image:");

        pnl_Sdescription2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdescription2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdescription2.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdescription2.setColumns(20);
        txt_Sdescription2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdescription2.setLineWrap(true);
        txt_Sdescription2.setRows(5);
        txt_Sdescription2.setWrapStyleWord(true);
        pnl_Sdescription2.setViewportView(txt_Sdescription2);

        lbl_Sdescription2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdescription2.setText("Description:");

        lbl_Sdetails1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdetails1.setText("Details:");

        pnl_Sdetails2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdetails2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdetails2.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdetails2.setColumns(20);
        txt_Sdetails2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdetails2.setLineWrap(true);
        txt_Sdetails2.setRows(5);
        txt_Sdetails2.setWrapStyleWord(true);
        pnl_Sdetails2.setViewportView(txt_Sdetails2);

        lbl_Sdoctor3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor3.setText("Sample Doctor 1:");

        cbo_Sdoctor3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor3.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor3ActionPerformed(evt);
            }
        });

        lbl_Sdoctor4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor4.setText("Sample Doctor 2:");

        cbo_Sdoctor4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor4.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor4ActionPerformed(evt);
            }
        });

        btn_Ssave1.setBackground(new java.awt.Color(64, 157, 255));
        btn_Ssave1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Ssave1.setForeground(new java.awt.Color(255, 255, 255));
        btn_Ssave1.setText("SAVE");
        btn_Ssave1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Ssave1.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_Ssave1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Ssave1ActionPerformed(evt);
            }
        });

        lbl_Stitlename2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Stitlename2.setText("Neurology");

        javax.swing.GroupLayout pnl_Sbackground2Layout = new javax.swing.GroupLayout(pnl_Sbackground2);
        pnl_Sbackground2.setLayout(pnl_Sbackground2Layout);
        pnl_Sbackground2Layout.setHorizontalGroup(
            pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_Sdescription2)
                                    .addComponent(lbl_Sdetails1))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnl_Sdescription2, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
                                    .addComponent(pnl_Sdetails2)))
                            .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor4, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor3, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                                        .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_Simage3)
                                            .addComponent(lbl_Stitle2))
                                        .addGap(47, 47, 47)
                                        .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(pnl_Image1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lbl_Stitlename2))))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Ssave1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnl_Sbackground2Layout.setVerticalGroup(
            pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Stitle2)
                    .addComponent(lbl_Stitlename2))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Simage3)
                    .addComponent(pnl_Image1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdescription2)
                    .addComponent(pnl_Sdescription2, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdetails1)
                    .addComponent(pnl_Sdetails2, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor3)
                    .addComponent(cbo_Sdoctor3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor4)
                    .addComponent(cbo_Sdoctor4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btn_Ssave1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jScrollPane2.setViewportView(pnl_Sbackground2);

        jTabbedPane2.addTab("Neurology", jScrollPane2);

        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane3.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Sbackground3.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Sbackground3.setPreferredSize(new java.awt.Dimension(655, 750));

        lbl_Stitle3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Stitle3.setText("Title:");

        pnl_Image2.setBackground(new java.awt.Color(223, 241, 255));
        pnl_Image2.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Simage4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_Supload3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Supload3.setText("Change Image");
        btn_Supload3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Supload3.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_Supload3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Supload3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_Image2Layout = new javax.swing.GroupLayout(pnl_Image2);
        pnl_Image2.setLayout(pnl_Image2Layout);
        pnl_Image2Layout.setHorizontalGroup(
            pnl_Image2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Image2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Supload3, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_Simage4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_Image2Layout.setVerticalGroup(
            pnl_Image2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Simage4, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_Supload3, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        lbl_Simage5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Simage5.setText("Image:");

        pnl_Sdescription3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdescription3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdescription3.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdescription3.setColumns(20);
        txt_Sdescription3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdescription3.setLineWrap(true);
        txt_Sdescription3.setRows(5);
        txt_Sdescription3.setWrapStyleWord(true);
        pnl_Sdescription3.setViewportView(txt_Sdescription3);

        lbl_Sdescription3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdescription3.setText("Description:");

        lbl_Sdetails2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdetails2.setText("Details:");

        pnl_Sdetails3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdetails3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdetails3.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdetails3.setColumns(20);
        txt_Sdetails3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdetails3.setLineWrap(true);
        txt_Sdetails3.setRows(5);
        txt_Sdetails3.setWrapStyleWord(true);
        pnl_Sdetails3.setViewportView(txt_Sdetails3);

        lbl_Sdoctor5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor5.setText("Sample Doctor 1:");

        cbo_Sdoctor5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor5.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor5ActionPerformed(evt);
            }
        });

        lbl_Sdoctor6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor6.setText("Sample Doctor 2:");

        cbo_Sdoctor6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor6.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor6ActionPerformed(evt);
            }
        });

        btn_Ssave2.setBackground(new java.awt.Color(64, 157, 255));
        btn_Ssave2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Ssave2.setForeground(new java.awt.Color(255, 255, 255));
        btn_Ssave2.setText("SAVE");
        btn_Ssave2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Ssave2.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_Ssave2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Ssave2ActionPerformed(evt);
            }
        });

        lbl_Stitlename3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Stitlename3.setText("Orthopedics");

        javax.swing.GroupLayout pnl_Sbackground3Layout = new javax.swing.GroupLayout(pnl_Sbackground3);
        pnl_Sbackground3.setLayout(pnl_Sbackground3Layout);
        pnl_Sbackground3Layout.setHorizontalGroup(
            pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_Sdescription3)
                                    .addComponent(lbl_Sdetails2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnl_Sdescription3, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
                                    .addComponent(pnl_Sdetails3)))
                            .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor6)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor6, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor5)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor5, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                                        .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_Simage5)
                                            .addComponent(lbl_Stitle3))
                                        .addGap(47, 47, 47)
                                        .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(pnl_Image2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lbl_Stitlename3))))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground3Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Ssave2, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnl_Sbackground3Layout.setVerticalGroup(
            pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Stitle3)
                    .addComponent(lbl_Stitlename3))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Simage5)
                    .addComponent(pnl_Image2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdescription3)
                    .addComponent(pnl_Sdescription3, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdetails2)
                    .addComponent(pnl_Sdetails3, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor5)
                    .addComponent(cbo_Sdoctor5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor6)
                    .addComponent(cbo_Sdoctor6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btn_Ssave2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jScrollPane3.setViewportView(pnl_Sbackground3);

        jTabbedPane2.addTab("Orthopedics", jScrollPane3);

        jScrollPane4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane4.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Sbackground4.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Sbackground4.setPreferredSize(new java.awt.Dimension(655, 750));

        lbl_Stitle4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Stitle4.setText("Title:");

        pnl_Image3.setBackground(new java.awt.Color(223, 241, 255));
        pnl_Image3.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Simage6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_Supload4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Supload4.setText("Change Image");
        btn_Supload4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Supload4.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_Supload4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Supload4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_Image3Layout = new javax.swing.GroupLayout(pnl_Image3);
        pnl_Image3.setLayout(pnl_Image3Layout);
        pnl_Image3Layout.setHorizontalGroup(
            pnl_Image3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Image3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Supload4, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_Simage6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_Image3Layout.setVerticalGroup(
            pnl_Image3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Simage6, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_Supload4, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        lbl_Simage7.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Simage7.setText("Image:");

        pnl_Sdescription4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdescription4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdescription4.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdescription4.setColumns(20);
        txt_Sdescription4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdescription4.setLineWrap(true);
        txt_Sdescription4.setRows(5);
        txt_Sdescription4.setWrapStyleWord(true);
        pnl_Sdescription4.setViewportView(txt_Sdescription4);

        lbl_Sdescription4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdescription4.setText("Description:");

        lbl_Sdetails3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdetails3.setText("Details:");

        pnl_Sdetails4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdetails4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdetails4.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdetails4.setColumns(20);
        txt_Sdetails4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdetails4.setLineWrap(true);
        txt_Sdetails4.setRows(5);
        txt_Sdetails4.setWrapStyleWord(true);
        pnl_Sdetails4.setViewportView(txt_Sdetails4);

        lbl_Sdoctor7.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor7.setText("Sample Doctor 1:");

        cbo_Sdoctor7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor7.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor7ActionPerformed(evt);
            }
        });

        lbl_Sdoctor8.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor8.setText("Sample Doctor 2:");

        cbo_Sdoctor8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor8.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor8ActionPerformed(evt);
            }
        });

        btn_Ssave3.setBackground(new java.awt.Color(64, 157, 255));
        btn_Ssave3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Ssave3.setForeground(new java.awt.Color(255, 255, 255));
        btn_Ssave3.setText("SAVE");
        btn_Ssave3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Ssave3.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_Ssave3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Ssave3ActionPerformed(evt);
            }
        });

        lbl_Stitlename4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Stitlename4.setText("Pediatrics");

        javax.swing.GroupLayout pnl_Sbackground4Layout = new javax.swing.GroupLayout(pnl_Sbackground4);
        pnl_Sbackground4.setLayout(pnl_Sbackground4Layout);
        pnl_Sbackground4Layout.setHorizontalGroup(
            pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_Sdescription4)
                                    .addComponent(lbl_Sdetails3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnl_Sdescription4, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
                                    .addComponent(pnl_Sdetails4)))
                            .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor8, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor7)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor7, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                                        .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_Simage7)
                                            .addComponent(lbl_Stitle4))
                                        .addGap(47, 47, 47)
                                        .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(pnl_Image3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lbl_Stitlename4))))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground4Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Ssave3, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnl_Sbackground4Layout.setVerticalGroup(
            pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground4Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Stitle4)
                    .addComponent(lbl_Stitlename4))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Simage7)
                    .addComponent(pnl_Image3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdescription4)
                    .addComponent(pnl_Sdescription4, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdetails3)
                    .addComponent(pnl_Sdetails4, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor7)
                    .addComponent(cbo_Sdoctor7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor8)
                    .addComponent(cbo_Sdoctor8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btn_Ssave3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jScrollPane4.setViewportView(pnl_Sbackground4);

        jTabbedPane2.addTab("Pediatrics", jScrollPane4);

        jScrollPane5.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane5.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane5.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Sbackground5.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Sbackground5.setPreferredSize(new java.awt.Dimension(655, 750));

        lbl_Stitle5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Stitle5.setText("Title:");

        pnl_Image4.setBackground(new java.awt.Color(223, 241, 255));
        pnl_Image4.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_Simage8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_Supload5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Supload5.setText("Change Image");
        btn_Supload5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Supload5.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_Supload5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Supload5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_Image4Layout = new javax.swing.GroupLayout(pnl_Image4);
        pnl_Image4.setLayout(pnl_Image4Layout);
        pnl_Image4Layout.setHorizontalGroup(
            pnl_Image4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Image4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Supload5, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_Simage8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_Image4Layout.setVerticalGroup(
            pnl_Image4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Image4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_Simage8, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_Supload5, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        lbl_Simage9.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Simage9.setText("Image:");

        pnl_Sdescription5.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdescription5.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdescription5.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdescription5.setColumns(20);
        txt_Sdescription5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdescription5.setLineWrap(true);
        txt_Sdescription5.setRows(5);
        txt_Sdescription5.setWrapStyleWord(true);
        pnl_Sdescription5.setViewportView(txt_Sdescription5);

        lbl_Sdescription5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdescription5.setText("Description:");

        lbl_Sdetails4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdetails4.setText("Details:");

        pnl_Sdetails5.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Sdetails5.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Sdetails5.putClientProperty("FlatLaf.style", "arc: 15;");

        txt_Sdetails5.setColumns(20);
        txt_Sdetails5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_Sdetails5.setLineWrap(true);
        txt_Sdetails5.setRows(5);
        txt_Sdetails5.setWrapStyleWord(true);
        pnl_Sdetails5.setViewportView(txt_Sdetails5);

        lbl_Sdoctor9.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor9.setText("Sample Doctor 1:");

        cbo_Sdoctor9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor9.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor9ActionPerformed(evt);
            }
        });

        lbl_Sdoctor10.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_Sdoctor10.setText("Sample Doctor 2:");

        cbo_Sdoctor10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_Sdoctor10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_Sdoctor10.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_Sdoctor10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_Sdoctor10ActionPerformed(evt);
            }
        });

        btn_Ssave4.setBackground(new java.awt.Color(64, 157, 255));
        btn_Ssave4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Ssave4.setForeground(new java.awt.Color(255, 255, 255));
        btn_Ssave4.setText("SAVE");
        btn_Ssave4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Ssave4.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_Ssave4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Ssave4ActionPerformed(evt);
            }
        });

        lbl_Stitlename5.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Stitlename5.setText("Surgery");

        javax.swing.GroupLayout pnl_Sbackground5Layout = new javax.swing.GroupLayout(pnl_Sbackground5);
        pnl_Sbackground5.setLayout(pnl_Sbackground5Layout);
        pnl_Sbackground5Layout.setHorizontalGroup(
            pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_Sdescription5)
                                    .addComponent(lbl_Sdetails4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnl_Sdescription5, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
                                    .addComponent(pnl_Sdetails5)))
                            .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor10)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor10, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                                        .addComponent(lbl_Sdoctor9)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_Sdoctor9, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                                        .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_Simage9)
                                            .addComponent(lbl_Stitle5))
                                        .addGap(47, 47, 47)
                                        .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(pnl_Image4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lbl_Stitlename5))))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground5Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_Ssave4, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnl_Sbackground5Layout.setVerticalGroup(
            pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Sbackground5Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Stitle5)
                    .addComponent(lbl_Stitlename5))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Simage9)
                    .addComponent(pnl_Image4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdescription5)
                    .addComponent(pnl_Sdescription5, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Sdetails4)
                    .addComponent(pnl_Sdetails5, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor9)
                    .addComponent(cbo_Sdoctor9, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnl_Sbackground5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_Sdoctor10)
                    .addComponent(cbo_Sdoctor10, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btn_Ssave4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jScrollPane5.setViewportView(pnl_Sbackground5);

        jTabbedPane2.addTab("Surgery", jScrollPane5);

        javax.swing.GroupLayout pnl_ServicesLayout = new javax.swing.GroupLayout(pnl_Services);
        pnl_Services.setLayout(pnl_ServicesLayout);
        pnl_ServicesLayout.setHorizontalGroup(
            pnl_ServicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 789, Short.MAX_VALUE)
        );
        pnl_ServicesLayout.setVerticalGroup(
            pnl_ServicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_ServicesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Services", pnl_Services);

        pnl_Services1.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Services1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_Services1.setPreferredSize(new java.awt.Dimension(750, 685));

        jTabbedPane3.setBackground(new java.awt.Color(248, 252, 255));
        jTabbedPane3.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        jTabbedPane3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jScrollPane6.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane6.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        jScrollPane6.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Sbackground6.setBackground(new java.awt.Color(248, 252, 255));
        pnl_Sbackground6.setPreferredSize(new java.awt.Dimension(630, 460));

        btn_Ssave5.setBackground(new java.awt.Color(64, 157, 255));
        btn_Ssave5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Ssave5.setForeground(new java.awt.Color(255, 255, 255));
        btn_Ssave5.setText("SAVE");
        btn_Ssave5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Ssave5.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_Ssave5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Ssave5ActionPerformed(evt);
            }
        });

        pnl_VisitingHours.setBackground(new java.awt.Color(224, 240, 253));
        pnl_VisitingHours.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        pnl_VisitingHours.setToolTipText("");
        pnl_VisitingHours.setOpaque(false);
        pnl_VisitingHours.putClientProperty("FlatLaf.style", "arc: 30;");

        tbl_VisitingHours.setAutoCreateRowSorter(true);
        tbl_VisitingHours.setBackground(new java.awt.Color(248, 252, 255));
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
    tbl_VisitingHours.setOpaque(false);
    tbl_VisitingHours.setRowSelectionAllowed(false);
    tbl_VisitingHours.setShowGrid(true);
    tbl_VisitingHours.putClientProperty("FlatLaf.style", "selectionArc: 8;");
    tbl_VisitingHours.setRowHeight(30);
    tbl_VisitingHours.getTableHeader().setPreferredSize(new java.awt.Dimension(
        tbl_VisitingHours.getTableHeader().getPreferredSize().width, 35
    ));
    tbl_VisitingHours.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
    tbl_VisitingHours.getTableHeader().setBackground(new java.awt.Color(240, 240, 240)); // 浅灰
    pnl_VisitingHours.setViewportView(tbl_VisitingHours);

    javax.swing.GroupLayout pnl_Sbackground6Layout = new javax.swing.GroupLayout(pnl_Sbackground6);
    pnl_Sbackground6.setLayout(pnl_Sbackground6Layout);
    pnl_Sbackground6Layout.setHorizontalGroup(
        pnl_Sbackground6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground6Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_Sbackground6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnl_VisitingHours, javax.swing.GroupLayout.DEFAULT_SIZE, 673, Short.MAX_VALUE)
                .addGroup(pnl_Sbackground6Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btn_Ssave5, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))))
    );
    pnl_Sbackground6Layout.setVerticalGroup(
        pnl_Sbackground6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground6Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(pnl_VisitingHours, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(btn_Ssave5, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
    );

    jScrollPane6.setViewportView(pnl_Sbackground6);

    jTabbedPane3.addTab("Visiting Hours", jScrollPane6);

    jScrollPane7.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    jScrollPane7.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    jScrollPane7.putClientProperty("FlatLaf.style", "arc: 30;");

    pnl_Sbackground7.setBackground(new java.awt.Color(248, 252, 255));
    pnl_Sbackground7.setPreferredSize(new java.awt.Dimension(655, 580));

    pnl_Sdetails7.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_Sdetails7.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_Sdetails7.putClientProperty("FlatLaf.style", "arc: 20;");

    txt_Sdetails7.setColumns(20);
    txt_Sdetails7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Sdetails7.setLineWrap(true);
    txt_Sdetails7.setRows(5);
    txt_Sdetails7.setWrapStyleWord(true);
    pnl_Sdetails7.setViewportView(txt_Sdetails7);

    lbl_Sdoctor13.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Sdoctor13.setText("Allowances:");

    lbl_Sdoctor14.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Sdoctor14.setText("Restrictions:");

    btn_Ssave6.setBackground(new java.awt.Color(64, 157, 255));
    btn_Ssave6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_Ssave6.setForeground(new java.awt.Color(255, 255, 255));
    btn_Ssave6.setText("SAVE");
    btn_Ssave6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Ssave6.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_Ssave6.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_Ssave6ActionPerformed(evt);
        }
    });

    pnl_Sdetails11.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_Sdetails11.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_Sdetails11.putClientProperty("FlatLaf.style", "arc: 20;");

    txt_Sdetails11.setColumns(20);
    txt_Sdetails11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Sdetails11.setLineWrap(true);
    txt_Sdetails11.setRows(5);
    txt_Sdetails11.setWrapStyleWord(true);
    pnl_Sdetails11.setViewportView(txt_Sdetails11);

    javax.swing.GroupLayout pnl_Sbackground7Layout = new javax.swing.GroupLayout(pnl_Sbackground7);
    pnl_Sbackground7.setLayout(pnl_Sbackground7Layout);
    pnl_Sbackground7Layout.setHorizontalGroup(
        pnl_Sbackground7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground7Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_Sbackground7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground7Layout.createSequentialGroup()
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 512, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Ssave6, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(pnl_Sbackground7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnl_Sdetails11, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pnl_Sdetails7)
                    .addGroup(pnl_Sbackground7Layout.createSequentialGroup()
                        .addGroup(pnl_Sbackground7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Sdoctor14)
                            .addComponent(lbl_Sdoctor13))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGap(20, 20, 20))
    );
    pnl_Sbackground7Layout.setVerticalGroup(
        pnl_Sbackground7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground7Layout.createSequentialGroup()
            .addGap(14, 14, 14)
            .addComponent(lbl_Sdoctor13)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_Sdetails7, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(lbl_Sdoctor14)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_Sdetails11, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(btn_Ssave6, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(34, Short.MAX_VALUE))
    );

    jScrollPane7.setViewportView(pnl_Sbackground7);

    jTabbedPane3.addTab("Guidelines", jScrollPane7);

    jScrollPane8.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    jScrollPane8.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    jScrollPane8.putClientProperty("FlatLaf.style", "arc: 30;");

    pnl_Sbackground8.setBackground(new java.awt.Color(248, 252, 255));
    pnl_Sbackground8.setPreferredSize(new java.awt.Dimension(650, 540));

    pnl_Sdescription8.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_Sdescription8.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_Sdescription8.putClientProperty("FlatLaf.style", "arc: 20;");

    txt_Sdescription8.setColumns(20);
    txt_Sdescription8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Sdescription8.setLineWrap(true);
    txt_Sdescription8.setRows(5);
    txt_Sdescription8.setWrapStyleWord(true);
    pnl_Sdescription8.setViewportView(txt_Sdescription8);

    lbl_Sdescription8.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Sdescription8.setText("Description:");

    cbo_Sdoctor15.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    cbo_Sdoctor15.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Safety Measures 1", "Safety Measures 2", "Safety Measures 3" }));
    cbo_Sdoctor15.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    cbo_Sdoctor15.putClientProperty("FlatLaf.style", "arc: 20;");
    cbo_Sdoctor15.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            cbo_Sdoctor15ActionPerformed(evt);
        }
    });

    btn_Ssave7.setBackground(new java.awt.Color(64, 157, 255));
    btn_Ssave7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_Ssave7.setForeground(new java.awt.Color(255, 255, 255));
    btn_Ssave7.setText("SAVE");
    btn_Ssave7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Ssave7.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_Ssave7.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_Ssave7ActionPerformed(evt);
        }
    });

    pnl_Image10.setBackground(new java.awt.Color(223, 241, 255));
    pnl_Image10.putClientProperty("FlatLaf.style", "arc: 30;");

    lbl_Simage20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    btn_Supload11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_Supload11.setText("Change Image");
    btn_Supload11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Supload4.putClientProperty("FlatLaf.style", "arc: 20;");
    btn_Supload11.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_Supload11ActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_Image10Layout = new javax.swing.GroupLayout(pnl_Image10);
    pnl_Image10.setLayout(pnl_Image10Layout);
    pnl_Image10Layout.setHorizontalGroup(
        pnl_Image10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Image10Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_Image10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(btn_Supload11, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                .addComponent(lbl_Simage20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    pnl_Image10Layout.setVerticalGroup(
        pnl_Image10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Image10Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_Simage20, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(btn_Supload11, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addContainerGap())
    );

    lbl_Sdescription11.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Sdescription11.setText("Image:");

    lbl_Slogan1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Slogan1.setText("Title:");

    txt_Slogan1.putClientProperty("FlatLaf.style", "arc: 20;");
    txt_Slogan1.putClientProperty("JTextField.showClearButton", true);
    txt_Slogan1.putClientProperty("JTextField.placeholderText", "Enter title");
    txt_Slogan1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Slogan1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
    txt_Slogan1.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            txt_Slogan1ActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_Sbackground8Layout = new javax.swing.GroupLayout(pnl_Sbackground8);
    pnl_Sbackground8.setLayout(pnl_Sbackground8Layout);
    pnl_Sbackground8Layout.setHorizontalGroup(
        pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground8Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(cbo_Sdoctor15, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btn_Ssave7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground8Layout.createSequentialGroup()
                    .addGroup(pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbl_Sdescription8)
                        .addComponent(lbl_Slogan1)
                        .addComponent(lbl_Sdescription11))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(pnl_Sbackground8Layout.createSequentialGroup()
                            .addGroup(pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(pnl_Image10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txt_Slogan1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(245, 275, Short.MAX_VALUE))
                        .addComponent(pnl_Sdescription8))))
            .addGap(20, 20, 20))
    );
    pnl_Sbackground8Layout.setVerticalGroup(
        pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground8Layout.createSequentialGroup()
            .addGap(19, 19, 19)
            .addComponent(cbo_Sdoctor15, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_Sdescription11)
                .addComponent(pnl_Image10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_Slogan1)
                .addComponent(txt_Slogan1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_Sdescription8)
                .addComponent(pnl_Sdescription8, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addComponent(btn_Ssave7, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    jScrollPane8.setViewportView(pnl_Sbackground8);

    jTabbedPane3.addTab("Precautions", jScrollPane8);

    jScrollPane9.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    jScrollPane9.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    jScrollPane9.putClientProperty("FlatLaf.style", "arc: 30;");

    pnl_Sbackground9.setBackground(new java.awt.Color(248, 252, 255));
    pnl_Sbackground9.setPreferredSize(new java.awt.Dimension(650, 540));

    btn_Ssave8.setBackground(new java.awt.Color(64, 157, 255));
    btn_Ssave8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_Ssave8.setForeground(new java.awt.Color(255, 255, 255));
    btn_Ssave8.setText("SAVE");
    btn_Ssave8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Ssave8.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_Ssave8.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_Ssave8ActionPerformed(evt);
        }
    });

    pnl_Sdescription11.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_Sdescription11.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_Sdescription11.putClientProperty("FlatLaf.style", "arc: 20;");

    txt_Sdescription11.setColumns(20);
    txt_Sdescription11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Sdescription11.setLineWrap(true);
    txt_Sdescription11.setRows(5);
    txt_Sdescription11.setWrapStyleWord(true);
    pnl_Sdescription11.setViewportView(txt_Sdescription11);

    lbl_Sdescription12.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Sdescription12.setText("Description:");

    cbo_Sdoctor16.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    cbo_Sdoctor16.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Visitor Amenities 1", "Visitor Amenities 2", "Visitor Amenities 3", "Visitor Amenities 4" }));
    cbo_Sdoctor16.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    cbo_Sdoctor16.putClientProperty("FlatLaf.style", "arc: 20;");
    cbo_Sdoctor16.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            cbo_Sdoctor16ActionPerformed(evt);
        }
    });

    pnl_Image11.setBackground(new java.awt.Color(223, 241, 255));
    pnl_Image11.putClientProperty("FlatLaf.style", "arc: 30;");

    lbl_Simage21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    btn_Supload12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_Supload12.setText("Change Image");
    btn_Supload12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Supload12.putClientProperty("FlatLaf.style", "arc: 20;");
    btn_Supload12.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_Supload12ActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_Image11Layout = new javax.swing.GroupLayout(pnl_Image11);
    pnl_Image11.setLayout(pnl_Image11Layout);
    pnl_Image11Layout.setHorizontalGroup(
        pnl_Image11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Image11Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_Image11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(btn_Supload12, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                .addComponent(lbl_Simage21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    pnl_Image11Layout.setVerticalGroup(
        pnl_Image11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Image11Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_Simage21, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(btn_Supload12, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addContainerGap())
    );

    lbl_Sdescription13.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Sdescription13.setText("Image:");

    lbl_Slogan2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Slogan2.setText("Title:");

    txt_Slogan2.putClientProperty("FlatLaf.style", "arc: 20;");
    txt_Slogan2.putClientProperty("JTextField.showClearButton", true);
    txt_Slogan2.putClientProperty("JTextField.placeholderText", "Enter title");
    txt_Slogan2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Slogan2.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
    txt_Slogan2.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            txt_Slogan2ActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_Sbackground9Layout = new javax.swing.GroupLayout(pnl_Sbackground9);
    pnl_Sbackground9.setLayout(pnl_Sbackground9Layout);
    pnl_Sbackground9Layout.setHorizontalGroup(
        pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground9Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(cbo_Sdoctor16, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_Ssave8, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnl_Sbackground9Layout.createSequentialGroup()
                        .addGroup(pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Sdescription12)
                            .addComponent(lbl_Slogan2)
                            .addComponent(lbl_Sdescription13))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_Image11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_Slogan2, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnl_Sdescription11, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE)))))
            .addContainerGap(37, Short.MAX_VALUE))
    );
    pnl_Sbackground9Layout.setVerticalGroup(
        pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground9Layout.createSequentialGroup()
            .addGap(19, 19, 19)
            .addComponent(cbo_Sdoctor16, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_Sdescription13)
                .addComponent(pnl_Image11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_Slogan2)
                .addComponent(txt_Slogan2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_Sdescription12)
                .addComponent(pnl_Sdescription11, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addComponent(btn_Ssave8, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(13, Short.MAX_VALUE))
    );

    jScrollPane9.setViewportView(pnl_Sbackground9);

    jTabbedPane3.addTab("Amenities", jScrollPane9);

    jScrollPane10.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    jScrollPane10.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    jScrollPane10.putClientProperty("FlatLaf.style", "arc: 30;");

    pnl_Sbackground11.setBackground(new java.awt.Color(248, 252, 255));
    pnl_Sbackground11.setPreferredSize(new java.awt.Dimension(630, 460));

    btn_Ssave10.setBackground(new java.awt.Color(64, 157, 255));
    btn_Ssave10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_Ssave10.setForeground(new java.awt.Color(255, 255, 255));
    btn_Ssave10.setText("SAVE");
    btn_Ssave10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Ssave10.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_Ssave10.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_Ssave10ActionPerformed(evt);
        }
    });

    pnl_Sdescription12.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_Sdescription12.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_Sdescription12.putClientProperty("FlatLaf.style", "arc: 30;");

    txt_Sdescription12.setColumns(20);
    txt_Sdescription12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Sdescription12.setLineWrap(true);
    txt_Sdescription12.setRows(5);
    txt_Sdescription12.setWrapStyleWord(true);
    pnl_Sdescription12.setViewportView(txt_Sdescription12);

    lbl_Sdescription14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
    lbl_Sdescription14.setText("Frequently Asked Question");

    javax.swing.GroupLayout pnl_Sbackground11Layout = new javax.swing.GroupLayout(pnl_Sbackground11);
    pnl_Sbackground11.setLayout(pnl_Sbackground11Layout);
    pnl_Sbackground11Layout.setHorizontalGroup(
        pnl_Sbackground11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground11Layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_Sbackground11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnl_Sdescription12, javax.swing.GroupLayout.DEFAULT_SIZE, 663, Short.MAX_VALUE)
                .addGroup(pnl_Sbackground11Layout.createSequentialGroup()
                    .addComponent(lbl_Sdescription14)
                    .addGap(0, 0, Short.MAX_VALUE))
                .addGroup(pnl_Sbackground11Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btn_Ssave10, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))))
    );
    pnl_Sbackground11Layout.setVerticalGroup(
        pnl_Sbackground11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground11Layout.createSequentialGroup()
            .addGap(12, 12, 12)
            .addComponent(lbl_Sdescription14)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(pnl_Sdescription12, javax.swing.GroupLayout.PREFERRED_SIZE, 362, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(btn_Ssave10, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
    );

    jScrollPane10.setViewportView(pnl_Sbackground11);

    jTabbedPane3.addTab("FAQ", jScrollPane10);

    javax.swing.GroupLayout pnl_Services1Layout = new javax.swing.GroupLayout(pnl_Services1);
    pnl_Services1.setLayout(pnl_Services1Layout);
    pnl_Services1Layout.setHorizontalGroup(
        pnl_Services1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jTabbedPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 789, Short.MAX_VALUE)
    );
    pnl_Services1Layout.setVerticalGroup(
        pnl_Services1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Services1Layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(jTabbedPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE))
    );

    jTabbedPane1.addTab("Visitor Info", pnl_Services1);

    pnl_Sbackground10.setBackground(new java.awt.Color(248, 252, 255));
    pnl_Sbackground10.setPreferredSize(new java.awt.Dimension(650, 540));

    btn_saveAwards.setBackground(new java.awt.Color(64, 157, 255));
    btn_saveAwards.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_saveAwards.setForeground(new java.awt.Color(255, 255, 255));
    btn_saveAwards.setText("SAVE");
    btn_saveAwards.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_saveAwards.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_saveAwards.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_saveAwardsActionPerformed(evt);
        }
    });

    pnl_Adescription.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_Adescription.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_Adescription.putClientProperty("FlatLaf.style", "arc: 20;");

    txt_Adescription.setColumns(20);
    txt_Adescription.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Adescription.setLineWrap(true);
    txt_Adescription.setRows(5);
    txt_Adescription.setWrapStyleWord(true);
    pnl_Adescription.setViewportView(txt_Adescription);

    lbl_Adescription.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Adescription.setText("Description:");

    cbo_awards.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    cbo_awards.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Awards 1", "Awards 2", "Awards 3" }));
    cbo_awards.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    cbo_awards.putClientProperty("FlatLaf.style", "arc: 20;");
    cbo_awards.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            cbo_awardsActionPerformed(evt);
        }
    });

    pnl_Awards.setBackground(new java.awt.Color(223, 241, 255));
    pnl_Awards.putClientProperty("FlatLaf.style", "arc: 30;");

    lbl_AwardsPic.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    btn_UploadAwards.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_UploadAwards.setText("Change Image");
    btn_UploadAwards.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Supload12.putClientProperty("FlatLaf.style", "arc: 20;");
    btn_UploadAwards.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_UploadAwardsActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_AwardsLayout = new javax.swing.GroupLayout(pnl_Awards);
    pnl_Awards.setLayout(pnl_AwardsLayout);
    pnl_AwardsLayout.setHorizontalGroup(
        pnl_AwardsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_AwardsLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(pnl_AwardsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(btn_UploadAwards, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                .addComponent(lbl_AwardsPic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    pnl_AwardsLayout.setVerticalGroup(
        pnl_AwardsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_AwardsLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(lbl_AwardsPic, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(btn_UploadAwards, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addContainerGap())
    );

    lbl_Aimage.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Aimage.setText("Image:");

    lbl_Atitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_Atitle.setText("Title:");

    txt_Atitle.putClientProperty("FlatLaf.style", "arc: 20;");
    txt_Atitle.putClientProperty("JTextField.showClearButton", true);
    txt_Atitle.putClientProperty("JTextField.placeholderText", "Enter title");
    txt_Atitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_Atitle.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
    txt_Atitle.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            txt_AtitleActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_Sbackground10Layout = new javax.swing.GroupLayout(pnl_Sbackground10);
    pnl_Sbackground10.setLayout(pnl_Sbackground10Layout);
    pnl_Sbackground10Layout.setHorizontalGroup(
        pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground10Layout.createSequentialGroup()
            .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnl_Sbackground10Layout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(pnl_Sbackground10Layout.createSequentialGroup()
                            .addComponent(cbo_awards, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(0, 0, Short.MAX_VALUE))
                        .addGroup(pnl_Sbackground10Layout.createSequentialGroup()
                            .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbl_Adescription)
                                .addComponent(lbl_Atitle))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(pnl_Adescription, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                                .addComponent(txt_Atitle))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)))
                    .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(pnl_Awards, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbl_Aimage)))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground10Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_saveAwards, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap())
    );
    pnl_Sbackground10Layout.setVerticalGroup(
        pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground10Layout.createSequentialGroup()
            .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground10Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_Aimage)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(pnl_Awards, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(pnl_Sbackground10Layout.createSequentialGroup()
                    .addGap(22, 22, 22)
                    .addComponent(cbo_awards, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_Atitle)
                        .addComponent(txt_Atitle, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addGroup(pnl_Sbackground10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lbl_Adescription)
                        .addComponent(pnl_Adescription, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
            .addComponent(btn_saveAwards, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
    );

    jTabbedPane1.addTab("Awards", pnl_Sbackground10);

    pnl_Sbackground12.setBackground(new java.awt.Color(248, 252, 255));
    pnl_Sbackground12.setPreferredSize(new java.awt.Dimension(650, 540));

    btn_Ssave11.setBackground(new java.awt.Color(64, 157, 255));
    btn_Ssave11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
    btn_Ssave11.setForeground(new java.awt.Color(255, 255, 255));
    btn_Ssave11.setText("SAVE");
    btn_Ssave11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    btn_Ssave11.putClientProperty("FlatLaf.style", "arc: 30;");
    btn_Ssave11.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btn_Ssave11ActionPerformed(evt);
        }
    });

    pnl_feedback.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    pnl_feedback.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    pnl_feedback.putClientProperty("FlatLaf.style", "arc: 20;");

    txt_feedback.setColumns(20);
    txt_feedback.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
    txt_feedback.setLineWrap(true);
    txt_feedback.setRows(5);
    txt_feedback.setWrapStyleWord(true);
    pnl_feedback.setViewportView(txt_feedback);

    lbl_feedback.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_feedback.setText("Feedback:");

    cbo_reviews.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    cbo_reviews.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Reviews 1", "Reviews 2", "Reviews 3", "Reviews 4", "Reviews 5" }));
    cbo_reviews.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    cbo_reviews.putClientProperty("FlatLaf.style", "arc: 20;");
    cbo_reviews.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            cbo_reviewsActionPerformed(evt);
        }
    });

    lbl_patient.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_patient.setText("Patient:");

    lbl_date.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    lbl_date.setText("Posted On: 2025-08-07 11:30:50");

    cbo_patient.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
    cbo_patient.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a patient" }));
    cbo_patient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    cbo_patient.putClientProperty("FlatLaf.style", "arc: 20;");
    cbo_patient.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            cbo_patientActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout pnl_Sbackground12Layout = new javax.swing.GroupLayout(pnl_Sbackground12);
    pnl_Sbackground12.setLayout(pnl_Sbackground12Layout);
    pnl_Sbackground12Layout.setHorizontalGroup(
        pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground12Layout.createSequentialGroup()
            .addGroup(pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_Sbackground12Layout.createSequentialGroup()
                    .addContainerGap(666, Short.MAX_VALUE)
                    .addComponent(btn_Ssave11, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(pnl_Sbackground12Layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(pnl_Sbackground12Layout.createSequentialGroup()
                            .addGroup(pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbl_feedback)
                                .addComponent(lbl_patient))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(pnl_feedback)
                                .addGroup(pnl_Sbackground12Layout.createSequentialGroup()
                                    .addComponent(cbo_patient, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(0, 0, Short.MAX_VALUE))))
                        .addGroup(pnl_Sbackground12Layout.createSequentialGroup()
                            .addGroup(pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cbo_reviews, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbl_date))
                            .addGap(0, 0, Short.MAX_VALUE)))))
            .addContainerGap())
    );
    pnl_Sbackground12Layout.setVerticalGroup(
        pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(pnl_Sbackground12Layout.createSequentialGroup()
            .addGap(22, 22, 22)
            .addComponent(cbo_reviews, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbl_patient)
                .addComponent(cbo_patient, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(pnl_Sbackground12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lbl_feedback)
                .addComponent(pnl_feedback, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addComponent(lbl_date)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
            .addComponent(btn_Ssave11, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap())
    );

    jTabbedPane1.addTab("Reviews", pnl_Sbackground12);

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
                    .addGap(0, 263, Short.MAX_VALUE))
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    pnl_backgroundLayout.setVerticalGroup(
        pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_backgroundLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lbl_title, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void btn_inventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_inventoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_inventoryActionPerformed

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

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        SaveGeneralSettings();
    }//GEN-LAST:event_btn_saveActionPerformed

    private void SaveGeneralSettings() {
        String HospitalName = txt_HospitalName.getText().trim();
        String Slogan = txt_Slogan.getText().trim();
        String Services_Doctor = txt_SercicesDescription.getText().trim();
        String VisitorInformation = txt_InfoDescription.getText().trim();
        String HealthPrograms = txt_ProgramsDescription.getText().trim();
        String MainLine = txt_MainLine.getText().trim();
        String WhatsApp = txtWhatsApp.getText().trim();
        String Ambulance = txt_Ambulance.getText().trim();
        String Email = txt_Email.getText().trim();
        String Location = txt_Location.getText().trim();
        
        List<String> editedList = new ArrayList<>();
        editedList.add("Hospital Name:\n" + HospitalName);
        editedList.add("Slogan:\n" + Slogan);
        editedList.add("Services & Doctor Description:\n" + Services_Doctor);
        editedList.add("Visitor Information Description:\n" + VisitorInformation);
        editedList.add("Health Programs Description: \n" + HealthPrograms);
        editedList.add("Main Line:\n" + MainLine);
        editedList.add("WhatsApp:\n" + WhatsApp);
        editedList.add("Ambulance Service:\n" + Ambulance);
        editedList.add("Email:\n" + Email);
        editedList.add("Location:\n" + Location);
        FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/General.txt", editedList);
        
        ActivityLogger.logAdminAction(SessionContext.getUserName(), "General Settings updated.");
        
        JOptionPane.showMessageDialog(
            this, 
            "Changes saved successfully!", 
            "Success", 
            JOptionPane.PLAIN_MESSAGE, 
            IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
        );
        
        ReadData2General();
    }
    
    private void txt_HospitalNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_HospitalNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_HospitalNameActionPerformed

    private void txt_SloganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SloganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SloganActionPerformed

    private void txt_SercicesDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SercicesDescriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SercicesDescriptionActionPerformed

    private void txt_InfoDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_InfoDescriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_InfoDescriptionActionPerformed

    private void txt_ProgramsDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ProgramsDescriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_ProgramsDescriptionActionPerformed

    private void txt_MainLineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_MainLineActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_MainLineActionPerformed

    private void txtWhatsAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtWhatsAppActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtWhatsAppActionPerformed

    private void txt_AmbulanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_AmbulanceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_AmbulanceActionPerformed

    private void txt_EmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_EmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_EmailActionPerformed

    private void txt_LocationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_LocationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_LocationActionPerformed

    private void btn_Supload1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Supload1ActionPerformed
        SelectedServicesIconName = "cardiology";
        UploadServicesIconForm uploadForm = new UploadServicesIconForm();
        uploadForm.setFileName(HospitalInfoFrame.getSelectedServicesIconName());
        uploadForm.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ReadData2Services();
            }
        });
        uploadForm.setVisible(true);
    }//GEN-LAST:event_btn_Supload1ActionPerformed

    private void cbo_Sdoctor1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor1ActionPerformed

    private void cbo_Sdoctor2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor2ActionPerformed

    private void btn_SsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SsaveActionPerformed
        SaveServicesSettings();
    }//GEN-LAST:event_btn_SsaveActionPerformed

    private void SaveServicesSettings() {
        List<String> lines = new ArrayList<>();
        // 1) Header - keep consistent with file format
        lines.add("No~Title~Description~Details~Doctor ID 1~Doctor ID 2");

        // Helper lambda to extract ID from "ID ~ Name"
        java.util.function.Function<Object, String> extractId = (obj) -> {
            if (obj == null) return "";
            String s = obj.toString();
            String[] parts = s.split("~");
            return parts.length > 0 ? parts[0].trim() : "";
        };
        // Ensure combo has a selection if it has items
        java.util.function.Consumer<javax.swing.JComboBox<String>> ensureSelection = (combo) -> {
            if (combo.getSelectedIndex() < 0 && combo.getItemCount() > 0) {
                combo.setSelectedIndex(0);
            }
        };

        // Service 1
        ensureSelection.accept(cbo_Sdoctor1);
        ensureSelection.accept(cbo_Sdoctor2);
        String line1 = String.join("~",
            "1",
            lbl_Stitlename1.getText().trim(),
            txt_Sdescription1.getText().trim(),
            txt_Sdetails1.getText().trim(),
            extractId.apply(cbo_Sdoctor1.getSelectedItem()),
            extractId.apply(cbo_Sdoctor2.getSelectedItem())
        );
        lines.add(line1);

        // Service 2
        ensureSelection.accept(cbo_Sdoctor3);
        ensureSelection.accept(cbo_Sdoctor4);
        String line2 = String.join("~",
            "2",
            lbl_Stitlename2.getText().trim(),
            txt_Sdescription2.getText().trim(),
            txt_Sdetails2.getText().trim(),
            extractId.apply(cbo_Sdoctor3.getSelectedItem()),
            extractId.apply(cbo_Sdoctor4.getSelectedItem())
        );
        lines.add(line2);

        // Service 3
        ensureSelection.accept(cbo_Sdoctor5);
        ensureSelection.accept(cbo_Sdoctor6);
        String line3 = String.join("~",
            "3",
            lbl_Stitlename3.getText().trim(),
            txt_Sdescription3.getText().trim(),
            txt_Sdetails3.getText().trim(),
            extractId.apply(cbo_Sdoctor5.getSelectedItem()),
            extractId.apply(cbo_Sdoctor6.getSelectedItem())
        );
        lines.add(line3);

        // Service 4
        ensureSelection.accept(cbo_Sdoctor7);
        ensureSelection.accept(cbo_Sdoctor8);
        String line4 = String.join("~",
            "4",
            lbl_Stitlename4.getText().trim(),
            txt_Sdescription4.getText().trim(),
            txt_Sdetails4.getText().trim(),
            extractId.apply(cbo_Sdoctor7.getSelectedItem()),
            extractId.apply(cbo_Sdoctor8.getSelectedItem())
        );
        lines.add(line4);

        // Service 5
        ensureSelection.accept(cbo_Sdoctor9);
        ensureSelection.accept(cbo_Sdoctor10);
        String line5 = String.join("~",
            "5",
            lbl_Stitlename5.getText().trim(),
            txt_Sdescription5.getText().trim(),
            txt_Sdetails5.getText().trim(),
            extractId.apply(cbo_Sdoctor9.getSelectedItem()),
            extractId.apply(cbo_Sdoctor10.getSelectedItem())
        );
        lines.add(line5);

        // 4) Write to file (overwrite)
        FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/Services.txt", lines);

        ActivityLogger.logAdminAction(SessionContext.getUserName(), "Services settings updated.");
        JOptionPane.showMessageDialog(
            this,
            "Services saved successfully!",
            "Success",
            JOptionPane.PLAIN_MESSAGE,
            IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
        );

        // Refresh UI from file to keep consistent
        ReadData2Services();
    }
    
    private void btn_Supload2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Supload2ActionPerformed
        // TODO add your handling code here:
        SelectedServicesIconName = "neurology";
        UploadServicesIconForm uploadForm = new UploadServicesIconForm();
        uploadForm.setFileName(HospitalInfoFrame.getSelectedServicesIconName());
        uploadForm.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ReadData2Services();
            }
        });
        uploadForm.setVisible(true);
    }//GEN-LAST:event_btn_Supload2ActionPerformed

    private void cbo_Sdoctor3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor3ActionPerformed

    private void cbo_Sdoctor4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor4ActionPerformed

    private void btn_Ssave1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave1ActionPerformed
        SaveServicesSettings();
    }//GEN-LAST:event_btn_Ssave1ActionPerformed

    private void btn_Supload3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Supload3ActionPerformed
        // TODO add your handling code here:
        SelectedServicesIconName = "orthopedics";
        UploadServicesIconForm uploadForm = new UploadServicesIconForm();
        uploadForm.setFileName(HospitalInfoFrame.getSelectedServicesIconName());
        uploadForm.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ReadData2Services();
            }
        });
        uploadForm.setVisible(true);
    }//GEN-LAST:event_btn_Supload3ActionPerformed

    private void cbo_Sdoctor5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor5ActionPerformed

    private void cbo_Sdoctor6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor6ActionPerformed

    private void btn_Ssave2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave2ActionPerformed
        SaveServicesSettings();
    }//GEN-LAST:event_btn_Ssave2ActionPerformed

    private void btn_Supload4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Supload4ActionPerformed
        // TODO add your handling code here:
        SelectedServicesIconName = "pediatrics";
        UploadServicesIconForm uploadForm = new UploadServicesIconForm();
        uploadForm.setFileName(HospitalInfoFrame.getSelectedServicesIconName());
        uploadForm.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ReadData2Services();
            }
        });
        uploadForm.setVisible(true);
    }//GEN-LAST:event_btn_Supload4ActionPerformed

    private void cbo_Sdoctor7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor7ActionPerformed

    private void cbo_Sdoctor8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor8ActionPerformed

    private void btn_Ssave3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave3ActionPerformed
        SaveServicesSettings();
    }//GEN-LAST:event_btn_Ssave3ActionPerformed

    private void btn_Supload5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Supload5ActionPerformed
        // TODO add your handling code here:
        SelectedServicesIconName = "surgery";
        UploadServicesIconForm uploadForm = new UploadServicesIconForm();
        uploadForm.setFileName(HospitalInfoFrame.getSelectedServicesIconName());
        uploadForm.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                ReadData2Services();
            }
        });
        uploadForm.setVisible(true);
    }//GEN-LAST:event_btn_Supload5ActionPerformed

    private void cbo_Sdoctor9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor9ActionPerformed

    private void cbo_Sdoctor10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor10ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_Sdoctor10ActionPerformed

    private void btn_Ssave4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave4ActionPerformed
        SaveServicesSettings();
    }//GEN-LAST:event_btn_Ssave4ActionPerformed

    private void btn_Ssave5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave5ActionPerformed
        SaveVisitingHours();
    }//GEN-LAST:event_btn_Ssave5ActionPerformed

    private void SaveVisitingHours() {
         try {
             if (tbl_VisitingHours.isEditing()) {
                 javax.swing.table.TableCellEditor editor = tbl_VisitingHours.getCellEditor();
                 if (editor != null) editor.stopCellEditing();
             }
             List<String> lines = new ArrayList<>();
             // Header must match file format exactly
            lines.add("Department~Morning Hours~Afternoon Hours~Evening Hours~Notes");

            javax.swing.table.TableModel model = tbl_VisitingHours.getModel();
            int rowCount = model.getRowCount();
            int colCount = Math.min(model.getColumnCount(), 5);

            for (int r = 0; r < rowCount; r++) {
                String[] cells = new String[5];
                boolean allEmpty = true;
                for (int c = 0; c < 5; c++) {
                    String val = "";
                    if (c < colCount) {
                        Object obj = model.getValueAt(r, c);
                        val = obj == null ? "" : obj.toString().trim();
                    }
                    if (!val.isEmpty()) {
                        // keep one-line per record
                        val = val.replace("\r", " ").replace("\n", " ");
                        allEmpty = false;
                    }
                    cells[c] = val;
                }
                if (allEmpty) continue; // skip rows where all cells are empty
                lines.add(String.join("~", cells));
            }

            // Overwrite file with new content
            FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/VisitingHours.txt", lines);

            ActivityLogger.logAdminAction(SessionContext.getUserName(), "Visiting hours updated.");
            JOptionPane.showMessageDialog(
                this,
                "Visiting hours saved successfully!",
                "Success",
                JOptionPane.PLAIN_MESSAGE,
                IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
            );

            // Reload table from file to keep UI in sync
            ReadData2VisitingHours();
        } catch (Exception ex) {
            logger.warning("Failed to save visiting hours: " + ex.getMessage());
            JOptionPane.showMessageDialog(
                this,
                "Failed to save visiting hours:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void btn_Ssave6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave6ActionPerformed
        // TODO add your handling code here:
        SaveGuidelines();
    }//GEN-LAST:event_btn_Ssave6ActionPerformed

    private void SaveGuidelines() {
        List<String> editedList = new ArrayList<>();
        
        String Allowances = txt_Sdetails7.getText();
        String Restriction = txt_Sdetails11.getText();
        
        editedList.add(Allowances);
        editedList.add(Restriction);
        
        FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/Guidelines.txt", editedList);
        
        ActivityLogger.logAdminAction(SessionContext.getUserName(), "Guidelines updated.");
        JOptionPane.showMessageDialog(
            this,
            "Guidelines saved successfully!",
            "Success",
            JOptionPane.PLAIN_MESSAGE,
            IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
        );
        
        ReadData2Guidelines();
    }
    
    private void cbo_Sdoctor15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor15ActionPerformed
        // TODO add your handling code here:
        ReadData2Precaution();
    }//GEN-LAST:event_cbo_Sdoctor15ActionPerformed

    private void btn_Ssave7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave7ActionPerformed
        // TODO add your handling code here:
        SavePrecautions();
    }//GEN-LAST:event_btn_Ssave7ActionPerformed

    private void SavePrecautions() {
        try {
            // Read existing file content
            List<String> lines = FileHelper.readAllLinesToList("src/assets/data/Hospital/SafetyMeasures.txt");
            if (lines == null || lines.size() < 9) {
                throw new IllegalStateException("SafetyMeasures.txt format is invalid");
            }

            // Determine which SM (1, 2, 3) to update based on selection
            int idx = cbo_Sdoctor15.getSelectedIndex();
            if (idx < 0) idx = 0; // default to SM1

            // Collect inputs
            String title = txt_Slogan1.getText() == null ? "" : txt_Slogan1.getText().trim();
            String descRaw = txt_Sdescription8.getText() == null ? "" : txt_Sdescription8.getText();

            // Keep description single-line and ensure HTML-wrapped to match file format
            String descOneLine = descRaw.replace("\r", " ").replace("\n", " ").trim();
            String description = descOneLine;
            if (!descOneLine.toLowerCase().startsWith("<html")) {
                description = "<html> " + descOneLine + " </html>";
            }

            // Update corresponding lines in the file content
            switch (idx) {
                case 0: // SM1
                    lines.set(1, title);
                    lines.set(2, description);
                    break;
                case 1: // SM2
                    lines.set(4, title);
                    lines.set(5, description);
                    break;
                case 2: // SM3
                    lines.set(7, title);
                    lines.set(8, description);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported Safety Measure index: " + idx);
            }

            // Overwrite file with updated content
            FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/SafetyMeasures.txt", lines);

            // Log action and notify user
            ActivityLogger.logAdminAction(SessionContext.getUserName(), "Safety measures updated for SM" + (idx + 1) + ".");
            JOptionPane.showMessageDialog(
                this,
                "Safety measures saved successfully!",
                "Success",
                JOptionPane.PLAIN_MESSAGE,
                IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
            );

            // Refresh UI to ensure consistency
            ReadData2Precaution();
        } catch (Exception ex) {
            logger.warning("Failed to save safety measures: " + ex.getMessage());
            JOptionPane.showMessageDialog(
                this,
                "Failed to save safety measures:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void btn_Supload11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Supload11ActionPerformed
        try {
            UploadPrecautionsIconForm form = new UploadPrecautionsIconForm();
            // Pass admin name if available for logging
            try {
                String admin = SessionContext.getUserName();
                if (admin != null && !admin.trim().isEmpty()) {
                    form.setAdminName(admin);
                }
            } catch (Throwable t) { /* ignore */ }

            // Set target file base name from current selection
            try {
                String baseName = getPrecautionIconName();
                if (baseName != null && !baseName.trim().isEmpty()) {
                    form.setFileName(baseName);
                }
            } catch (Throwable t) { /* ignore */ }

            // Refresh UI when the upload window closes
            form.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    ReadData2Precaution();
                }
                @Override
                public void windowClosing(WindowEvent e) {
                    ReadData2Precaution();
                }
            });
            form.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to open upload window: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_Supload11ActionPerformed

    private void txt_Slogan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_Slogan1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_Slogan1ActionPerformed

    private void btn_Ssave8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave8ActionPerformed
        // TODO add your handling code here:
        SaveAmenities();
    }//GEN-LAST:event_btn_Ssave8ActionPerformed

    private void SaveAmenities() {
        try {
            // Read existing file content
            List<String> lines = FileHelper.readAllLinesToList("src/assets/data/Hospital/Amenities.txt");
            if (lines == null || lines.size() < 12) {
                throw new IllegalStateException("Amenities.txt format is invalid");
            }

            // Determine which Amenities (1-4) to update based on selection
            int idx = cbo_Sdoctor16.getSelectedIndex();
            if (idx < 0) idx = 0; // default to 1 if not selected

            // Collect inputs
            String title = txt_Slogan2.getText() == null ? "" : txt_Slogan2.getText().trim();
            String descRaw = txt_Sdescription11.getText() == null ? "" : txt_Sdescription11.getText();

            // Keep description single-line and ensure HTML-wrapped to match file format
            String descOneLine = descRaw.replace("\r", " ").replace("\n", " ").trim();
            String description = descOneLine;
            if (!descOneLine.toLowerCase().startsWith("<html")) {
                description = "<html> " + descOneLine + " </html>";
            }

            // Update corresponding lines in the file content
            switch (idx) {
                case 0: // Amenities 1
                    lines.set(1, title);
                    lines.set(2, description);
                    break;
                case 1: // Amenities 2
                    lines.set(4, title);
                    lines.set(5, description);
                    break;
                case 2: // Amenities 3
                    lines.set(7, title);
                    lines.set(8, description);
                    break;
                case 3: // Amenities 4
                    lines.set(10, title);
                    lines.set(11, description);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported Amenities index: " + idx);
            }

            // Overwrite file with updated content
            FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/Amenities.txt", lines);

            // Log action and notify user
            ActivityLogger.logAdminAction(SessionContext.getUserName(), "Amenities updated for A" + (idx + 1) + ".");
            JOptionPane.showMessageDialog(
                this,
                "Amenities saved successfully!",
                "Success",
                JOptionPane.PLAIN_MESSAGE,
                IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
            );

            // Refresh UI to ensure consistency
            ReadData2Amenities();
        } catch (Exception ex) {
            logger.warning("Failed to save amenities: " + ex.getMessage());
            JOptionPane.showMessageDialog(
                this,
                "Failed to save amenities:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void cbo_Sdoctor16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_Sdoctor16ActionPerformed
        // TODO add your handling code here:
        ReadData2Amenities();
    }//GEN-LAST:event_cbo_Sdoctor16ActionPerformed

    private void btn_Supload12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Supload12ActionPerformed
        try {
            UploadAmenitiesForm form = new UploadAmenitiesForm();
            // Pass admin name if available for logging
            try {
                String admin = SessionContext.getUserName();
                if (admin != null && !admin.trim().isEmpty()) {
                    form.setAdminName(admin);
                }
            } catch (Throwable t) { /* ignore */ }

            // Set target file base name from current selection
            try {
                String baseName = getAmenitiesIconName();
                if (baseName != null && !baseName.trim().isEmpty()) {
                    form.setFileName(baseName);
                }
            } catch (Throwable t) { /* ignore */ }

            // Refresh UI when the upload window closes
            form.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    ReadData2Amenities();
                }
                @Override
                public void windowClosing(WindowEvent e) {
                    ReadData2Amenities();
                }
            });
            form.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to open upload window: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_Supload12ActionPerformed

    private void txt_Slogan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_Slogan2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_Slogan2ActionPerformed

    private void btn_Ssave10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave10ActionPerformed
        // TODO add your handling code here:
        SaveFAQ();
    }//GEN-LAST:event_btn_Ssave10ActionPerformed

    private void SaveFAQ() {
        List<String> editedList = new ArrayList<>();
        
        String FAQ = txt_Sdescription12.getText();
        
        editedList.add(FAQ);
        
        FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/Question.txt", editedList);
        
        ActivityLogger.logAdminAction(SessionContext.getUserName(), "FAQ updated.");
        JOptionPane.showMessageDialog(
            this,
            "FAQ saved successfully!",
            "Success",
            JOptionPane.PLAIN_MESSAGE,
            IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
        );
        
        ReadData2FAQ();
    }
    
    private void btn_saveAwardsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveAwardsActionPerformed
        // TODO add your handling code here:
        SaveAwards();
    }//GEN-LAST:event_btn_saveAwardsActionPerformed

    private void SaveAwards() {
        try {
            // Read existing file content
            List<String> lines = FileHelper.readAllLinesToList("src/assets/data/Hospital/Awards.txt");
            if (lines == null || lines.size() < 9) {
                throw new IllegalStateException("Awards.txt format is invalid");
            }

            // Determine which Award (1, 2, 3) to update based on selection
            int idx = cbo_awards.getSelectedIndex();
            if (idx < 0) idx = 0; // default to Award 1

            // Collect inputs
            String title = txt_Atitle.getText() == null ? "" : txt_Atitle.getText().trim();
            String descRaw = txt_Adescription.getText() == null ? "" : txt_Adescription.getText();

            // Keep description single-line and ensure HTML-wrapped to match file format
            String descOneLine = descRaw.replace("\r", " ").replace("\n", " ").trim();
            String description = descOneLine;
            if (!descOneLine.toLowerCase().startsWith("<html")) {
                description = "<html> " + descOneLine + " </html>";
            }

            // Update corresponding lines in the file content
            switch (idx) {
                case 0: // Award 1
                    lines.set(1, title);
                    lines.set(2, description);
                    break;
                case 1: // Award 2
                    lines.set(4, title);
                    lines.set(5, description);
                    break;
                case 2: // Award 3
                    lines.set(7, title);
                    lines.set(8, description);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported Awards index: " + idx);
            }

            // Overwrite file with updated content
            FileHelper.editAndOverwriteFile(FileHelper.getBaseDirectory() + "Hospital/Awards.txt", lines);

            // Log action and notify user
            ActivityLogger.logAdminAction(SessionContext.getUserName(), "Awards updated for Award " + (idx + 1) + ".");
            JOptionPane.showMessageDialog(
                this,
                "Awards saved successfully!",
                "Success",
                JOptionPane.PLAIN_MESSAGE,
                IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
            );

            // Refresh UI to ensure consistency
            ReadData2Awards();
        } catch (Exception ex) {
            logger.warning("Failed to save awards: " + ex.getMessage());
            JOptionPane.showMessageDialog(
                this,
                "Failed to save awards:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void cbo_awardsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_awardsActionPerformed
        // TODO add your handling code here:
        ReadData2Awards();
    }//GEN-LAST:event_cbo_awardsActionPerformed

    private void btn_UploadAwardsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_UploadAwardsActionPerformed
        try {
            UploadAwardsIconForm form = new UploadAwardsIconForm();
            // Pass admin name if available for logging
            try {
                String admin = SessionContext.getUserName();
                if (admin != null && !admin.trim().isEmpty()) {
                    form.setAdminName(admin);
                }
            } catch (Throwable t) { /* ignore */ }

            // Set target file base name from current selection
            try {
                String baseName = getAwardsIconName();
                if (baseName != null && !baseName.trim().isEmpty()) {
                    form.setFileName(baseName);
                }
            } catch (Throwable t) { /* ignore */ }

            // Refresh UI when the upload window closes
            form.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    ReadData2Awards();
                }
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    ReadData2Awards();
                }
            });
            form.setVisible(true);
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Failed to open upload window: " + ex.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_UploadAwardsActionPerformed

    private void txt_AtitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_AtitleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_AtitleActionPerformed

    private void btn_Ssave11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Ssave11ActionPerformed
        // TODO add your handling code here:
        SaveReviews();
    }//GEN-LAST:event_btn_Ssave11ActionPerformed

    private void SaveReviews() {
        try {
            // Determine selected review index (0..4) and map to data line (1..5). Header is at index 0.
            int idx = cbo_reviews.getSelectedIndex();
            if (idx < 0) idx = 0;
            int dataLineIndex = idx + 1;

            String reviewPath = FileHelper.getBaseDirectory() + "Hospital/Review.txt";

            // Read all lines including header
            List<String> lines = FileHelper.readAllLinesToList(reviewPath);
            if (lines == null) {
                lines = new ArrayList<>();
            }
            // Ensure header exists
            if (lines.isEmpty()) {
                lines.add("PatientID~REVIEW TEXT~DATETIME");
            }
            // Ensure the target data line exists (pad with placeholders if needed)
            while (lines.size() <= dataLineIndex) {
                lines.add("~~"); // empty placeholders for 3 fields
            }

            // Extract PatientID from combo item formatted as "ID ~ Name"
            String patientId = "";
            Object sel = cbo_patient.getSelectedItem();
            if (sel != null) {
                String s = sel.toString();
                String[] parts = s.split("~", -1);
                if (parts.length > 0) patientId = parts[0].trim();
            }

            // Get feedback (normalize to a single line)
            String feedbackRaw = txt_feedback.getText();
            String feedback = feedbackRaw == null ? "" : feedbackRaw.replace("\r", " ").replace("\n", " ").trim();

            // Current date-time
            String now = backend.utility.DateTime.getDT();

            // Compose new review line and set
            String newLine = (patientId == null ? "" : patientId) + "~" + feedback + "~" + now;
            lines.set(dataLineIndex, newLine);

            // Overwrite file with updated lines
            FileHelper.editAndOverwriteFile(reviewPath, lines);

            // Log action and notify user
            ActivityLogger.logAdminAction(SessionContext.getUserName(),
                    "Review " + (idx + 1) + " updated for PatientID " + (patientId == null || patientId.isEmpty() ? "-" : patientId) + ".");
            JOptionPane.showMessageDialog(
                this,
                "Review saved successfully!",
                "Success",
                JOptionPane.PLAIN_MESSAGE,
                IconHelper.resizeIcon(IconHelper.getOPsuccessIcon(), 32, 32)
            );

            // Refresh UI to reflect latest content
            ReadData2Reviews();
        } catch (Exception ex) {
            logger.warning("Failed to save review: " + ex.getMessage());
            JOptionPane.showMessageDialog(
                this,
                "Failed to save review:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void cbo_reviewsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_reviewsActionPerformed
        // TODO add your handling code here:
        ReadData2Reviews();
    }//GEN-LAST:event_cbo_reviewsActionPerformed

    private void cbo_patientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_patientActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_patientActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new HospitalInfoFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_HealthcarePrograms;
    private javax.swing.JButton btn_HospitalInfo;
    private javax.swing.JButton btn_Ssave;
    private javax.swing.JButton btn_Ssave1;
    private javax.swing.JButton btn_Ssave10;
    private javax.swing.JButton btn_Ssave11;
    private javax.swing.JButton btn_Ssave2;
    private javax.swing.JButton btn_Ssave3;
    private javax.swing.JButton btn_Ssave4;
    private javax.swing.JButton btn_Ssave5;
    private javax.swing.JButton btn_Ssave6;
    private javax.swing.JButton btn_Ssave7;
    private javax.swing.JButton btn_Ssave8;
    private javax.swing.JButton btn_Supload1;
    private javax.swing.JButton btn_Supload11;
    private javax.swing.JButton btn_Supload12;
    private javax.swing.JButton btn_Supload2;
    private javax.swing.JButton btn_Supload3;
    private javax.swing.JButton btn_Supload4;
    private javax.swing.JButton btn_Supload5;
    private javax.swing.JButton btn_UploadAwards;
    private javax.swing.JButton btn_UserManagement;
    private javax.swing.JButton btn_activity;
    private javax.swing.JButton btn_assistance;
    private javax.swing.JButton btn_dashboard;
    private javax.swing.JButton btn_inventory;
    private javax.swing.JButton btn_logout;
    private javax.swing.JButton btn_profile;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_saveAwards;
    private javax.swing.JComboBox<String> cbo_Sdoctor1;
    private javax.swing.JComboBox<String> cbo_Sdoctor10;
    private javax.swing.JComboBox<String> cbo_Sdoctor15;
    private javax.swing.JComboBox<String> cbo_Sdoctor16;
    private javax.swing.JComboBox<String> cbo_Sdoctor2;
    private javax.swing.JComboBox<String> cbo_Sdoctor3;
    private javax.swing.JComboBox<String> cbo_Sdoctor4;
    private javax.swing.JComboBox<String> cbo_Sdoctor5;
    private javax.swing.JComboBox<String> cbo_Sdoctor6;
    private javax.swing.JComboBox<String> cbo_Sdoctor7;
    private javax.swing.JComboBox<String> cbo_Sdoctor8;
    private javax.swing.JComboBox<String> cbo_Sdoctor9;
    private javax.swing.JComboBox<String> cbo_awards;
    private javax.swing.JComboBox<String> cbo_patient;
    private javax.swing.JComboBox<String> cbo_reviews;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTabbedPane jTabbedPane3;
    private javax.swing.JLabel lbl_Adescription;
    private javax.swing.JLabel lbl_Aimage;
    private javax.swing.JLabel lbl_Ambualnce;
    private javax.swing.JLabel lbl_Atitle;
    private javax.swing.JLabel lbl_AwardsPic;
    private javax.swing.JLabel lbl_Email;
    private javax.swing.JLabel lbl_HospitalName;
    private javax.swing.JLabel lbl_InfoDescription;
    private javax.swing.JLabel lbl_Location;
    private javax.swing.JLabel lbl_MainLine;
    private javax.swing.JLabel lbl_ProgramsDescription;
    private javax.swing.JLabel lbl_Sdescription1;
    private javax.swing.JLabel lbl_Sdescription11;
    private javax.swing.JLabel lbl_Sdescription12;
    private javax.swing.JLabel lbl_Sdescription13;
    private javax.swing.JLabel lbl_Sdescription14;
    private javax.swing.JLabel lbl_Sdescription2;
    private javax.swing.JLabel lbl_Sdescription3;
    private javax.swing.JLabel lbl_Sdescription4;
    private javax.swing.JLabel lbl_Sdescription5;
    private javax.swing.JLabel lbl_Sdescription8;
    private javax.swing.JLabel lbl_Sdetails;
    private javax.swing.JLabel lbl_Sdetails1;
    private javax.swing.JLabel lbl_Sdetails2;
    private javax.swing.JLabel lbl_Sdetails3;
    private javax.swing.JLabel lbl_Sdetails4;
    private javax.swing.JLabel lbl_Sdoctor1;
    private javax.swing.JLabel lbl_Sdoctor10;
    private javax.swing.JLabel lbl_Sdoctor13;
    private javax.swing.JLabel lbl_Sdoctor14;
    private javax.swing.JLabel lbl_Sdoctor2;
    private javax.swing.JLabel lbl_Sdoctor3;
    private javax.swing.JLabel lbl_Sdoctor4;
    private javax.swing.JLabel lbl_Sdoctor5;
    private javax.swing.JLabel lbl_Sdoctor6;
    private javax.swing.JLabel lbl_Sdoctor7;
    private javax.swing.JLabel lbl_Sdoctor8;
    private javax.swing.JLabel lbl_Sdoctor9;
    private javax.swing.JLabel lbl_ServicesDescription;
    private javax.swing.JLabel lbl_Simage;
    private javax.swing.JLabel lbl_Simage1;
    private javax.swing.JLabel lbl_Simage2;
    private javax.swing.JLabel lbl_Simage20;
    private javax.swing.JLabel lbl_Simage21;
    private javax.swing.JLabel lbl_Simage3;
    private javax.swing.JLabel lbl_Simage4;
    private javax.swing.JLabel lbl_Simage5;
    private javax.swing.JLabel lbl_Simage6;
    private javax.swing.JLabel lbl_Simage7;
    private javax.swing.JLabel lbl_Simage8;
    private javax.swing.JLabel lbl_Simage9;
    private javax.swing.JLabel lbl_Slogan;
    private javax.swing.JLabel lbl_Slogan1;
    private javax.swing.JLabel lbl_Slogan2;
    private javax.swing.JLabel lbl_Stitle1;
    private javax.swing.JLabel lbl_Stitle2;
    private javax.swing.JLabel lbl_Stitle3;
    private javax.swing.JLabel lbl_Stitle4;
    private javax.swing.JLabel lbl_Stitle5;
    private javax.swing.JLabel lbl_Stitlename1;
    private javax.swing.JLabel lbl_Stitlename2;
    private javax.swing.JLabel lbl_Stitlename3;
    private javax.swing.JLabel lbl_Stitlename4;
    private javax.swing.JLabel lbl_Stitlename5;
    private javax.swing.JLabel lbl_WhatsApp;
    private javax.swing.JLabel lbl_date;
    private javax.swing.JLabel lbl_feedback;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_name;
    private javax.swing.JLabel lbl_patient;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JScrollPane pnl_Adescription;
    private javax.swing.JPanel pnl_Awards;
    private javax.swing.JPanel pnl_GeneralBackground;
    private javax.swing.JScrollPane pnl_GeneralSettings;
    private javax.swing.JPanel pnl_Image;
    private javax.swing.JPanel pnl_Image1;
    private javax.swing.JPanel pnl_Image10;
    private javax.swing.JPanel pnl_Image11;
    private javax.swing.JPanel pnl_Image2;
    private javax.swing.JPanel pnl_Image3;
    private javax.swing.JPanel pnl_Image4;
    private javax.swing.JPanel pnl_Sbackground1;
    private javax.swing.JPanel pnl_Sbackground10;
    private javax.swing.JPanel pnl_Sbackground11;
    private javax.swing.JPanel pnl_Sbackground12;
    private javax.swing.JPanel pnl_Sbackground2;
    private javax.swing.JPanel pnl_Sbackground3;
    private javax.swing.JPanel pnl_Sbackground4;
    private javax.swing.JPanel pnl_Sbackground5;
    private javax.swing.JPanel pnl_Sbackground6;
    private javax.swing.JPanel pnl_Sbackground7;
    private javax.swing.JPanel pnl_Sbackground8;
    private javax.swing.JPanel pnl_Sbackground9;
    private javax.swing.JScrollPane pnl_Sdescription1;
    private javax.swing.JScrollPane pnl_Sdescription11;
    private javax.swing.JScrollPane pnl_Sdescription12;
    private javax.swing.JScrollPane pnl_Sdescription2;
    private javax.swing.JScrollPane pnl_Sdescription3;
    private javax.swing.JScrollPane pnl_Sdescription4;
    private javax.swing.JScrollPane pnl_Sdescription5;
    private javax.swing.JScrollPane pnl_Sdescription8;
    private javax.swing.JScrollPane pnl_Sdetails1;
    private javax.swing.JScrollPane pnl_Sdetails11;
    private javax.swing.JScrollPane pnl_Sdetails2;
    private javax.swing.JScrollPane pnl_Sdetails3;
    private javax.swing.JScrollPane pnl_Sdetails4;
    private javax.swing.JScrollPane pnl_Sdetails5;
    private javax.swing.JScrollPane pnl_Sdetails7;
    private javax.swing.JPanel pnl_Services;
    private javax.swing.JPanel pnl_Services1;
    private javax.swing.JScrollPane pnl_VisitingHours;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JScrollPane pnl_feedback;
    private javax.swing.JPanel pnl_navigation;
    private javax.swing.JTable tbl_VisitingHours;
    private javax.swing.JTextField txtWhatsApp;
    private javax.swing.JTextArea txt_Adescription;
    private javax.swing.JTextField txt_Ambulance;
    private javax.swing.JTextField txt_Atitle;
    private javax.swing.JTextField txt_Email;
    private javax.swing.JTextField txt_HospitalName;
    private javax.swing.JTextField txt_InfoDescription;
    private javax.swing.JTextField txt_Location;
    private javax.swing.JTextField txt_MainLine;
    private javax.swing.JTextField txt_ProgramsDescription;
    private javax.swing.JTextArea txt_Sdescription1;
    private javax.swing.JTextArea txt_Sdescription11;
    private javax.swing.JTextArea txt_Sdescription12;
    private javax.swing.JTextArea txt_Sdescription2;
    private javax.swing.JTextArea txt_Sdescription3;
    private javax.swing.JTextArea txt_Sdescription4;
    private javax.swing.JTextArea txt_Sdescription5;
    private javax.swing.JTextArea txt_Sdescription8;
    private javax.swing.JTextArea txt_Sdetails1;
    private javax.swing.JTextArea txt_Sdetails11;
    private javax.swing.JTextArea txt_Sdetails2;
    private javax.swing.JTextArea txt_Sdetails3;
    private javax.swing.JTextArea txt_Sdetails4;
    private javax.swing.JTextArea txt_Sdetails5;
    private javax.swing.JTextArea txt_Sdetails7;
    private javax.swing.JTextField txt_SercicesDescription;
    private javax.swing.JTextField txt_Slogan;
    private javax.swing.JTextField txt_Slogan1;
    private javax.swing.JTextField txt_Slogan2;
    private javax.swing.JTextArea txt_feedback;
    // End of variables declaration//GEN-END:variables
}
