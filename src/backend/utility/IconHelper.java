package backend.utility;

import javax.swing.ImageIcon;
import java.awt.Image;

public class IconHelper {
    
    private static final String BASE_DIR = "src/assets/images/";
    
    private static final String DOCTOR_DIR = "user/Doctor/";
    private static final String SUPERUSER_DIR = "user/Superuser/";
    private static final String ADMIN_DIR = "user/Admin/";
    private static final String PATIENT_DIR = "user/Patient/";
    private static final String MEDICINE_DIR = "medicine/";
    
    // Doctor
    public static ImageIcon getDoctorIcon(String imageName) {
        String path = BASE_DIR + DOCTOR_DIR + imageName;
        return new ImageIcon(path);
    }
    
    // Admin
    public static ImageIcon getAdminIcon(String imageName) {
        String path = BASE_DIR + ADMIN_DIR + imageName;
        return new ImageIcon(path);
    }
    
    // Patient
    public static ImageIcon getPatientIcon(String imageName) {
        String path = BASE_DIR + PATIENT_DIR + imageName;
        return new ImageIcon(path);
    }
    
    // Medicine
    public static ImageIcon getMedicineIcon(String imageName) {
        String path = BASE_DIR + MEDICINE_DIR + imageName;
        return new ImageIcon(path);
    }
    
    // Error icon
    public static ImageIcon getErrorIcon() {
        String path = BASE_DIR + "common/error.png";
        return new ImageIcon(path);
        }
    
    // Success icon
    public static ImageIcon getSuccessIcon() {
        String path = BASE_DIR + "common/success.png";
        return new ImageIcon(path);
    }
    
    // Default Doctor icon
    public static ImageIcon getdefaultDoctorIcon() {
        String path = BASE_DIR + DOCTOR_DIR + "DefaultDoctor.png";
        return new ImageIcon(path);
    }
    
    // Default Superuser icon
    public static ImageIcon getSuperuserIcon() {
        String path = BASE_DIR + SUPERUSER_DIR + "Superuser.png";
        return new ImageIcon(path);
    }
    
    // Default Admin icon
    public static ImageIcon getdefaultAdminIcon() {
        String path = BASE_DIR + ADMIN_DIR + "DefaultAdmin.png";
        return new ImageIcon(path);
    }
    
    // Default Patient icon
    public static ImageIcon getdefaultPatientIcon() {
        String path = BASE_DIR + PATIENT_DIR + "DefaultPatient.png";
        return new ImageIcon(path);
    }
    
    // Default User icon (for "Select Role" option)
    public static ImageIcon getDefaultUserIcon() {
        String path = BASE_DIR + "common/user.png";
        return new ImageIcon(path);
    }
    
    // Forgot Password icon
    public static ImageIcon getForgotPasswordIcon() {
        String path = BASE_DIR + "common/ForgotPassword.png";
        return new ImageIcon(path);
    }
    
    // Hospital logo
    public static ImageIcon getLogoIcon() {
        String path = BASE_DIR + "logo/logo(300x290).png";
        return new ImageIcon(path);
    }
    
    // Calendar logo
    public static ImageIcon getCalendarIcon() {
        String path = BASE_DIR + "common/schedule.png";
        return new ImageIcon(path);
    }
    
    // Default Image
    public static ImageIcon getDefaultIcon() {
        String path = BASE_DIR + "common/image.png";
        return new ImageIcon(path);
    }
    
    // Allow Image
    public static ImageIcon getAllowIcon() {
        String path = BASE_DIR + "common/check.png";
        return new ImageIcon(path);
    }
    
    // Restrict Image
    public static ImageIcon getRestrictIcon() {
        String path = BASE_DIR + "common/restriction.png";
        return new ImageIcon(path);
    }
    
    // Ambulance Image
    public static ImageIcon getAmbulanceIcon() {
        String path = BASE_DIR + "common/ambulance.png";
        return new ImageIcon(path);
    }
    
    // Email Image
    public static ImageIcon getEmailIcon() {
        String path = BASE_DIR + "common/email.png";
        return new ImageIcon(path);
    }
    
    // Loaction Image
    public static ImageIcon getLoactionIcon() {
        String path = BASE_DIR + "common/location.png";
        return new ImageIcon(path);
    }
    
    // Phone Image
    public static ImageIcon getPhoneIcon() {
        String path = BASE_DIR + "common/phone.png";
        return new ImageIcon(path);
    }
    
    // WhatsApp Image
    public static ImageIcon getWhatsAppIcon() {
        String path = BASE_DIR + "common/whatsapp.png";
        return new ImageIcon(path);
    }
    
    // Profile Image
    public static ImageIcon getProfileIcon() {
        String path = BASE_DIR + "user/profile.png";
        return new ImageIcon(path);
    }
    
    // Cardiology Image
    public static ImageIcon getCardiologyIcon() {
        String path = BASE_DIR + "services/cardiology.png";
        return new ImageIcon(path);
    }
    
    // Neurology Image
    public static ImageIcon getNeurologyIcon() {
        String path = BASE_DIR + "services/neurology.png";
        return new ImageIcon(path);
    }
    
    // Orthopedics Image
    public static ImageIcon getOrthopedicsIcon() {
        String path = BASE_DIR + "services/orthopedics.png";
        return new ImageIcon(path);
    }
    
    // Pediatrics Image
    public static ImageIcon getPediatricsIcon() {
        String path = BASE_DIR + "services/pediatrics.png";
        return new ImageIcon(path);
    }
    
    // Surgery Image
    public static ImageIcon getSurgeryIcon() {
        String path = BASE_DIR + "services/surgery.png";
        return new ImageIcon(path);
    }
    
    // Safety Measures 1 Image
    public static ImageIcon getSM1Icon() {
        String path = BASE_DIR + "SafetyMeasures/1.png";
        return new ImageIcon(path);
    }
    
    // Safety Measures 2 Image
    public static ImageIcon getSM2Icon() {
        String path = BASE_DIR + "SafetyMeasures/2.png";
        return new ImageIcon(path);
    }
    
    // Safety Measures 3 Image
    public static ImageIcon getSM3Icon() {
        String path = BASE_DIR + "SafetyMeasures/3.png";
        return new ImageIcon(path);
    }
    
    // Amenities 1 Image
    public static ImageIcon getA1Icon() {
        String path = BASE_DIR + "Amenities/1.png";
        return new ImageIcon(path);
    }
    
    // Amenities 2 Image
    public static ImageIcon getA2Icon() {
        String path = BASE_DIR + "Amenities/2.png";
        return new ImageIcon(path);
    }
    
    // Amenities 3 Image
    public static ImageIcon getA3Icon() {
        String path = BASE_DIR + "Amenities/3.png";
        return new ImageIcon(path);
    }
    
    // Amenities 4 Image
    public static ImageIcon getA4Icon() {
        String path = BASE_DIR + "Amenities/4.png";
        return new ImageIcon(path);
    }
    
    // Awards 1 Image
    public static ImageIcon getAwards1Icon() {
        String path = BASE_DIR + "Awards/1.png";
        return new ImageIcon(path);
    }
    
    // Awards 2 Image
    public static ImageIcon getAwards2Icon() {
        String path = BASE_DIR + "Awards/2.png";
        return new ImageIcon(path);
    }
    
    // Awards 3 Image
    public static ImageIcon getAwards3Icon() {
        String path = BASE_DIR + "Awards/3.png";
        return new ImageIcon(path);
    }
    
    // Khoolb Image
    public static ImageIcon getKhoolbIcon() {
        String path = BASE_DIR + "user/Developer/Khoo lb.png";
        return new ImageIcon(path);
    }
    
    // Ray Image
    public static ImageIcon getRayIcon() {
        String path = BASE_DIR + "user/Developer/ray.png";
        return new ImageIcon(path);
    }
    
    // JC Image
    public static ImageIcon getJCIcon() {
        String path = BASE_DIR + "user/Developer/JC.png";
        return new ImageIcon(path);
    }
    
    // KS Image
    public static ImageIcon getKSIcon() {
        String path = BASE_DIR + "user/Developer/KS.png";
        return new ImageIcon(path);
    }
    
    // Services Image
    public static ImageIcon getH1Icon() {
        String path = BASE_DIR + "Home/1.png";
        return new ImageIcon(path);
    }
    
    // Info Image
    public static ImageIcon getH2Icon() {
        String path = BASE_DIR + "Home/2.png";
        return new ImageIcon(path);
    }
    
    // Program Image
    public static ImageIcon getH3Icon() {
        String path = BASE_DIR + "Home/3.png";
        return new ImageIcon(path);
    }
    
    // Healthcare Programs 1 Image
    public static ImageIcon getHP1Icon() {
        String path = BASE_DIR + "Programs/1.png";
        return new ImageIcon(path);
    }
    
    // Healthcare Programs 2 Image
    public static ImageIcon getHP2Icon() {
        String path = BASE_DIR + "Programs/2.png";
        return new ImageIcon(path);
    }
    
    // Healthcare Programs 3 Image
    public static ImageIcon getHP3Icon() {
        String path = BASE_DIR + "Programs/3.png";
        return new ImageIcon(path);
    }
    
    // Healthcare Programs 4 Image
    public static ImageIcon getHP4Icon() {
        String path = BASE_DIR + "Programs/4.png";
        return new ImageIcon(path);
    }
    
    // Genral Settings Icon
    public static ImageIcon getGeneralSettingsIcon() {
        String path = BASE_DIR + "HospitalInfo/settings.png";
        return new ImageIcon(path);
    }
    
    // Guideliness Icon
    public static ImageIcon getGuidelinesIcon() {
        String path = BASE_DIR + "HospitalInfo/guidelines.png";
        return new ImageIcon(path);
    }
    
    // Amenities Icon
    public static ImageIcon getAmenitiesIcon() {
        String path = BASE_DIR + "HospitalInfo/amenities.png";
        return new ImageIcon(path);
    }
    
    // Safety Measures Icon
    public static ImageIcon getSafetyMeasuresIcon() {
        String path = BASE_DIR + "HospitalInfo/SafetyMeasures.png";
        return new ImageIcon(path);
    }
    
    // FAQ Icon
    public static ImageIcon getFAQIcon() {
        String path = BASE_DIR + "HospitalInfo/faq.png";
        return new ImageIcon(path);
    }
    
    // Awards Icon
    public static ImageIcon getAwardsIcon() {
        String path = BASE_DIR + "HospitalInfo/medal (1).png";
        return new ImageIcon(path);
    }
    
    // Review Icon
    public static ImageIcon getReviewIcon() {
        String path = BASE_DIR + "HospitalInfo/chat.png";
        return new ImageIcon(path);
    }
    
    // OptionPane success Icon
    public static ImageIcon getOPsuccessIcon() {
        String path = BASE_DIR + "common/check.png";
        return new ImageIcon(path);
    }
    
    // Healthcare tabbed pane participants Icon
    public static ImageIcon getParticipantsIcon() {
        String path = BASE_DIR + "common/user (1).png";
        return new ImageIcon(path);
    }
    
    // Resizes an ImageIcon to fit within the specified dimensions while maintaining aspect ratio
    public static ImageIcon resizeIcon(ImageIcon image, int targetWidth, int targetHeight) {
        if (image == null) {
            return null;
        }
        
        Image img = image.getImage();
        int originalWidth = img.getWidth(null);
        int originalHeight = img.getHeight(null);
        
        // Calculate scale to maintain aspect ratio
        double scale = Math.min((double)targetWidth / originalWidth, (double)targetHeight / originalHeight);
        
        int newWidth = (int)(originalWidth * scale);
        int newHeight = (int)(originalHeight * scale);
        
        Image scaledImg = img.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImg);
    }
}
