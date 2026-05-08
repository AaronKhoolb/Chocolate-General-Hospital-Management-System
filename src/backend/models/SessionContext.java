package backend.models;

/**
 * Simple global session context to hold the currently authenticated user.
 * Keep usage minimal to avoid tight coupling; clear it on logout.
 */
public final class SessionContext {

    private static AuthenticationServices.AuthResult currentUser;
    
    // Add cached last login datetime for the current session (before it is updated in storage)
    private static String lastLoginDT;

    private SessionContext() {}

    public static void setCurrentUser(AuthenticationServices.AuthResult user) {
        currentUser = user;
    }

    public static AuthenticationServices.AuthResult getCurrentUser() {
        return currentUser;
    }

    public static boolean isAuthenticated() {
        return currentUser != null && currentUser.isSuccess();
    }

    public static void clear() {
        currentUser = null;
        // also clear cached last login
        lastLoginDT = null;
    }

    // Convenience getters (null-safe)
    public static String getUserId() {
        return currentUser != null ? currentUser.getUserId() : null;
    }

    public static String getUserName() {
        return currentUser != null ? currentUser.getUserName() : null;
    }

    public static String getRole() {
        return currentUser != null ? currentUser.getRole() : null;
    }

    public static String getProfilePicture() {
        return currentUser != null ? currentUser.getProfilePicture() : null;
    }

    // Getter and Setter for last login datetime (prior to update)
    public static void setLastLoginDT(String dt) {
        lastLoginDT = dt;
    }

    public static String getLastLoginDT() {
        return lastLoginDT;
    }
}