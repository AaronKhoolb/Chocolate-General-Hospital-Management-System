package backend.models;

import backend.utility.FileHelper;
import backend.utility.DateTime;

import java.util.ArrayList;
import java.util.List;

/**
 * Provides authentication logic for different user roles backed by txt data files
 */
public class AuthenticationServices {

    public static class AuthResult {
        private final boolean success;
        private final String message;
        private final String role;
        private final String userId;
        private final String userName;
        private final String profilePicture; // file name only

        public AuthResult(boolean success, String message, String role, String userId, String userName, String profilePicture) {
            this.success = success;
            this.message = message;
            this.role = role;
            this.userId = userId;
            this.userName = userName;
            this.profilePicture = profilePicture;
        }

        public boolean isSuccess() { return success; }
        public String getMessage() { return message; }
        public String getRole() { return role; }
        public String getUserId() { return userId; }
        public String getUserName() { return userName; }
        public String getProfilePicture() { return profilePicture; }
    }

    /**
     * Authenticate by role, username and password
     */
    public static AuthResult authenticate(String role, String username, String password) {
        if (role == null || username == null || password == null) {
            return new AuthResult(false, "Invalid input", role, null, null, null);
        }
        role = role.trim();
        username = username.trim();

        // Special case for Superuser: hardcoded credentials, no file dependency
        if ("Superuser".equals(role)) {
            if ("superuser".equals(username) && "superuser123".equals(password)) {
                return new AuthResult(true, "Authenticated", role, "SUPER001", "Superuser", "superuser.png");
            } else {
                return new AuthResult(false, "Incorrect username or password", role, null, null, null);
            }
        }

        String filePath = getFilePathForRole(role);
        if (filePath == null) {
            return new AuthResult(false, "Unsupported role", role, null, null, null);
        }

        List<String> lines = FileHelper.readAllLinesToList(filePath);
        if (lines.isEmpty()) {
            return new AuthResult(false, "User data not found", role, null, null, null);
        }

        // header at index 0
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("~", -1);
            int[] idx = getColumnIndicesForRole(role);
            if (parts.length <= Math.max(Math.max(idx[0], idx[1]), Math.max(idx[2], Math.max(idx[3], Math.max(idx[4], idx[5]))))) {
                continue; // malformed row
            }
            String u = parts[idx[0]]; // username index
            String p = parts[idx[1]]; // password index
            if (username.equals(u) && password.equals(p)) {
                String id = parts[idx[2]];
                String name = parts[idx[3]];
                String profile = parts[idx[4]];
                return new AuthResult(true, "Authenticated", role, id, name, profile);
            }
        }

        return new AuthResult(false, "Incorrect username or password", role, null, null, null);
    }

    /**
     * Update last login datetime for the given user (by role and userId)
     */
    public static boolean updateLastLogin(String role, String userId) {
        String filePath = getFilePathForRole(role);
        if (filePath == null) return false;
        List<String> lines = FileHelper.readAllLinesToList(filePath);
        if (lines.isEmpty()) return false;

        int[] idx = getColumnIndicesForRole(role);
        int lastLoginIdx = idx[5];
        int idIdx = idx[2];
        String now = DateTime.getDT();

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
            if (parts.length <= lastLoginIdx || parts.length <= idIdx) {
                newLines.add(line);
                continue;
            }
            if (parts[idIdx].equals(userId)) {
                parts[lastLoginIdx] = now;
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
     * Get the currently stored Last Login datetime (without modifying it)
     */
    public static String getLastLogin(String role, String userId) {
        String filePath = getFilePathForRole(role);
        if (filePath == null || userId == null) return null;
        List<String> lines = FileHelper.readAllLinesToList(filePath);
        if (lines.isEmpty()) return null;
        int[] idx = getColumnIndicesForRole(role);
        int lastLoginIdx = idx[5];
        int idIdx = idx[2];
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line == null || line.trim().isEmpty()) continue;
            String[] parts = line.split("~", -1);
            if (parts.length <= Math.max(lastLoginIdx, idIdx)) continue;
            if (userId.equals(parts[idIdx])) {
                return parts[lastLoginIdx];
            }
        }
        return null;
    }

    private static String getFilePathForRole(String role) {
        String base = FileHelper.getBaseDirectory() + "user/";
        switch (role) {
            case "Admin":
            case "Superuser": // map superuser to admin data file
                return base + "Admin.txt";
            case "Doctor":
                return base + "Doctor.txt";
            case "Patient":
                return base + "Patient.txt";
            default:
                return null;
        }
    }

    /**
     * Return indices: [usernameIdx, passwordIdx, idIdx, nameIdx, profileIdx, lastLoginIdx]
     */
    private static int[] getColumnIndicesForRole(String role) {
        // Return indices: [usernameIdx, passwordIdx, idIdx, nameIdx, profileIdx, lastLoginIdx]
        // Note: Patient file has different positions for Profile Picture (10) and Last Login (12)
        int usernameIdx = 1;
        int passwordIdx = 2;
        int idIdx = 0;
        int nameIdx = 3;
        int profileIdx;
        int lastLoginIdx;

        switch (role) {
            case "Admin":
            case "Superuser": // map superuser to admin data file layout
                profileIdx = 8;      // Profile Picture
                lastLoginIdx = 10;   // Last Login
                break;
            case "Doctor":
                profileIdx = 8;      // Profile Picture
                lastLoginIdx = 10;   // Last Login
                break;
            case "Patient":
                profileIdx = 10;     // Profile Picture
                lastLoginIdx = 12;   // Last Login
                break;
            default:
                // Fallback to common layout
                profileIdx = 8;
                lastLoginIdx = 10;
        }
        return new int[]{usernameIdx, passwordIdx, idIdx, nameIdx, profileIdx, lastLoginIdx};
    }
}
