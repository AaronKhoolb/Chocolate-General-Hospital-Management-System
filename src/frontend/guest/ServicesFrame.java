/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frontend.guest;

import backend.utility.FileHelper;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.*;
import java.awt.*;
import java.util.List;

import frontend.login.*;
import backend.utility.IconHelper;
import frontend.admin.RegisterPatientFrame;

/**
 * Login form for user authentication
 * @author Aaron
 */
public class ServicesFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ServicesFrame.class.getName());
    
    /**
     * Creates new form LoginFrame
     */
    public ServicesFrame() {
        initComponents();
        setupUI();
        initAllServicesInfo();
    }
    
    private void initAllServicesInfo() {
        initServicesInfo1();
        initServicesInfo2();
        initServicesInfo3();
        initServicesInfo4();
        initServicesInfo5();
    }
    
    private final List<String> ServicesList = FileHelper.readAllLinesToList("src/assets/data/Hospital/Services.txt");
    private final List<String> DoctorList = FileHelper.readAllLinesToList("src/assets/data/user/Doctor.txt");
    
    private void initServicesInfo1() { 
        String Services1 = ServicesList.get(1);
        String[] S1parts = Services1.split("~");
        lbl_Services1Title.setText(S1parts[1]);
        lbl_Services1Description.setText(S1parts[2]);
        lbl_Services1Details.setText(S1parts[3]);
        String S1D1 = S1parts[4];
        String S1D2 = S1parts[5];
        
        for (String DLine : DoctorList) {
            String[] Dfield = DLine.split("~");
            String FileID = Dfield[0];
            if (S1D1.equals(FileID)) {
                String Email1 = Dfield[5];
                String Name1 = Dfield[3];
                String PhoneNo1 = Dfield[6];
                String ProfilePic1 = Dfield[8];
                String Experience1 = Dfield[13];
                String Qualification1 = Dfield[12];
                String Languages1 = Dfield[14];
                String WorkingDays1 = Dfield[15];
                String ConsultationHours1 = Dfield[16];
                
                lbl_Services1Doctor1Pic.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic1), 171, 161));
                lbl_Services1Doctor1Name.setText(Name1);
                lbl_Services1Doctor1Experience.setText(Experience1);
                lbl_Services1Doctor1Qualification.setText(Qualification1);
                lbl_Services1Doctor1Languages.setText(Languages1);
                lbl_Services1Doctor1Email.setText(Email1);
                lbl_Services1Doctor1WorkingDays.setText(WorkingDays1);
                lbl_Services1Doctor1ConsultationHours.setText(ConsultationHours1);
                lbl_Services1Doctor1PhoneNo.setText(PhoneNo1);
            }
            else if (S1D2.equals(FileID)) {
                String Email2 = Dfield[5];
                String Name2 = Dfield[3];
                String PhoneNo2 = Dfield[6];
                String ProfilePic2 = Dfield[8];
                String Experience2 = Dfield[13];
                String Qualification2 = Dfield[12];
                String Languages2 = Dfield[14];
                String WorkingDays2 = Dfield[15];
                String ConsultationHours2 = Dfield[16];
                
                lbl_Services1Doctor1Pic1.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic2), 171, 161));
                lbl_Services1Doctor1Name1.setText(Name2);
                lbl_Services1Doctor1Experience1.setText(Experience2);
                lbl_Services1Doctor1Qualification1.setText(Qualification2);
                lbl_Services1Doctor1Languages1.setText(Languages2);
                lbl_Services1Doctor1Email1.setText(Email2);
                lbl_Services1Doctor1WorkingDays1.setText(WorkingDays2);
                lbl_Services1Doctor1ConsultationHours1.setText(ConsultationHours2);
                lbl_Services1Doctor1PhoneNo1.setText(PhoneNo2);
            }
            
        }
    }
    
    private void initServicesInfo2() { 
        String Services2 = ServicesList.get(2);
        String[] S1parts = Services2.split("~");
        lbl_Services1Title1.setText(S1parts[1]);
        lbl_Services1Description1.setText(S1parts[2]);
        lbl_Services1Details1.setText(S1parts[3]);
        String S1D1 = S1parts[4];
        String S1D2 = S1parts[5];
        
        for (String DLine : DoctorList) {
            String[] Dfield = DLine.split("~");
            String FileID = Dfield[0];
            if (S1D1.equals(FileID)) {
                String Email1 = Dfield[5];
                String Name1 = Dfield[3];
                String PhoneNo1 = Dfield[6];
                String ProfilePic1 = Dfield[8];
                String Experience1 = Dfield[13];
                String Qualification1 = Dfield[12];
                String Languages1 = Dfield[14];
                String WorkingDays1 = Dfield[15];
                String ConsultationHours1 = Dfield[16];
                
                lbl_Services1Doctor1Pic4.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic1), 171, 161));
                lbl_Services1Doctor1Name4.setText(Name1);
                lbl_Services1Doctor1Experience4.setText(Experience1);
                lbl_Services1Doctor1Qualification4.setText(Qualification1);
                lbl_Services1Doctor1Languages4.setText(Languages1);
                lbl_Services1Doctor1Email4.setText(Email1);
                lbl_Services1Doctor1WorkingDays4.setText(WorkingDays1);
                lbl_Services1Doctor1ConsultationHours4.setText(ConsultationHours1);
                lbl_Services1Doctor1PhoneNo4.setText(PhoneNo1);
            }
            else if (S1D2.equals(FileID)) {
                String Email2 = Dfield[5];
                String Name2 = Dfield[3];
                String PhoneNo2 = Dfield[6];
                String ProfilePic2 = Dfield[8];
                String Experience2 = Dfield[13];
                String Qualification2 = Dfield[12];
                String Languages2 = Dfield[14];
                String WorkingDays2 = Dfield[15];
                String ConsultationHours2 = Dfield[16];
                
                lbl_Services1Doctor1Pic5.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic2), 171, 161));
                lbl_Services1Doctor1Name5.setText(Name2);
                lbl_Services1Doctor1Experience5.setText(Experience2);
                lbl_Services1Doctor1Qualification5.setText(Qualification2);
                lbl_Services1Doctor1Languages5.setText(Languages2);
                lbl_Services1Doctor1Email5.setText(Email2);
                lbl_Services1Doctor1WorkingDays5.setText(WorkingDays2);
                lbl_Services1Doctor1ConsultationHours5.setText(ConsultationHours2);
                lbl_Services1Doctor1PhoneNo5.setText(PhoneNo2);
            }
            
        }
    }
    
    private void initServicesInfo3() { 
        String Services3 = ServicesList.get(3);
        String[] S1parts = Services3.split("~");
        lbl_Services1Title2.setText(S1parts[1]);
        lbl_Services1Description2.setText(S1parts[2]);
        lbl_Services1Details2.setText(S1parts[3]);
        String S1D1 = S1parts[4];
        String S1D2 = S1parts[5];
        
        for (String DLine : DoctorList) {
            String[] Dfield = DLine.split("~");
            String FileID = Dfield[0];
            if (S1D1.equals(FileID)) {
                String Email1 = Dfield[5];
                String Name1 = Dfield[3];
                String PhoneNo1 = Dfield[6];
                String ProfilePic1 = Dfield[8];
                String Experience1 = Dfield[13];
                String Qualification1 = Dfield[12];
                String Languages1 = Dfield[14];
                String WorkingDays1 = Dfield[15];
                String ConsultationHours1 = Dfield[16];
                
                lbl_Services1Doctor1Pic6.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic1), 171, 161));
                lbl_Services1Doctor1Name6.setText(Name1);
                lbl_Services1Doctor1Experience6.setText(Experience1);
                lbl_Services1Doctor1Qualification6.setText(Qualification1);
                lbl_Services1Doctor1Languages6.setText(Languages1);
                lbl_Services1Doctor1Email6.setText(Email1);
                lbl_Services1Doctor1WorkingDays6.setText(WorkingDays1);
                lbl_Services1Doctor1ConsultationHours6.setText(ConsultationHours1);
                lbl_Services1Doctor1PhoneNo6.setText(PhoneNo1);
            }
            else if (S1D2.equals(FileID)) {
                String Email2 = Dfield[5];
                String Name2 = Dfield[3];
                String PhoneNo2 = Dfield[6];
                String ProfilePic2 = Dfield[8];
                String Experience2 = Dfield[13];
                String Qualification2 = Dfield[12];
                String Languages2 = Dfield[14];
                String WorkingDays2 = Dfield[15];
                String ConsultationHours2 = Dfield[16];
                
                lbl_Services1Doctor1Pic7.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic2), 171, 161));
                lbl_Services1Doctor1Name7.setText(Name2);
                lbl_Services1Doctor1Experience7.setText(Experience2);
                lbl_Services1Doctor1Qualification7.setText(Qualification2);
                lbl_Services1Doctor1Languages7.setText(Languages2);
                lbl_Services1Doctor1Email7.setText(Email2);
                lbl_Services1Doctor1WorkingDays7.setText(WorkingDays2);
                lbl_Services1Doctor1ConsultationHours7.setText(ConsultationHours2);
                lbl_Services1Doctor1PhoneNo7.setText(PhoneNo2);
            }
            
        }
    }

    private void initServicesInfo4() { 
        String Services4 = ServicesList.get(4);
        String[] S1parts = Services4.split("~");
        lbl_Services1Title3.setText(S1parts[1]);
        lbl_Services1Description3.setText(S1parts[2]);
        lbl_Services1Details3.setText(S1parts[3]);
        String S1D1 = S1parts[4];
        String S1D2 = S1parts[5];
        
        for (String DLine : DoctorList) {
            String[] Dfield = DLine.split("~");
            String FileID = Dfield[0];
            if (S1D1.equals(FileID)) {
                String Email1 = Dfield[5];
                String Name1 = Dfield[3];
                String PhoneNo1 = Dfield[6];
                String ProfilePic1 = Dfield[8];
                String Experience1 = Dfield[13];
                String Qualification1 = Dfield[12];
                String Languages1 = Dfield[14];
                String WorkingDays1 = Dfield[15];
                String ConsultationHours1 = Dfield[16];
                
                lbl_Services1Doctor1Pic8.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic1), 171, 161));
                lbl_Services1Doctor1Name8.setText(Name1);
                lbl_Services1Doctor1Experience8.setText(Experience1);
                lbl_Services1Doctor1Qualification8.setText(Qualification1);
                lbl_Services1Doctor1Languages8.setText(Languages1);
                lbl_Services1Doctor1Email8.setText(Email1);
                lbl_Services1Doctor1WorkingDays8.setText(WorkingDays1);
                lbl_Services1Doctor1ConsultationHours8.setText(ConsultationHours1);
                lbl_Services1Doctor1PhoneNo8.setText(PhoneNo1);
            }
            else if (S1D2.equals(FileID)) {
                String Email2 = Dfield[5];
                String Name2 = Dfield[3];
                String PhoneNo2 = Dfield[6];
                String ProfilePic2 = Dfield[8];
                String Experience2 = Dfield[13];
                String Qualification2 = Dfield[12];
                String Languages2 = Dfield[14];
                String WorkingDays2 = Dfield[15];
                String ConsultationHours2 = Dfield[16];
                
                lbl_Services1Doctor1Pic9.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic2), 171, 161));
                lbl_Services1Doctor1Name9.setText(Name2);
                lbl_Services1Doctor1Experience9.setText(Experience2);
                lbl_Services1Doctor1Qualification9.setText(Qualification2);
                lbl_Services1Doctor1Languages9.setText(Languages2);
                lbl_Services1Doctor1Email9.setText(Email2);
                lbl_Services1Doctor1WorkingDays9.setText(WorkingDays2);
                lbl_Services1Doctor1ConsultationHours9.setText(ConsultationHours2);
                lbl_Services1Doctor1PhoneNo9.setText(PhoneNo2);
            }
            
        }
    }
    
    private void initServicesInfo5() { 
        String Services5 = ServicesList.get(5);
        String[] S1parts = Services5.split("~");
        lbl_Services1Title4.setText(S1parts[1]);
        lbl_Services1Description4.setText(S1parts[2]);
        lbl_Services1Details4.setText(S1parts[3]);
        String S1D1 = S1parts[4];
        String S1D2 = S1parts[5];
        
        for (String DLine : DoctorList) {
            String[] Dfield = DLine.split("~");
            String FileID = Dfield[0];
            if (S1D1.equals(FileID)) {
                String Email1 = Dfield[5];
                String Name1 = Dfield[3];
                String PhoneNo1 = Dfield[6];
                String ProfilePic1 = Dfield[8];
                String Experience1 = Dfield[13];
                String Qualification1 = Dfield[12];
                String Languages1 = Dfield[14];
                String WorkingDays1 = Dfield[15];
                String ConsultationHours1 = Dfield[16];
                
                lbl_Services1Doctor1Pic10.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic1), 171, 161));
                lbl_Services1Doctor1Name10.setText(Name1);
                lbl_Services1Doctor1Experience10.setText(Experience1);
                lbl_Services1Doctor1Qualification10.setText(Qualification1);
                lbl_Services1Doctor1Languages10.setText(Languages1);
                lbl_Services1Doctor1Email10.setText(Email1);
                lbl_Services1Doctor1WorkingDays10.setText(WorkingDays1);
                lbl_Services1Doctor1ConsultationHours10.setText(ConsultationHours1);
                lbl_Services1Doctor1PhoneNo10.setText(PhoneNo1);
            }
            else if (S1D2.equals(FileID)) {
                String Email2 = Dfield[5];
                String Name2 = Dfield[3];
                String PhoneNo2 = Dfield[6];
                String ProfilePic2 = Dfield[8];
                String Experience2 = Dfield[13];
                String Qualification2 = Dfield[12];
                String Languages2 = Dfield[14];
                String WorkingDays2 = Dfield[15];
                String ConsultationHours2 = Dfield[16];
                
                lbl_Services1Doctor1Pic11.setIcon(IconHelper.resizeIcon(IconHelper.getDoctorIcon(ProfilePic2), 171, 161));
                lbl_Services1Doctor1Name11.setText(Name2);
                lbl_Services1Doctor1Experience11.setText(Experience2);
                lbl_Services1Doctor1Qualification11.setText(Qualification2);
                lbl_Services1Doctor1Languages11.setText(Languages2);
                lbl_Services1Doctor1Email11.setText(Email2);
                lbl_Services1Doctor1WorkingDays11.setText(WorkingDays2);
                lbl_Services1Doctor1ConsultationHours11.setText(ConsultationHours2);
                lbl_Services1Doctor1PhoneNo11.setText(PhoneNo2);
            }
            
        }
    }

    private void setupUI() {
        setLocationRelativeTo(null);
        setResizable(false);
        
        lbl_logo.setIcon(IconHelper.resizeIcon(IconHelper.getLogoIcon(), 50, 50));
        
        // Default to show the second tab when opening
        pnl_OurServices.setSelectedIndex(1);

        // Create a custom label for the fake tab title
        JLabel titleLabel = new JLabel("Our Services", SwingConstants.CENTER);
        titleLabel.setPreferredSize(new Dimension(180, 50)); // Width x Height
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28)); // Set font style
        titleLabel.setForeground(Color.BLACK); // Set text color

        // Set the custom label as the component for the first tab
        pnl_OurServices.setTabComponentAt(0, titleLabel);

        // Add a change listener to prevent switching to the fake tab
        pnl_OurServices.addChangeListener(e -> {
            if (pnl_OurServices.getSelectedIndex() == 0) {
                pnl_OurServices.setSelectedIndex(1); // Force switch back to Tab 1
            }
        });

        // set the icon placement ABOVE the title
        pnl_OurServices.putClientProperty("JTabbedPane.tabIconPlacement", SwingConstants.TOP);

        // set tab icon
        pnl_OurServices.setIconAt(1, IconHelper.resizeIcon(IconHelper.getCardiologyIcon(), 60, 60));
        pnl_OurServices.setIconAt(2, IconHelper.resizeIcon(IconHelper.getNeurologyIcon(), 60, 60));
        pnl_OurServices.setIconAt(3, IconHelper.resizeIcon(IconHelper.getOrthopedicsIcon(), 60, 60));
        pnl_OurServices.setIconAt(4, IconHelper.resizeIcon(IconHelper.getPediatricsIcon(), 60, 60));
        pnl_OurServices.setIconAt(5, IconHelper.resizeIcon(IconHelper.getSurgeryIcon(), 60, 60));

        // set tab title
        pnl_OurServices.setTitleAt(1, "Cardiology");
        pnl_OurServices.setTitleAt(2, "Neurology");
        pnl_OurServices.setTitleAt(3, "Orthopedics");
        pnl_OurServices.setTitleAt(4, "Pediatrics");
        pnl_OurServices.setTitleAt(5, "Surgery");

        // Remove the content separator line
        pnl_OurServices.putClientProperty("JTabbedPane.showContentSeparator", false);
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
        btn_home = new javax.swing.JButton();
        btn_services = new javax.swing.JButton();
        btn_VisitorInfo = new javax.swing.JButton();
        btn_programs = new javax.swing.JButton();
        btnAboutUs = new javax.swing.JButton();
        pnl_OurServices = new javax.swing.JTabbedPane();
        pnl_Title = new javax.swing.JPanel();
        pnl_Services1 = new javax.swing.JScrollPane();
        pnl_Scontent = new javax.swing.JPanel();
        lbl_Services1Title = new javax.swing.JLabel();
        lbl_Services1Description = new javax.swing.JLabel();
        lbl_Services1Details = new javax.swing.JLabel();
        pnl_Services1Doctor1 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic = new javax.swing.JLabel();
        lbl_Services1Doctor1Name = new javax.swing.JLabel();
        lbl_Experience = new javax.swing.JLabel();
        lbl_Qualification = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification = new javax.swing.JLabel();
        lbl_Languages = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages = new javax.swing.JLabel();
        lbl_WorkingDays = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays = new javax.swing.JLabel();
        lbl_ConsultationHours = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours = new javax.swing.JLabel();
        lbl_PhoneNo = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo = new javax.swing.JLabel();
        lbl_Email = new javax.swing.JLabel();
        lbl_Services1Doctor1Email = new javax.swing.JLabel();
        lbl_Header2 = new javax.swing.JLabel();
        pnl_Services1Doctor2 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic1 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name1 = new javax.swing.JLabel();
        lbl_Experience1 = new javax.swing.JLabel();
        lbl_Qualification1 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience1 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification1 = new javax.swing.JLabel();
        lbl_Languages1 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages1 = new javax.swing.JLabel();
        lbl_WorkingDays1 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays1 = new javax.swing.JLabel();
        lbl_ConsultationHours1 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours1 = new javax.swing.JLabel();
        lbl_PhoneNo1 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo1 = new javax.swing.JLabel();
        lbl_Email1 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email1 = new javax.swing.JLabel();
        pnl_Services2 = new javax.swing.JScrollPane();
        pnl_Scontent1 = new javax.swing.JPanel();
        lbl_Services1Title1 = new javax.swing.JLabel();
        lbl_Services1Description1 = new javax.swing.JLabel();
        lbl_Services1Details1 = new javax.swing.JLabel();
        pnl_Services1Doctor5 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic4 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name4 = new javax.swing.JLabel();
        lbl_Experience4 = new javax.swing.JLabel();
        lbl_Qualification4 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience4 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification4 = new javax.swing.JLabel();
        lbl_Languages4 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages4 = new javax.swing.JLabel();
        lbl_WorkingDays4 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays4 = new javax.swing.JLabel();
        lbl_ConsultationHours4 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours4 = new javax.swing.JLabel();
        lbl_PhoneNo4 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo4 = new javax.swing.JLabel();
        lbl_Email4 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email4 = new javax.swing.JLabel();
        lbl_Header3 = new javax.swing.JLabel();
        pnl_Services1Doctor6 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic5 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name5 = new javax.swing.JLabel();
        lbl_Experience5 = new javax.swing.JLabel();
        lbl_Qualification5 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience5 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification5 = new javax.swing.JLabel();
        lbl_Languages5 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages5 = new javax.swing.JLabel();
        lbl_WorkingDays5 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays5 = new javax.swing.JLabel();
        lbl_ConsultationHours5 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours5 = new javax.swing.JLabel();
        lbl_PhoneNo5 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo5 = new javax.swing.JLabel();
        lbl_Email5 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email5 = new javax.swing.JLabel();
        pnl_Services3 = new javax.swing.JScrollPane();
        pnl_Scontent2 = new javax.swing.JPanel();
        lbl_Services1Title2 = new javax.swing.JLabel();
        lbl_Services1Description2 = new javax.swing.JLabel();
        lbl_Services1Details2 = new javax.swing.JLabel();
        pnl_Services1Doctor7 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic6 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name6 = new javax.swing.JLabel();
        lbl_Experience6 = new javax.swing.JLabel();
        lbl_Qualification6 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience6 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification6 = new javax.swing.JLabel();
        lbl_Languages6 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages6 = new javax.swing.JLabel();
        lbl_WorkingDays6 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays6 = new javax.swing.JLabel();
        lbl_ConsultationHours6 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours6 = new javax.swing.JLabel();
        lbl_PhoneNo6 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo6 = new javax.swing.JLabel();
        lbl_Email6 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email6 = new javax.swing.JLabel();
        lbl_Header4 = new javax.swing.JLabel();
        pnl_Services1Doctor8 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic7 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name7 = new javax.swing.JLabel();
        lbl_Experience7 = new javax.swing.JLabel();
        lbl_Qualification7 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience7 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification7 = new javax.swing.JLabel();
        lbl_Languages7 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages7 = new javax.swing.JLabel();
        lbl_WorkingDays7 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays7 = new javax.swing.JLabel();
        lbl_ConsultationHours7 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours7 = new javax.swing.JLabel();
        lbl_PhoneNo7 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo7 = new javax.swing.JLabel();
        lbl_Email7 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email7 = new javax.swing.JLabel();
        pnl_Services4 = new javax.swing.JScrollPane();
        pnl_Scontent3 = new javax.swing.JPanel();
        lbl_Services1Title3 = new javax.swing.JLabel();
        lbl_Services1Description3 = new javax.swing.JLabel();
        lbl_Services1Details3 = new javax.swing.JLabel();
        pnl_Services1Doctor9 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic8 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name8 = new javax.swing.JLabel();
        lbl_Experience8 = new javax.swing.JLabel();
        lbl_Qualification8 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience8 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification8 = new javax.swing.JLabel();
        lbl_Languages8 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages8 = new javax.swing.JLabel();
        lbl_WorkingDays8 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays8 = new javax.swing.JLabel();
        lbl_ConsultationHours8 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours8 = new javax.swing.JLabel();
        lbl_PhoneNo8 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo8 = new javax.swing.JLabel();
        lbl_Email8 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email8 = new javax.swing.JLabel();
        lbl_Header5 = new javax.swing.JLabel();
        pnl_Services1Doctor10 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic9 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name9 = new javax.swing.JLabel();
        lbl_Experience9 = new javax.swing.JLabel();
        lbl_Qualification9 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience9 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification9 = new javax.swing.JLabel();
        lbl_Languages9 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages9 = new javax.swing.JLabel();
        lbl_WorkingDays9 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays9 = new javax.swing.JLabel();
        lbl_ConsultationHours9 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours9 = new javax.swing.JLabel();
        lbl_PhoneNo9 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo9 = new javax.swing.JLabel();
        lbl_Email9 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email9 = new javax.swing.JLabel();
        pnl_Services5 = new javax.swing.JScrollPane();
        pnl_Scontent4 = new javax.swing.JPanel();
        lbl_Services1Title4 = new javax.swing.JLabel();
        lbl_Services1Description4 = new javax.swing.JLabel();
        lbl_Services1Details4 = new javax.swing.JLabel();
        pnl_Services1Doctor11 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic10 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name10 = new javax.swing.JLabel();
        lbl_Experience10 = new javax.swing.JLabel();
        lbl_Qualification10 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience10 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification10 = new javax.swing.JLabel();
        lbl_Languages10 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages10 = new javax.swing.JLabel();
        lbl_WorkingDays10 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays10 = new javax.swing.JLabel();
        lbl_ConsultationHours10 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours10 = new javax.swing.JLabel();
        lbl_PhoneNo10 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo10 = new javax.swing.JLabel();
        lbl_Email10 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email10 = new javax.swing.JLabel();
        lbl_Header6 = new javax.swing.JLabel();
        pnl_Services1Doctor12 = new javax.swing.JPanel();
        lbl_Services1Doctor1Pic11 = new javax.swing.JLabel();
        lbl_Services1Doctor1Name11 = new javax.swing.JLabel();
        lbl_Experience11 = new javax.swing.JLabel();
        lbl_Qualification11 = new javax.swing.JLabel();
        lbl_Services1Doctor1Experience11 = new javax.swing.JLabel();
        lbl_Services1Doctor1Qualification11 = new javax.swing.JLabel();
        lbl_Languages11 = new javax.swing.JLabel();
        lbl_Services1Doctor1Languages11 = new javax.swing.JLabel();
        lbl_WorkingDays11 = new javax.swing.JLabel();
        lbl_Services1Doctor1WorkingDays11 = new javax.swing.JLabel();
        lbl_ConsultationHours11 = new javax.swing.JLabel();
        lbl_Services1Doctor1ConsultationHours11 = new javax.swing.JLabel();
        lbl_PhoneNo11 = new javax.swing.JLabel();
        lbl_Services1Doctor1PhoneNo11 = new javax.swing.JLabel();
        lbl_Email11 = new javax.swing.JLabel();
        lbl_Services1Doctor1Email11 = new javax.swing.JLabel();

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
        lbl_path.setText("Page 2 of 5: Services");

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
        btn_services.setForeground(new java.awt.Color(66, 142, 206));
        btn_services.setText("<html><u>Services</u></html>");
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
        btnAboutUs.setText("About Us");
        btnAboutUs.setBorder(null);
        btnAboutUs.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAboutUs.setOpaque(true);
        btnAboutUs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAboutUsActionPerformed(evt);
            }
        });

        pnl_OurServices.setBackground(new java.awt.Color(255, 255, 255));
        pnl_OurServices.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        pnl_OurServices.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnl_OurServices.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pnl_OurServices.setMaximumSize(new java.awt.Dimension(926, 556));
        pnl_OurServices.setMinimumSize(new java.awt.Dimension(926, 556));
        pnl_OurServices.setPreferredSize(new java.awt.Dimension(926, 556));

        javax.swing.GroupLayout pnl_TitleLayout = new javax.swing.GroupLayout(pnl_Title);
        pnl_Title.setLayout(pnl_TitleLayout);
        pnl_TitleLayout.setHorizontalGroup(
            pnl_TitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 812, Short.MAX_VALUE)
        );
        pnl_TitleLayout.setVerticalGroup(
            pnl_TitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 556, Short.MAX_VALUE)
        );

        pnl_OurServices.addTab("Our Services", pnl_Title);

        pnl_Services1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Services1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Services1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_Services1.setPreferredSize(new java.awt.Dimension(712, 556));
        pnl_Services1.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Scontent.setBackground(new java.awt.Color(255, 255, 255));
        pnl_Scontent.setFocusable(false);
        pnl_Scontent.setPreferredSize(new java.awt.Dimension(690, 800));

        lbl_Services1Title.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lbl_Services1Title.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Title.setText("Cardiology");
        lbl_Services1Title.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Description.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Description.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Description.setText("<html>Comprehensive heart care including diagnostics, treatment, and preventive cardiology services.</html>");
        lbl_Services1Description.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Details.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Details.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Details.setText("<html> Our cardiology department offers comprehensive heart care services including:<br> - Echocardiography<br> - Electrocardiogram (ECG/EKG)<br> - Cardiac Catheterization<br> - Coronary Angioplasty<br> - Pacemaker Implantation<br> - Cardiac Rehabilitation </html>");
        lbl_Services1Details.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        pnl_Services1Doctor1.setBackground(java.awt.Color.white);
        pnl_Services1Doctor1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor1.setOpaque(false);

        lbl_Services1Doctor1Pic.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience.setText("Experience");
        lbl_Experience.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification.setText("Qualification");
        lbl_Qualification.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience.setText("15 years");
        lbl_Services1Doctor1Experience.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages.setText("Languages");
        lbl_Languages.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages.setText("English, Mandarin");
        lbl_Services1Doctor1Languages.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays.setText("Working Days");
        lbl_WorkingDays.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours.setText("Consultation Hours");
        lbl_ConsultationHours.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo.setText("Phone No.");
        lbl_PhoneNo.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo.setText("01117382732");
        lbl_Services1Doctor1PhoneNo.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email.setText("Email Address:");
        lbl_Email.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor1Layout = new javax.swing.GroupLayout(pnl_Services1Doctor1);
        pnl_Services1Doctor1.setLayout(pnl_Services1Doctor1Layout);
        pnl_Services1Doctor1Layout.setHorizontalGroup(
            pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                        .addComponent(lbl_Email)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience)
                            .addComponent(lbl_Services1Doctor1Experience)
                            .addComponent(lbl_Qualification)
                            .addComponent(lbl_Services1Doctor1Qualification)
                            .addComponent(lbl_Languages)
                            .addComponent(lbl_Services1Doctor1Languages))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo)
                            .addComponent(lbl_PhoneNo)
                            .addComponent(lbl_Services1Doctor1ConsultationHours)
                            .addComponent(lbl_ConsultationHours)
                            .addComponent(lbl_Services1Doctor1WorkingDays)
                            .addComponent(lbl_WorkingDays))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor1Layout.setVerticalGroup(
            pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email)
                            .addComponent(lbl_Services1Doctor1Email)))
                    .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                        .addComponent(lbl_Experience)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages))
                    .addGroup(pnl_Services1Doctor1Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lbl_Header2.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_Header2.setText("Our Specialist Doctors");

        pnl_Services1Doctor2.setBackground(java.awt.Color.white);
        pnl_Services1Doctor2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor2.setOpaque(false);

        lbl_Services1Doctor1Pic1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name1.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience1.setText("Experience");
        lbl_Experience1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification1.setText("Qualification");
        lbl_Qualification1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience1.setText("15 years");
        lbl_Services1Doctor1Experience1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification1.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages1.setText("Languages");
        lbl_Languages1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages1.setText("English, Mandarin");
        lbl_Services1Doctor1Languages1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays1.setText("Working Days");
        lbl_WorkingDays1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays1.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours1.setText("Consultation Hours");
        lbl_ConsultationHours1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours1.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo1.setText("Phone No.");
        lbl_PhoneNo1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo1.setText("01117382732");
        lbl_Services1Doctor1PhoneNo1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email1.setText("Email Address:");
        lbl_Email1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email1.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor2Layout = new javax.swing.GroupLayout(pnl_Services1Doctor2);
        pnl_Services1Doctor2.setLayout(pnl_Services1Doctor2Layout);
        pnl_Services1Doctor2Layout.setHorizontalGroup(
            pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name1, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                        .addComponent(lbl_Email1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email1)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience1)
                            .addComponent(lbl_Services1Doctor1Experience1)
                            .addComponent(lbl_Qualification1)
                            .addComponent(lbl_Services1Doctor1Qualification1)
                            .addComponent(lbl_Languages1)
                            .addComponent(lbl_Services1Doctor1Languages1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo1)
                            .addComponent(lbl_PhoneNo1)
                            .addComponent(lbl_Services1Doctor1ConsultationHours1)
                            .addComponent(lbl_ConsultationHours1)
                            .addComponent(lbl_Services1Doctor1WorkingDays1)
                            .addComponent(lbl_WorkingDays1))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor2Layout.setVerticalGroup(
            pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo1)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email1)
                            .addComponent(lbl_Services1Doctor1Email1)))
                    .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                        .addComponent(lbl_Experience1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages1))
                    .addGroup(pnl_Services1Doctor2Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic1, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name1)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_ScontentLayout = new javax.swing.GroupLayout(pnl_Scontent);
        pnl_Scontent.setLayout(pnl_ScontentLayout);
        pnl_ScontentLayout.setHorizontalGroup(
            pnl_ScontentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_ScontentLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(pnl_ScontentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Services1Details)
                    .addGroup(pnl_ScontentLayout.createSequentialGroup()
                        .addGroup(pnl_ScontentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_Services1Doctor2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Header2)
                            .addComponent(lbl_Services1Title, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Services1Description, javax.swing.GroupLayout.PREFERRED_SIZE, 512, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnl_Services1Doctor1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 119, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_ScontentLayout.setVerticalGroup(
            pnl_ScontentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_ScontentLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lbl_Services1Title)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_Services1Description, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_Services1Details, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Header2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_Services1Doctor1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_Services1Doctor2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        pnl_Services1.setViewportView(pnl_Scontent);

        pnl_OurServices.addTab("tab7", pnl_Services1);

        pnl_Services2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Services2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Services2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_Services2.setPreferredSize(new java.awt.Dimension(712, 556));
        pnl_Services1.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Scontent1.setBackground(new java.awt.Color(255, 255, 255));
        pnl_Scontent1.setFocusable(false);
        pnl_Scontent1.setPreferredSize(new java.awt.Dimension(690, 800));

        lbl_Services1Title1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lbl_Services1Title1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Title1.setText("Cardiology");
        lbl_Services1Title1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Description1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Description1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Description1.setText("<html>Comprehensive heart care including diagnostics, treatment, and preventive cardiology services.</html>");
        lbl_Services1Description1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Details1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Details1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Details1.setText("<html> Our cardiology department offers comprehensive heart care services including:<br> - Echocardiography<br> - Electrocardiogram (ECG/EKG)<br> - Cardiac Catheterization<br> - Coronary Angioplasty<br> - Pacemaker Implantation<br> - Cardiac Rehabilitation </html>");
        lbl_Services1Details1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        pnl_Services1Doctor5.setBackground(java.awt.Color.white);
        pnl_Services1Doctor5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor5.setOpaque(false);

        lbl_Services1Doctor1Pic4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name4.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience4.setText("Experience");
        lbl_Experience4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification4.setText("Qualification");
        lbl_Qualification4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience4.setText("15 years");
        lbl_Services1Doctor1Experience4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification4.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages4.setText("Languages");
        lbl_Languages4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages4.setText("English, Mandarin");
        lbl_Services1Doctor1Languages4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays4.setText("Working Days");
        lbl_WorkingDays4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays4.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours4.setText("Consultation Hours");
        lbl_ConsultationHours4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours4.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo4.setText("Phone No.");
        lbl_PhoneNo4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo4.setText("01117382732");
        lbl_Services1Doctor1PhoneNo4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email4.setText("Email Address:");
        lbl_Email4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email4.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor5Layout = new javax.swing.GroupLayout(pnl_Services1Doctor5);
        pnl_Services1Doctor5.setLayout(pnl_Services1Doctor5Layout);
        pnl_Services1Doctor5Layout.setHorizontalGroup(
            pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic4, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name4, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                        .addComponent(lbl_Email4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email4)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience4)
                            .addComponent(lbl_Services1Doctor1Experience4)
                            .addComponent(lbl_Qualification4)
                            .addComponent(lbl_Services1Doctor1Qualification4)
                            .addComponent(lbl_Languages4)
                            .addComponent(lbl_Services1Doctor1Languages4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo4)
                            .addComponent(lbl_PhoneNo4)
                            .addComponent(lbl_Services1Doctor1ConsultationHours4)
                            .addComponent(lbl_ConsultationHours4)
                            .addComponent(lbl_Services1Doctor1WorkingDays4)
                            .addComponent(lbl_WorkingDays4))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor5Layout.setVerticalGroup(
            pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo4)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email4)
                            .addComponent(lbl_Services1Doctor1Email4)))
                    .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                        .addComponent(lbl_Experience4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages4))
                    .addGroup(pnl_Services1Doctor5Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic4, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name4)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lbl_Header3.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_Header3.setText("Our Specialist Doctors");

        pnl_Services1Doctor6.setBackground(java.awt.Color.white);
        pnl_Services1Doctor6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor6.setOpaque(false);

        lbl_Services1Doctor1Pic5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name5.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience5.setText("Experience");
        lbl_Experience5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification5.setText("Qualification");
        lbl_Qualification5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience5.setText("15 years");
        lbl_Services1Doctor1Experience5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification5.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages5.setText("Languages");
        lbl_Languages5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages5.setText("English, Mandarin");
        lbl_Services1Doctor1Languages5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays5.setText("Working Days");
        lbl_WorkingDays5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays5.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours5.setText("Consultation Hours");
        lbl_ConsultationHours5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours5.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo5.setText("Phone No.");
        lbl_PhoneNo5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo5.setText("01117382732");
        lbl_Services1Doctor1PhoneNo5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email5.setText("Email Address:");
        lbl_Email5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email5.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email5.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor6Layout = new javax.swing.GroupLayout(pnl_Services1Doctor6);
        pnl_Services1Doctor6.setLayout(pnl_Services1Doctor6Layout);
        pnl_Services1Doctor6Layout.setHorizontalGroup(
            pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic5, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name5, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                        .addComponent(lbl_Email5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email5)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience5)
                            .addComponent(lbl_Services1Doctor1Experience5)
                            .addComponent(lbl_Qualification5)
                            .addComponent(lbl_Services1Doctor1Qualification5)
                            .addComponent(lbl_Languages5)
                            .addComponent(lbl_Services1Doctor1Languages5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo5)
                            .addComponent(lbl_PhoneNo5)
                            .addComponent(lbl_Services1Doctor1ConsultationHours5)
                            .addComponent(lbl_ConsultationHours5)
                            .addComponent(lbl_Services1Doctor1WorkingDays5)
                            .addComponent(lbl_WorkingDays5))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor6Layout.setVerticalGroup(
            pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo5)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email5)
                            .addComponent(lbl_Services1Doctor1Email5)))
                    .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                        .addComponent(lbl_Experience5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages5))
                    .addGroup(pnl_Services1Doctor6Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic5, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name5)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_Scontent1Layout = new javax.swing.GroupLayout(pnl_Scontent1);
        pnl_Scontent1.setLayout(pnl_Scontent1Layout);
        pnl_Scontent1Layout.setHorizontalGroup(
            pnl_Scontent1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(pnl_Scontent1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Services1Details1)
                    .addGroup(pnl_Scontent1Layout.createSequentialGroup()
                        .addGroup(pnl_Scontent1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_Services1Doctor6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Header3)
                            .addComponent(lbl_Services1Title1, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Services1Description1, javax.swing.GroupLayout.PREFERRED_SIZE, 512, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnl_Services1Doctor5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 119, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_Scontent1Layout.setVerticalGroup(
            pnl_Scontent1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lbl_Services1Title1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_Services1Description1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_Services1Details1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Header3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_Services1Doctor5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_Services1Doctor6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        pnl_Services2.setViewportView(pnl_Scontent1);

        pnl_OurServices.addTab("tab7", pnl_Services2);

        pnl_Services3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Services3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Services3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_Services3.setPreferredSize(new java.awt.Dimension(712, 556));
        pnl_Services1.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Scontent2.setBackground(new java.awt.Color(255, 255, 255));
        pnl_Scontent2.setFocusable(false);
        pnl_Scontent2.setPreferredSize(new java.awt.Dimension(690, 800));

        lbl_Services1Title2.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lbl_Services1Title2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Title2.setText("Cardiology");
        lbl_Services1Title2.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Description2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Description2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Description2.setText("<html>Comprehensive heart care including diagnostics, treatment, and preventive cardiology services.</html>");
        lbl_Services1Description2.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Details2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Details2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Details2.setText("<html> Our cardiology department offers comprehensive heart care services including:<br> - Echocardiography<br> - Electrocardiogram (ECG/EKG)<br> - Cardiac Catheterization<br> - Coronary Angioplasty<br> - Pacemaker Implantation<br> - Cardiac Rehabilitation </html>");
        lbl_Services1Details2.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        pnl_Services1Doctor7.setBackground(java.awt.Color.white);
        pnl_Services1Doctor7.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor7.setOpaque(false);

        lbl_Services1Doctor1Pic6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name6.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience6.setText("Experience");
        lbl_Experience6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification6.setText("Qualification");
        lbl_Qualification6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience6.setText("15 years");
        lbl_Services1Doctor1Experience6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification6.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages6.setText("Languages");
        lbl_Languages6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages6.setText("English, Mandarin");
        lbl_Services1Doctor1Languages6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays6.setText("Working Days");
        lbl_WorkingDays6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays6.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours6.setText("Consultation Hours");
        lbl_ConsultationHours6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours6.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo6.setText("Phone No.");
        lbl_PhoneNo6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo6.setText("01117382732");
        lbl_Services1Doctor1PhoneNo6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email6.setText("Email Address:");
        lbl_Email6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email6.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email6.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor7Layout = new javax.swing.GroupLayout(pnl_Services1Doctor7);
        pnl_Services1Doctor7.setLayout(pnl_Services1Doctor7Layout);
        pnl_Services1Doctor7Layout.setHorizontalGroup(
            pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic6, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name6, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                        .addComponent(lbl_Email6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email6)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience6)
                            .addComponent(lbl_Services1Doctor1Experience6)
                            .addComponent(lbl_Qualification6)
                            .addComponent(lbl_Services1Doctor1Qualification6)
                            .addComponent(lbl_Languages6)
                            .addComponent(lbl_Services1Doctor1Languages6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo6)
                            .addComponent(lbl_PhoneNo6)
                            .addComponent(lbl_Services1Doctor1ConsultationHours6)
                            .addComponent(lbl_ConsultationHours6)
                            .addComponent(lbl_Services1Doctor1WorkingDays6)
                            .addComponent(lbl_WorkingDays6))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor7Layout.setVerticalGroup(
            pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo6)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email6)
                            .addComponent(lbl_Services1Doctor1Email6)))
                    .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                        .addComponent(lbl_Experience6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages6))
                    .addGroup(pnl_Services1Doctor7Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic6, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name6)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lbl_Header4.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_Header4.setText("Our Specialist Doctors");

        pnl_Services1Doctor8.setBackground(java.awt.Color.white);
        pnl_Services1Doctor8.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor8.setOpaque(false);

        lbl_Services1Doctor1Pic7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name7.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience7.setText("Experience");
        lbl_Experience7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification7.setText("Qualification");
        lbl_Qualification7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience7.setText("15 years");
        lbl_Services1Doctor1Experience7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification7.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages7.setText("Languages");
        lbl_Languages7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages7.setText("English, Mandarin");
        lbl_Services1Doctor1Languages7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays7.setText("Working Days");
        lbl_WorkingDays7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays7.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours7.setText("Consultation Hours");
        lbl_ConsultationHours7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours7.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo7.setText("Phone No.");
        lbl_PhoneNo7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo7.setText("01117382732");
        lbl_Services1Doctor1PhoneNo7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email7.setText("Email Address:");
        lbl_Email7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email7.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email7.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor8Layout = new javax.swing.GroupLayout(pnl_Services1Doctor8);
        pnl_Services1Doctor8.setLayout(pnl_Services1Doctor8Layout);
        pnl_Services1Doctor8Layout.setHorizontalGroup(
            pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic7, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name7, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                        .addComponent(lbl_Email7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email7)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience7)
                            .addComponent(lbl_Services1Doctor1Experience7)
                            .addComponent(lbl_Qualification7)
                            .addComponent(lbl_Services1Doctor1Qualification7)
                            .addComponent(lbl_Languages7)
                            .addComponent(lbl_Services1Doctor1Languages7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo7)
                            .addComponent(lbl_PhoneNo7)
                            .addComponent(lbl_Services1Doctor1ConsultationHours7)
                            .addComponent(lbl_ConsultationHours7)
                            .addComponent(lbl_Services1Doctor1WorkingDays7)
                            .addComponent(lbl_WorkingDays7))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor8Layout.setVerticalGroup(
            pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo7)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email7)
                            .addComponent(lbl_Services1Doctor1Email7)))
                    .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                        .addComponent(lbl_Experience7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages7))
                    .addGroup(pnl_Services1Doctor8Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic7, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name7)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_Scontent2Layout = new javax.swing.GroupLayout(pnl_Scontent2);
        pnl_Scontent2.setLayout(pnl_Scontent2Layout);
        pnl_Scontent2Layout.setHorizontalGroup(
            pnl_Scontent2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(pnl_Scontent2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Services1Details2)
                    .addGroup(pnl_Scontent2Layout.createSequentialGroup()
                        .addGroup(pnl_Scontent2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_Services1Doctor8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Header4)
                            .addComponent(lbl_Services1Title2, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Services1Description2, javax.swing.GroupLayout.PREFERRED_SIZE, 512, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnl_Services1Doctor7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 119, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_Scontent2Layout.setVerticalGroup(
            pnl_Scontent2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lbl_Services1Title2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_Services1Description2, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_Services1Details2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Header4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_Services1Doctor7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_Services1Doctor8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        pnl_Services3.setViewportView(pnl_Scontent2);

        pnl_OurServices.addTab("tab7", pnl_Services3);

        pnl_Services4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Services4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Services4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_Services4.setPreferredSize(new java.awt.Dimension(712, 556));
        pnl_Services1.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Scontent3.setBackground(new java.awt.Color(255, 255, 255));
        pnl_Scontent3.setFocusable(false);
        pnl_Scontent3.setPreferredSize(new java.awt.Dimension(690, 800));

        lbl_Services1Title3.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lbl_Services1Title3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Title3.setText("Cardiology");
        lbl_Services1Title3.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Description3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Description3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Description3.setText("<html>Comprehensive heart care including diagnostics, treatment, and preventive cardiology services.</html>");
        lbl_Services1Description3.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Details3.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Details3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Details3.setText("<html> Our cardiology department offers comprehensive heart care services including:<br> - Echocardiography<br> - Electrocardiogram (ECG/EKG)<br> - Cardiac Catheterization<br> - Coronary Angioplasty<br> - Pacemaker Implantation<br> - Cardiac Rehabilitation </html>");
        lbl_Services1Details3.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        pnl_Services1Doctor9.setBackground(java.awt.Color.white);
        pnl_Services1Doctor9.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor9.setOpaque(false);

        lbl_Services1Doctor1Pic8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name8.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience8.setText("Experience");
        lbl_Experience8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification8.setText("Qualification");
        lbl_Qualification8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience8.setText("15 years");
        lbl_Services1Doctor1Experience8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification8.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages8.setText("Languages");
        lbl_Languages8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages8.setText("English, Mandarin");
        lbl_Services1Doctor1Languages8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays8.setText("Working Days");
        lbl_WorkingDays8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays8.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours8.setText("Consultation Hours");
        lbl_ConsultationHours8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours8.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo8.setText("Phone No.");
        lbl_PhoneNo8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo8.setText("01117382732");
        lbl_Services1Doctor1PhoneNo8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email8.setText("Email Address:");
        lbl_Email8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email8.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email8.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor9Layout = new javax.swing.GroupLayout(pnl_Services1Doctor9);
        pnl_Services1Doctor9.setLayout(pnl_Services1Doctor9Layout);
        pnl_Services1Doctor9Layout.setHorizontalGroup(
            pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic8, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name8, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                        .addComponent(lbl_Email8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email8)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience8)
                            .addComponent(lbl_Services1Doctor1Experience8)
                            .addComponent(lbl_Qualification8)
                            .addComponent(lbl_Services1Doctor1Qualification8)
                            .addComponent(lbl_Languages8)
                            .addComponent(lbl_Services1Doctor1Languages8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo8)
                            .addComponent(lbl_PhoneNo8)
                            .addComponent(lbl_Services1Doctor1ConsultationHours8)
                            .addComponent(lbl_ConsultationHours8)
                            .addComponent(lbl_Services1Doctor1WorkingDays8)
                            .addComponent(lbl_WorkingDays8))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor9Layout.setVerticalGroup(
            pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo8)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email8)
                            .addComponent(lbl_Services1Doctor1Email8)))
                    .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                        .addComponent(lbl_Experience8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages8))
                    .addGroup(pnl_Services1Doctor9Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic8, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name8)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lbl_Header5.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_Header5.setText("Our Specialist Doctors");

        pnl_Services1Doctor10.setBackground(java.awt.Color.white);
        pnl_Services1Doctor10.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor10.setOpaque(false);

        lbl_Services1Doctor1Pic9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name9.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience9.setText("Experience");
        lbl_Experience9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification9.setText("Qualification");
        lbl_Qualification9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience9.setText("15 years");
        lbl_Services1Doctor1Experience9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification9.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages9.setText("Languages");
        lbl_Languages9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages9.setText("English, Mandarin");
        lbl_Services1Doctor1Languages9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays9.setText("Working Days");
        lbl_WorkingDays9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays9.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours9.setText("Consultation Hours");
        lbl_ConsultationHours9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours9.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo9.setText("Phone No.");
        lbl_PhoneNo9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo9.setText("01117382732");
        lbl_Services1Doctor1PhoneNo9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email9.setText("Email Address:");
        lbl_Email9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email9.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email9.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor10Layout = new javax.swing.GroupLayout(pnl_Services1Doctor10);
        pnl_Services1Doctor10.setLayout(pnl_Services1Doctor10Layout);
        pnl_Services1Doctor10Layout.setHorizontalGroup(
            pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic9, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name9, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                        .addComponent(lbl_Email9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email9)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience9)
                            .addComponent(lbl_Services1Doctor1Experience9)
                            .addComponent(lbl_Qualification9)
                            .addComponent(lbl_Services1Doctor1Qualification9)
                            .addComponent(lbl_Languages9)
                            .addComponent(lbl_Services1Doctor1Languages9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo9)
                            .addComponent(lbl_PhoneNo9)
                            .addComponent(lbl_Services1Doctor1ConsultationHours9)
                            .addComponent(lbl_ConsultationHours9)
                            .addComponent(lbl_Services1Doctor1WorkingDays9)
                            .addComponent(lbl_WorkingDays9))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor10Layout.setVerticalGroup(
            pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo9)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email9)
                            .addComponent(lbl_Services1Doctor1Email9)))
                    .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                        .addComponent(lbl_Experience9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages9))
                    .addGroup(pnl_Services1Doctor10Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic9, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name9)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_Scontent3Layout = new javax.swing.GroupLayout(pnl_Scontent3);
        pnl_Scontent3.setLayout(pnl_Scontent3Layout);
        pnl_Scontent3Layout.setHorizontalGroup(
            pnl_Scontent3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent3Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(pnl_Scontent3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Services1Details3)
                    .addGroup(pnl_Scontent3Layout.createSequentialGroup()
                        .addGroup(pnl_Scontent3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_Services1Doctor10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Header5)
                            .addComponent(lbl_Services1Title3, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Services1Description3, javax.swing.GroupLayout.PREFERRED_SIZE, 512, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnl_Services1Doctor9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 119, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_Scontent3Layout.setVerticalGroup(
            pnl_Scontent3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lbl_Services1Title3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_Services1Description3, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_Services1Details3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Header5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_Services1Doctor9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_Services1Doctor10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        pnl_Services4.setViewportView(pnl_Scontent3);

        pnl_OurServices.addTab("tab7", pnl_Services4);

        pnl_Services5.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pnl_Services5.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        pnl_Services5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnl_Services5.setPreferredSize(new java.awt.Dimension(712, 556));
        pnl_Services1.putClientProperty("FlatLaf.style", "arc: 30;");

        pnl_Scontent4.setBackground(new java.awt.Color(255, 255, 255));
        pnl_Scontent4.setFocusable(false);
        pnl_Scontent4.setPreferredSize(new java.awt.Dimension(690, 800));

        lbl_Services1Title4.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lbl_Services1Title4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Title4.setText("Cardiology");
        lbl_Services1Title4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Description4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Description4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Description4.setText("<html>Comprehensive heart care including diagnostics, treatment, and preventive cardiology services.</html>");
        lbl_Services1Description4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Details4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Services1Details4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Details4.setText("<html> Our cardiology department offers comprehensive heart care services including:<br> - Echocardiography<br> - Electrocardiogram (ECG/EKG)<br> - Cardiac Catheterization<br> - Coronary Angioplasty<br> - Pacemaker Implantation<br> - Cardiac Rehabilitation </html>");
        lbl_Services1Details4.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        pnl_Services1Doctor11.setBackground(java.awt.Color.white);
        pnl_Services1Doctor11.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor11.setOpaque(false);

        lbl_Services1Doctor1Pic10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name10.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience10.setText("Experience");
        lbl_Experience10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification10.setText("Qualification");
        lbl_Qualification10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience10.setText("15 years");
        lbl_Services1Doctor1Experience10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification10.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages10.setText("Languages");
        lbl_Languages10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages10.setText("English, Mandarin");
        lbl_Services1Doctor1Languages10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays10.setText("Working Days");
        lbl_WorkingDays10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays10.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours10.setText("Consultation Hours");
        lbl_ConsultationHours10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours10.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo10.setText("Phone No.");
        lbl_PhoneNo10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo10.setText("01117382732");
        lbl_Services1Doctor1PhoneNo10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email10.setText("Email Address:");
        lbl_Email10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email10.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email10.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor11Layout = new javax.swing.GroupLayout(pnl_Services1Doctor11);
        pnl_Services1Doctor11.setLayout(pnl_Services1Doctor11Layout);
        pnl_Services1Doctor11Layout.setHorizontalGroup(
            pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic10, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name10, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                        .addComponent(lbl_Email10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email10)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience10)
                            .addComponent(lbl_Services1Doctor1Experience10)
                            .addComponent(lbl_Qualification10)
                            .addComponent(lbl_Services1Doctor1Qualification10)
                            .addComponent(lbl_Languages10)
                            .addComponent(lbl_Services1Doctor1Languages10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo10)
                            .addComponent(lbl_PhoneNo10)
                            .addComponent(lbl_Services1Doctor1ConsultationHours10)
                            .addComponent(lbl_ConsultationHours10)
                            .addComponent(lbl_Services1Doctor1WorkingDays10)
                            .addComponent(lbl_WorkingDays10))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor11Layout.setVerticalGroup(
            pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo10)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email10)
                            .addComponent(lbl_Services1Doctor1Email10)))
                    .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                        .addComponent(lbl_Experience10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages10))
                    .addGroup(pnl_Services1Doctor11Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic10, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name10)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lbl_Header6.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_Header6.setText("Our Specialist Doctors");

        pnl_Services1Doctor12.setBackground(java.awt.Color.white);
        pnl_Services1Doctor12.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        pnl_Services1Doctor12.setOpaque(false);

        lbl_Services1Doctor1Pic11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lbl_Services1Doctor1Name11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Services1Doctor1Name11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Services1Doctor1Name11.setText("Khoo Lay Bin");
        lbl_Services1Doctor1Name11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Experience11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Experience11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Experience11.setText("Experience");
        lbl_Experience11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Qualification11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Qualification11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Qualification11.setText("Qualification");
        lbl_Qualification11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Experience11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Experience11.setText("15 years");
        lbl_Services1Doctor1Experience11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Qualification11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Qualification11.setText("MBBS, MS (Ophthalmology)");
        lbl_Services1Doctor1Qualification11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Languages11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Languages11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Languages11.setText("Languages");
        lbl_Languages11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Languages11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Languages11.setText("English, Mandarin");
        lbl_Services1Doctor1Languages11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_WorkingDays11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_WorkingDays11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_WorkingDays11.setText("Working Days");
        lbl_WorkingDays11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1WorkingDays11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1WorkingDays11.setText("Mon-Fri");
        lbl_Services1Doctor1WorkingDays11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_ConsultationHours11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_ConsultationHours11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_ConsultationHours11.setText("Consultation Hours");
        lbl_ConsultationHours11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1ConsultationHours11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1ConsultationHours11.setText("09:00-17:00");
        lbl_Services1Doctor1ConsultationHours11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_PhoneNo11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_PhoneNo11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_PhoneNo11.setText("Phone No.");
        lbl_PhoneNo11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1PhoneNo11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1PhoneNo11.setText("01117382732");
        lbl_Services1Doctor1PhoneNo11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Email11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbl_Email11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Email11.setText("Email Address:");
        lbl_Email11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        lbl_Services1Doctor1Email11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_Services1Doctor1Email11.setText("Aaronkhoolb@gmail.com");
        lbl_Services1Doctor1Email11.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout pnl_Services1Doctor12Layout = new javax.swing.GroupLayout(pnl_Services1Doctor12);
        pnl_Services1Doctor12.setLayout(pnl_Services1Doctor12Layout);
        pnl_Services1Doctor12Layout.setHorizontalGroup(
            pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                .addGroup(pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(lbl_Services1Doctor1Pic11, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lbl_Services1Doctor1Name11, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                        .addComponent(lbl_Email11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Email11)
                        .addGap(173, 173, 173))
                    .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                        .addGroup(pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Experience11)
                            .addComponent(lbl_Services1Doctor1Experience11)
                            .addComponent(lbl_Qualification11)
                            .addComponent(lbl_Services1Doctor1Qualification11)
                            .addComponent(lbl_Languages11)
                            .addComponent(lbl_Services1Doctor1Languages11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_Services1Doctor1PhoneNo11)
                            .addComponent(lbl_PhoneNo11)
                            .addComponent(lbl_Services1Doctor1ConsultationHours11)
                            .addComponent(lbl_ConsultationHours11)
                            .addComponent(lbl_Services1Doctor1WorkingDays11)
                            .addComponent(lbl_WorkingDays11))
                        .addGap(42, 42, 42))))
        );
        pnl_Services1Doctor12Layout.setVerticalGroup(
            pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                        .addComponent(lbl_WorkingDays11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1WorkingDays11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_ConsultationHours11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1ConsultationHours11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_PhoneNo11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1PhoneNo11)
                        .addGap(17, 17, 17)
                        .addGroup(pnl_Services1Doctor12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_Email11)
                            .addComponent(lbl_Services1Doctor1Email11)))
                    .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                        .addComponent(lbl_Experience11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Experience11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Qualification11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Qualification11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_Languages11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Languages11))
                    .addGroup(pnl_Services1Doctor12Layout.createSequentialGroup()
                        .addComponent(lbl_Services1Doctor1Pic11, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_Services1Doctor1Name11)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_Scontent4Layout = new javax.swing.GroupLayout(pnl_Scontent4);
        pnl_Scontent4.setLayout(pnl_Scontent4Layout);
        pnl_Scontent4Layout.setHorizontalGroup(
            pnl_Scontent4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent4Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(pnl_Scontent4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_Services1Details4)
                    .addGroup(pnl_Scontent4Layout.createSequentialGroup()
                        .addGroup(pnl_Scontent4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnl_Services1Doctor12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Header6)
                            .addComponent(lbl_Services1Title4, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_Services1Description4, javax.swing.GroupLayout.PREFERRED_SIZE, 512, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnl_Services1Doctor11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 119, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnl_Scontent4Layout.setVerticalGroup(
            pnl_Scontent4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_Scontent4Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lbl_Services1Title4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_Services1Description4, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Services1Details4, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_Header6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_Services1Doctor11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnl_Services1Doctor12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnl_Services5.setViewportView(pnl_Scontent4);

        pnl_OurServices.addTab("tab7", pnl_Services5);

        javax.swing.GroupLayout pnl_centreLayout = new javax.swing.GroupLayout(pnl_centre);
        pnl_centre.setLayout(pnl_centreLayout);
        pnl_centreLayout.setHorizontalGroup(
            pnl_centreLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
            .addGroup(pnl_centreLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_OurServices, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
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
                .addComponent(pnl_OurServices, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnl_header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnl_navigation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnl_centre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        new HomepageFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_backActionPerformed

    private void btn_nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nextActionPerformed
        new VisitorInfoFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_nextActionPerformed

    private void btn_homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_homeActionPerformed
        // TODO add your handling code here:
        new HomepageFrame().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_homeActionPerformed

    private void btn_servicesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_servicesActionPerformed
        // TODO add your handling code here:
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
        java.awt.EventQueue.invokeLater(() -> new ServicesFrame().setVisible(true));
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
    private javax.swing.JLabel lbl_ConsultationHours;
    private javax.swing.JLabel lbl_ConsultationHours1;
    private javax.swing.JLabel lbl_ConsultationHours10;
    private javax.swing.JLabel lbl_ConsultationHours11;
    private javax.swing.JLabel lbl_ConsultationHours4;
    private javax.swing.JLabel lbl_ConsultationHours5;
    private javax.swing.JLabel lbl_ConsultationHours6;
    private javax.swing.JLabel lbl_ConsultationHours7;
    private javax.swing.JLabel lbl_ConsultationHours8;
    private javax.swing.JLabel lbl_ConsultationHours9;
    private javax.swing.JLabel lbl_Email;
    private javax.swing.JLabel lbl_Email1;
    private javax.swing.JLabel lbl_Email10;
    private javax.swing.JLabel lbl_Email11;
    private javax.swing.JLabel lbl_Email4;
    private javax.swing.JLabel lbl_Email5;
    private javax.swing.JLabel lbl_Email6;
    private javax.swing.JLabel lbl_Email7;
    private javax.swing.JLabel lbl_Email8;
    private javax.swing.JLabel lbl_Email9;
    private javax.swing.JLabel lbl_Experience;
    private javax.swing.JLabel lbl_Experience1;
    private javax.swing.JLabel lbl_Experience10;
    private javax.swing.JLabel lbl_Experience11;
    private javax.swing.JLabel lbl_Experience4;
    private javax.swing.JLabel lbl_Experience5;
    private javax.swing.JLabel lbl_Experience6;
    private javax.swing.JLabel lbl_Experience7;
    private javax.swing.JLabel lbl_Experience8;
    private javax.swing.JLabel lbl_Experience9;
    private javax.swing.JLabel lbl_Header2;
    private javax.swing.JLabel lbl_Header3;
    private javax.swing.JLabel lbl_Header4;
    private javax.swing.JLabel lbl_Header5;
    private javax.swing.JLabel lbl_Header6;
    private javax.swing.JLabel lbl_Languages;
    private javax.swing.JLabel lbl_Languages1;
    private javax.swing.JLabel lbl_Languages10;
    private javax.swing.JLabel lbl_Languages11;
    private javax.swing.JLabel lbl_Languages4;
    private javax.swing.JLabel lbl_Languages5;
    private javax.swing.JLabel lbl_Languages6;
    private javax.swing.JLabel lbl_Languages7;
    private javax.swing.JLabel lbl_Languages8;
    private javax.swing.JLabel lbl_Languages9;
    private javax.swing.JLabel lbl_PhoneNo;
    private javax.swing.JLabel lbl_PhoneNo1;
    private javax.swing.JLabel lbl_PhoneNo10;
    private javax.swing.JLabel lbl_PhoneNo11;
    private javax.swing.JLabel lbl_PhoneNo4;
    private javax.swing.JLabel lbl_PhoneNo5;
    private javax.swing.JLabel lbl_PhoneNo6;
    private javax.swing.JLabel lbl_PhoneNo7;
    private javax.swing.JLabel lbl_PhoneNo8;
    private javax.swing.JLabel lbl_PhoneNo9;
    private javax.swing.JLabel lbl_Qualification;
    private javax.swing.JLabel lbl_Qualification1;
    private javax.swing.JLabel lbl_Qualification10;
    private javax.swing.JLabel lbl_Qualification11;
    private javax.swing.JLabel lbl_Qualification4;
    private javax.swing.JLabel lbl_Qualification5;
    private javax.swing.JLabel lbl_Qualification6;
    private javax.swing.JLabel lbl_Qualification7;
    private javax.swing.JLabel lbl_Qualification8;
    private javax.swing.JLabel lbl_Qualification9;
    private javax.swing.JLabel lbl_Services1Description;
    private javax.swing.JLabel lbl_Services1Description1;
    private javax.swing.JLabel lbl_Services1Description2;
    private javax.swing.JLabel lbl_Services1Description3;
    private javax.swing.JLabel lbl_Services1Description4;
    private javax.swing.JLabel lbl_Services1Details;
    private javax.swing.JLabel lbl_Services1Details1;
    private javax.swing.JLabel lbl_Services1Details2;
    private javax.swing.JLabel lbl_Services1Details3;
    private javax.swing.JLabel lbl_Services1Details4;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours1;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours10;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours11;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours4;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours5;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours6;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours7;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours8;
    private javax.swing.JLabel lbl_Services1Doctor1ConsultationHours9;
    private javax.swing.JLabel lbl_Services1Doctor1Email;
    private javax.swing.JLabel lbl_Services1Doctor1Email1;
    private javax.swing.JLabel lbl_Services1Doctor1Email10;
    private javax.swing.JLabel lbl_Services1Doctor1Email11;
    private javax.swing.JLabel lbl_Services1Doctor1Email4;
    private javax.swing.JLabel lbl_Services1Doctor1Email5;
    private javax.swing.JLabel lbl_Services1Doctor1Email6;
    private javax.swing.JLabel lbl_Services1Doctor1Email7;
    private javax.swing.JLabel lbl_Services1Doctor1Email8;
    private javax.swing.JLabel lbl_Services1Doctor1Email9;
    private javax.swing.JLabel lbl_Services1Doctor1Experience;
    private javax.swing.JLabel lbl_Services1Doctor1Experience1;
    private javax.swing.JLabel lbl_Services1Doctor1Experience10;
    private javax.swing.JLabel lbl_Services1Doctor1Experience11;
    private javax.swing.JLabel lbl_Services1Doctor1Experience4;
    private javax.swing.JLabel lbl_Services1Doctor1Experience5;
    private javax.swing.JLabel lbl_Services1Doctor1Experience6;
    private javax.swing.JLabel lbl_Services1Doctor1Experience7;
    private javax.swing.JLabel lbl_Services1Doctor1Experience8;
    private javax.swing.JLabel lbl_Services1Doctor1Experience9;
    private javax.swing.JLabel lbl_Services1Doctor1Languages;
    private javax.swing.JLabel lbl_Services1Doctor1Languages1;
    private javax.swing.JLabel lbl_Services1Doctor1Languages10;
    private javax.swing.JLabel lbl_Services1Doctor1Languages11;
    private javax.swing.JLabel lbl_Services1Doctor1Languages4;
    private javax.swing.JLabel lbl_Services1Doctor1Languages5;
    private javax.swing.JLabel lbl_Services1Doctor1Languages6;
    private javax.swing.JLabel lbl_Services1Doctor1Languages7;
    private javax.swing.JLabel lbl_Services1Doctor1Languages8;
    private javax.swing.JLabel lbl_Services1Doctor1Languages9;
    private javax.swing.JLabel lbl_Services1Doctor1Name;
    private javax.swing.JLabel lbl_Services1Doctor1Name1;
    private javax.swing.JLabel lbl_Services1Doctor1Name10;
    private javax.swing.JLabel lbl_Services1Doctor1Name11;
    private javax.swing.JLabel lbl_Services1Doctor1Name4;
    private javax.swing.JLabel lbl_Services1Doctor1Name5;
    private javax.swing.JLabel lbl_Services1Doctor1Name6;
    private javax.swing.JLabel lbl_Services1Doctor1Name7;
    private javax.swing.JLabel lbl_Services1Doctor1Name8;
    private javax.swing.JLabel lbl_Services1Doctor1Name9;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo1;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo10;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo11;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo4;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo5;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo6;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo7;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo8;
    private javax.swing.JLabel lbl_Services1Doctor1PhoneNo9;
    private javax.swing.JLabel lbl_Services1Doctor1Pic;
    private javax.swing.JLabel lbl_Services1Doctor1Pic1;
    private javax.swing.JLabel lbl_Services1Doctor1Pic10;
    private javax.swing.JLabel lbl_Services1Doctor1Pic11;
    private javax.swing.JLabel lbl_Services1Doctor1Pic4;
    private javax.swing.JLabel lbl_Services1Doctor1Pic5;
    private javax.swing.JLabel lbl_Services1Doctor1Pic6;
    private javax.swing.JLabel lbl_Services1Doctor1Pic7;
    private javax.swing.JLabel lbl_Services1Doctor1Pic8;
    private javax.swing.JLabel lbl_Services1Doctor1Pic9;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification1;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification10;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification11;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification4;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification5;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification6;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification7;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification8;
    private javax.swing.JLabel lbl_Services1Doctor1Qualification9;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays1;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays10;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays11;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays4;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays5;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays6;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays7;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays8;
    private javax.swing.JLabel lbl_Services1Doctor1WorkingDays9;
    private javax.swing.JLabel lbl_Services1Title;
    private javax.swing.JLabel lbl_Services1Title1;
    private javax.swing.JLabel lbl_Services1Title2;
    private javax.swing.JLabel lbl_Services1Title3;
    private javax.swing.JLabel lbl_Services1Title4;
    private javax.swing.JLabel lbl_WorkingDays;
    private javax.swing.JLabel lbl_WorkingDays1;
    private javax.swing.JLabel lbl_WorkingDays10;
    private javax.swing.JLabel lbl_WorkingDays11;
    private javax.swing.JLabel lbl_WorkingDays4;
    private javax.swing.JLabel lbl_WorkingDays5;
    private javax.swing.JLabel lbl_WorkingDays6;
    private javax.swing.JLabel lbl_WorkingDays7;
    private javax.swing.JLabel lbl_WorkingDays8;
    private javax.swing.JLabel lbl_WorkingDays9;
    private javax.swing.JLabel lbl_hospital;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_path;
    private javax.swing.JTabbedPane pnl_OurServices;
    private javax.swing.JPanel pnl_Scontent;
    private javax.swing.JPanel pnl_Scontent1;
    private javax.swing.JPanel pnl_Scontent2;
    private javax.swing.JPanel pnl_Scontent3;
    private javax.swing.JPanel pnl_Scontent4;
    private javax.swing.JScrollPane pnl_Services1;
    private javax.swing.JPanel pnl_Services1Doctor1;
    private javax.swing.JPanel pnl_Services1Doctor10;
    private javax.swing.JPanel pnl_Services1Doctor11;
    private javax.swing.JPanel pnl_Services1Doctor12;
    private javax.swing.JPanel pnl_Services1Doctor2;
    private javax.swing.JPanel pnl_Services1Doctor5;
    private javax.swing.JPanel pnl_Services1Doctor6;
    private javax.swing.JPanel pnl_Services1Doctor7;
    private javax.swing.JPanel pnl_Services1Doctor8;
    private javax.swing.JPanel pnl_Services1Doctor9;
    private javax.swing.JScrollPane pnl_Services2;
    private javax.swing.JScrollPane pnl_Services3;
    private javax.swing.JScrollPane pnl_Services4;
    private javax.swing.JScrollPane pnl_Services5;
    private javax.swing.JPanel pnl_Title;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_centre;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JPanel pnl_navigation;
    // End of variables declaration//GEN-END:variables
}
