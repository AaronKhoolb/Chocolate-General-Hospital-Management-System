/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend.models.HealthcarePrograms;

import backend.utility.FileHelper;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Registration and validation helper for Healthcare Programs.
 * Provides:
 * - ProgramID storage (already used by UI)
 * - Patient authentication against user/Patient.txt
 * - Schedule date validation against Program/ProgramsInfo.txt
 *
 * @author Aaron
 */
public class Registration {
    
    private static String ProgramID, PatientID;
    
    public static void setProgramID(String ProgramID) {
        Registration.ProgramID = ProgramID;
    }
    
    public static String getProgramID() {
        return ProgramID;
    }

    // 1) User validation (username + password)
    // Read Patient.txt and match username and password; on success cache PatientID and return true, otherwise return false
    public static boolean validateUser(String username, String password) {
        if (username == null || password == null) return false;
        String path = FileHelper.getBaseDirectory() + "user/Patient.txt";
        List<String> lines = FileHelper.readDataToList(path); // header skipped
        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) continue;
            String[] parts = line.split("~", -1);
            if (parts.length < 3) continue; // requires at least ID, Username, Password
            String id = parts[0].trim();
            String u = parts[1].trim();
            String p = parts[2].trim();
            if (username.equals(u) && password.equals(p)) {
                PatientID = id; // login success: cache the PatientID
                return true;
            }
        }
        return false;
    }

    // 2) Date validation (schedule)
    // Find schedule by ProgramID in ProgramsInfo.txt, then check if the given date is allowed
    public static boolean validateSchedule(String date, String ProgramID) {
        if (date == null || date.trim().isEmpty() || ProgramID == null || ProgramID.trim().isEmpty()) {
            return false;
        }
        String path = FileHelper.getBaseDirectory() + "Program/ProgramsInfo.txt";
        List<String> lines = FileHelper.readDataToList(path); // header skipped
        String schedule = null;
        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) continue;
            String[] parts = line.split("~", -1);
            if (parts.length < 5) continue; // ID~Title~Description~Details~Schedule
            String id = parts[0].trim();
            if (ProgramID.trim().equals(id)) {
                schedule = parts[4].trim();
                break;
            }
        }
        if (schedule == null || schedule.isEmpty()) return false;

        // Year-round: any date is allowed
        if (schedule.equalsIgnoreCase("Year-round") || schedule.toLowerCase(Locale.ENGLISH).contains("year-round")) {
            return true;
        }

        // Parse date -> day of week
        DayOfWeek dayOfWeek = parseDateToDayOfWeek(date);
        if (dayOfWeek == null) return false;

        // Convert schedule into allowed days-of-week (supports full/abbr/plural)
        Set<DayOfWeek> allowed = parseScheduleDays(schedule);
        if (allowed.isEmpty()) return false;
        return allowed.contains(dayOfWeek);
    }

    // 3) Getter: return the cached PatientID (set after successful login)
    public static String getPatientID() {
        return PatientID;
    }

    // ===================== Helper Methods =====================

    private static DayOfWeek parseDateToDayOfWeek(String dateStr) {
        if (dateStr == null) return null;
        String s = dateStr.trim().replaceAll("\\s+", " ");
        // Support mapping "Sept" -> "Sep"
        s = s.replace("Sept ", "Sep ");
        // Example formats: "2 Aug 2026", "21 Jan 2023", "1 Sept 1998"
        DateTimeFormatter[] fmts = new DateTimeFormatter[] {
            DateTimeFormatter.ofPattern("d MMM uuuu", Locale.ENGLISH),
            DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.ENGLISH)
        };
        for (DateTimeFormatter fmt : fmts) {
            try {
                LocalDate d = LocalDate.parse(s, fmt);
                return d.getDayOfWeek();
            } catch (DateTimeParseException ignore) {}
        }
        return null;
    }

    private static Set<DayOfWeek> parseScheduleDays(String schedule) {
        Set<DayOfWeek> set = new HashSet<>();
        if (schedule == null) return set;
        String normalized = schedule.trim();
        // Normalize conjunctions and delimiters
        normalized = normalized.replace("&", " and ");
        String[] tokens = normalized.split("\\s*,\\s*|\\s+and\\s+|\\s*/\\s*");
        for (String tk : tokens) {
            DayOfWeek dow = mapToDayOfWeek(tk);
            if (dow != null) set.add(dow);
        }
        return set;
    }

    private static DayOfWeek mapToDayOfWeek(String token) {
        if (token == null) return null;
        String t = token.trim().toLowerCase(Locale.ENGLISH);
        // Remove non-letter characters and trailing plural s
        t = t.replaceAll("[^a-z]", "");
        if (t.endsWith("s") && t.length() > 3) t = t.substring(0, t.length() - 1);
        switch (t) {
            case "mon":
            case "monday":
                return DayOfWeek.MONDAY;
            case "tue":
            case "tues":
            case "tuesday":
                return DayOfWeek.TUESDAY;
            case "wed":
            case "weds":
            case "wednesday":
                return DayOfWeek.WEDNESDAY;
            case "thu":
            case "thur":
            case "thurs":
            case "thursday":
                return DayOfWeek.THURSDAY;
            case "fri":
            case "friday":
                return DayOfWeek.FRIDAY;
            case "sat":
            case "saturday":
                return DayOfWeek.SATURDAY;
            case "sun":
            case "sunday":
                return DayOfWeek.SUNDAY;
            default:
                return null;
        }
    }
}
