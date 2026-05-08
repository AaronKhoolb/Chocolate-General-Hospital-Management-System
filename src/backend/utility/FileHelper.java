/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend.utility;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * FileHelper1 - Enhanced file utility class for data management
 * Provides four main functionalities:
 * 1. Read data from txt files into lists
 * 2. Append string lines to data txt files
 * 3. Edit functionality (read-edit-save to new list-overwrite)
 * 4. File existence check and initialization with default data
 * 
 * @author Aaron
 */
public class FileHelper {
    
    private static final String BASE_DIR = "src/assets/data/";
    
    /**
     * Get the base directory path for data files
     * @return Base directory path
     */
    public static String getBaseDirectory() {
        return BASE_DIR;
    }
    
    /**
     * Function 1: Read data from txt file and write into list
     * Skips the first line (header/format) and empty lines
     * @param filePath Path to the file to read
     * @return List of non-empty data lines
     */
    public static List<String> readDataToList(String filePath) {
        List<String> dataList = new ArrayList<>();
        
        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            // Skip first line (header/format line)
            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine();
            }
            
            // Read remaining lines
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty()) {
                    dataList.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + filePath + " - " + e.getMessage());
        }
        
        return dataList;
    }
    
    /**
     * Function 2: Append string line to data txt file
     * Adds a new line to the end of the file
     * @param filePath Path to the file to append to
     * @param dataLine String line to append
     */
    public static void appendStringToFile(String filePath, String dataLine) {
        try (FileWriter fileWriter = new FileWriter(filePath, true); // true = append mode
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
             PrintWriter printWriter = new PrintWriter(bufferedWriter)) {
            
            // Append the new data line
            printWriter.println(dataLine);
        } catch (IOException e) {
            System.out.println("Error appending to file: " + filePath + " - " + e.getMessage());
        }
    }
    
    /**
     * Function 3: Edit functionality - read to list, edit, and save to new list then overwrite
     * This method reads all lines (including header), allows editing, then overwrites the file
     * @param filePath Path to the file to edit
     * @param newDataList New list of strings to overwrite the file with
     */
    public static void editAndOverwriteFile(String filePath, List<String> newDataList) {
        try (FileWriter fileWriter = new FileWriter(filePath, false); // false = overwrite mode
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
             PrintWriter printWriter = new PrintWriter(bufferedWriter)) {
            
            // Write all lines from the new data list
            for (String line : newDataList) {
                printWriter.println(line);
            }
            
        } catch (IOException e) {
            System.out.println("Error overwriting file: " + filePath + " - " + e.getMessage());
        }
    }
    
    /**
     * Helper method to read all lines including header (for editing purposes)
     * @param filePath Path to the file to read
     * @return List of all lines including header
     */
    public static List<String> readAllLinesToList(String filePath) {
        List<String> allLines = new ArrayList<>();
        
        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            while (fileScanner.hasNextLine()) {
                allLines.add(fileScanner.nextLine());
            }
        } catch (IOException e) {
            System.out.println("Error reading all lines from file: " + filePath + " - " + e.getMessage());
        }
        
        return allLines;
    }
    
    /**
     * Function 4: Check if file exists, create if not, and initialize with format and default accounts
     * Creates file with header format and default accounts for admin, patient, doctor
     * @param filePath Path to the file to check/create
     * @param defaultDataList List of default data including header and default accounts
     */
    private static void createFileIfNotExists(String filePath, List<String> defaultDataList) {
        try {
            File file = new File(filePath);
            
            // Create parent directories if they don't exist
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            // Only create and write if the file does not exist
            if (!file.exists()) {
                try (FileWriter fileWriter = new FileWriter(filePath);
                     BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                     PrintWriter printWriter = new PrintWriter(bufferedWriter)) {
                    
                    // Write each line from the default data list
                    for (String line : defaultDataList) {
                        printWriter.println(line);
                    }
                }
                
                System.out.println("[" + filePath + "]: Created with default data.");
            }
        } catch (IOException e) {
            System.out.println("Error initializing file: " + filePath + " - " + e.getMessage());
        }
    }
    
    /**
     * Initialize all data files with default format and accounts
     * Can be called from MainLauncher to ensure all required files exist
     */
    public static void initializeAllFiles() {
        // Initialize Admin file
        List<String> defaultAdminData = Arrays.asList(
            "ID~Username~Password~Name~IC~Email~Phone Number~Address~Profile Picture~SecurityQuestion~Last Login~DOB~Gender",
            "0~admin~admin123~Default Admin~000000-00-0000~admin@gmail.com~000-0000 0000~Chocolate General Hospital~DefaultAdmin.png~1-Superuser~2025-01-01 00:00:00~1990-01-01~Male"
        );
        createFileIfNotExists(BASE_DIR + "user/Admin.txt", defaultAdminData);
        
        // Initialize Doctor file
        List<String> defaultDoctorData = Arrays.asList(
            "ID~Username~Password~Name~IC~Email~Phone Number~Address~Profile Picture~Security Question~Last Login~Specialization~Qualification~Experience~Languages~Working Days~Consultation Hours~DOB~Gender",
            "0~doctor~doctor123~Default Doctor~000000-00-0000~doctor@gmail.com~000-0000 0000~Chocolate General Hospital~DefaultDoctor.png~1-What is your favorite color?~2025-01-01 00:00:00~General Medicine~MBBS~5 years~English~Monday-Friday~09:00-17:00~1985-01-01~Male"
        );
        createFileIfNotExists(BASE_DIR + "user/Doctor.txt", defaultDoctorData);
        
        // Initialize Patient file
        List<String> defaultPatientData = Arrays.asList(
            "ID~Username~Password~Name~DOB~Gender~IC~Email~Phone Number~Address~Profile Picture~Security Question~Last Login~Medical Record Number~Blood Type~Allergies~Existing Conditions",
            "0~patient~patient123~Default Patient~1990-05-15~Female~900515-10-1234~patient@gmail.com~000-0000 0000~Chocolate General Hospital~DefaultPatient.png~1-What is your pet's name?~2025-01-01 00:00:00~MRN001~O+~None~None"
        );
        createFileIfNotExists(BASE_DIR + "user/Patient.txt", defaultPatientData);
        
        // Initialize Inventory file
        List<String> defaultInventoryData = Arrays.asList(
            "ID~Categories~Item~Supplier~Quantity~UnitPrice~Expire Date~Last Updated~Min Stock Level"
        );
        createFileIfNotExists(BASE_DIR + "Inventory/Inventory.txt", defaultInventoryData);
        
        // Initialize Prescription file
        List<String> defaultPrescriptionData = Arrays.asList(
            "ID~Patient~Doctor~Date~Status~Categories~Items~Quantity~Dosage~Instructions~Admin_ID"
        );
        createFileIfNotExists(BASE_DIR + "Assistance/Prescription.txt", defaultPrescriptionData);
    }
    
    /**
     * Check if a specific file exists
     * @param filePath Path to the file to check
     * @return true if file exists, false otherwise
     */
    public static boolean fileExists(String filePath) {
        File file = new File(filePath);
        return file.exists();
    }
}
