package backend.models.UserManagememt;

public class UserInputValidation {
    // 1) Validate input is NOT purely numeric. Returns true if it contains any non-digit character.
    public static boolean isNotPureNumber(String input) {
        if (input == null) return false; // Treat null as invalid
        String s = input.trim();
        if (s.isEmpty()) return false; // Treat empty as invalid
        return !s.matches("\\d+");
    }
    // 2) Validate password length: at least 6 characters
    public static boolean isPasswordValid(String password) {
        return password != null && password.length() >= 6;
    }
    // 3) Validate email by basic rule: must contain '@'
    public static boolean isEmailValid(String email) {
        if (email == null) return false;
        String s = email.trim();
        if (s.isEmpty()) return false;
        return s.contains("@");
        // Optional stricter validation example:
        // return s.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
    // 5) Validate consultation hours: 24-hour format, 30-minute intervals, and start < end
    public static boolean isConsultationHoursValid(String startTime, String endTime) {
        if (!isHalfHourTime(startTime) || !isHalfHourTime(endTime)) return false;
        int start = toMinutes(startTime);
        int end = toMinutes(endTime);
        return start < end; // Must be strictly increasing
    }

    private static boolean isHalfHourTime(String t) {
        if (t == null) return false;
        String s = t.trim();
        // Format HH:MM where minutes must be 00 or 30, and hour is 00-23
        if (!s.matches("^([01]\\d|2[0-3]):(00|30)$")) return false;
        return true;
    }

    private static int toMinutes(String t) {
        String[] parts = t.split(":");
        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        return h * 60 + m;
    }
    // 6) Validate date format: D MMM YYYY or DD MMM YYYY
    public static boolean isDateValid(String date) {
        if (date == null) return false;
        String s = date.trim();
        if (s.isEmpty()) return false;
        // Only allow specified month abbreviations (including "Sept")
        String regex = "^(\\d{1,2})\\s+(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sept|Oct|Nov|Dec)\\s+(\\d{4})$";
        if (!s.matches(regex)) return false;
        // Validate day range 1-31
        String dayStr = s.split(" ")[0];
        int day = Integer.parseInt(dayStr);
        return day >= 1 && day <= 31;
    }
    // 4) Validate working days: startDay must be before or equal to endDay; both must be valid day names
    public static boolean isWorkingDaysValid(String startDay, String endDay) {
        if (startDay == null || endDay == null) return false;
        String a = startDay.trim();
        String b = endDay.trim();
        if (a.isEmpty() || b.isEmpty()) return false;
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int ia = indexOf(days, a);
        int ib = indexOf(days, b);
        if (ia == -1 || ib == -1) return false; // Invalid day name
        return ia <= ib; // Non-decreasing order only (no wrap-around)
    }

    private static int indexOf(String[] arr, String s) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(s)) return i;
        }
        return -1;
    }
}
