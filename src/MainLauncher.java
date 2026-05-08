import com.formdev.flatlaf.themes.FlatMacLightLaf;

import frontend.guest.HomepageFrame;
import backend.utility.FileHelper;
import javax.swing.JOptionPane;

public class MainLauncher {

    public static void main(String[] args) {
        
        try {
            // Setup MacOS Light themes
            FlatMacLightLaf.setup();
            
            // Initialize data files using FileHelper
            FileHelper.initializeAllFiles();
            
            // Launch Login page
            HomepageFrame home = new HomepageFrame();
            home.setVisible(true);
            
        } catch (Exception e) {
            System.out.println("Error in MainLauncher: " + e.getMessage());
        }
        
    }
    
}
