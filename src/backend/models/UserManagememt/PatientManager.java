package backend.models.UserManagememt;

import backend.utility.FileHelper;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for managing patient data operations
 */
public class PatientManager {
    
    public static class PatientRecord {
        public final int id;
        public final String username;
        public final String name;
        public final String ic;
        public final String email;
        public final String phoneNumber;
        public final String address;
        public final String dob;
        public final String gender;
        public final String medicalRecordNumber;
        public final String bloodType;
        public final String allergies;
        public final String existingConditions;
        
        public PatientRecord(int id, String username, String name, String ic, String email, 
                           String phoneNumber, String address, String dob, String gender,
                           String medicalRecordNumber, String bloodType, String allergies, 
                           String existingConditions) {
            this.id = id;
            this.username = username;
            this.name = name;
            this.ic = ic;
            this.email = email;
            this.phoneNumber = phoneNumber;
            this.address = address;
            this.dob = dob;
            this.gender = gender;
            this.medicalRecordNumber = medicalRecordNumber;
            this.bloodType = bloodType;
            this.allergies = allergies;
            this.existingConditions = existingConditions;
        }
        
        @Override
        public String toString() {
            return id + " - " + name;
        }
    }
    
    /**
     * Load all patient records from Patient.txt file
     */
    public static List<PatientRecord> loadAllPatients() {
        List<PatientRecord> patients = new ArrayList<>();
        String filePath = FileHelper.getBaseDirectory() + "user/Patient.txt";
        
        try {
            // Use readDataToList which skips header automatically
            List<String> lines = FileHelper.readDataToList(filePath);
            
            // Process all data lines
            for (String line : lines) {
                
                String[] parts = line.split("~");
                if (parts.length >= 17) {
                    int id = Integer.parseInt(parts[0]);
                    String username = parts[1];
                    // Skip password (parts[2])
                    String name = parts[3];
                    String ic = parts[4];
                    String email = parts[5];
                    String phoneNumber = parts[6];
                    String address = parts[7];
                    // Skip profile picture (parts[8]), security question (parts[9]), last login (parts[10])
                    String dob = parts[11];
                    String gender = parts[12];
                    String medicalRecordNumber = parts[13];
                    String bloodType = parts[14];
                    String allergies = parts[15];
                    String existingConditions = parts[16];
                    
                    patients.add(new PatientRecord(id, username, name, ic, email, phoneNumber, 
                                                 address, dob, gender, medicalRecordNumber, 
                                                 bloodType, allergies, existingConditions));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading patients: " + e.getMessage());
        }
        
        return patients;
    }
    
    /**
     * Find a patient by ID
     */
    public static PatientRecord findPatientById(int patientId) {
        List<PatientRecord> patients = loadAllPatients();
        for (PatientRecord patient : patients) {
            if (patient.id == patientId) {
                return patient;
            }
        }
        return null;
    }
}
