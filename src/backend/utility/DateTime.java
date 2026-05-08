package backend.utility;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class DateTime {
    
    public static String getDT() {
        LocalDateTime DT = LocalDateTime.now();
        DateTimeFormatter DTformat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String DateTime = DT.format(DTformat);
        
        return DateTime;
    }
    
    /**
     * Convert date from "31 Aug 2025" format to "2025-08-31" format
     * @param dateStr Date string in format "dd MMM yyyy" (e.g., "31 Aug 2025")
     * @return Date string in format "yyyy-MM-dd" (e.g., "2025-08-31"), or null if parsing fails
     */
    public static String convertFromDisplayToStandard(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        
        try {
            // Normalize spaces and accept both "Sep" and "Sept"; also accept single-digit days using pattern 'd'
            String s = dateStr.trim().replaceAll("\\s+", " ");
            s = s.replaceAll("(?i)sept", "Sep"); // support "Sept" for September
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", java.util.Locale.ENGLISH);
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            
            LocalDate date = LocalDate.parse(s, inputFormatter);
            return date.format(outputFormatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
    
    /**
     * Convert date from "2025-08-31" format to "31 Aug 2025" format
     * @param dateStr Date string in format "yyyy-MM-dd" (e.g., "2025-08-31")
     * @return Date string in format "dd MMM yyyy" (e.g., "31 Aug 2025"), or null if parsing fails
     */
    public static String convertFromStandardToDisplay(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        
        try {
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.ENGLISH);
            
            LocalDate date = LocalDate.parse(dateStr.trim(), inputFormatter);
            return date.format(outputFormatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
    
    public static void setup30MinuteTimeSpinner(JSpinner spinner) {
        // Generate time slots
        List<String> timeSlots = new ArrayList<>();
        for (int hour = 0; hour < 24; hour++) {
            timeSlots.add(String.format("%02d:00", hour));
            timeSlots.add(String.format("%02d:30", hour));
        }

        // Create spinner model with looping behavior
        SpinnerListModel model = new SpinnerListModel(timeSlots) {
            @Override
            public Object getNextValue() {
                Object next = super.getNextValue();
                return (next != null) ? next : getList().get(0); // loop back to start
            }

            @Override
            public Object getPreviousValue() {
                Object prev = super.getPreviousValue();
                return (prev != null) ? prev : getList().get(getList().size() - 1); // loop back to end
            }
        };

        // Apply model to spinner
        spinner.setModel(model);

        // Center the text inside the spinner editor
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JSpinner.DefaultEditor defaultEditor = (JSpinner.DefaultEditor) editor;
            JTextField textField = defaultEditor.getTextField();
            textField.setHorizontalAlignment(SwingConstants.CENTER);
        }
    }
    
}
