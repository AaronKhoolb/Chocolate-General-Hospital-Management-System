package backend.models.assistance;

import backend.utility.FileHelper;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Simple activity logger for admin actions.
 */
public class ActivityLogger {

    private static final String FILE_PATH = FileHelper.getBaseDirectory() + "log/Admin_log.txt";

    /**
     * Ensure log file exists with header.
     */
    private static void ensureLogFile() {
        // Read all lines - if empty, write header
        List<String> lines = FileHelper.readAllLinesToList(FILE_PATH);
        if (lines == null || lines.isEmpty()) {
            FileHelper.editAndOverwriteFile(FILE_PATH, java.util.Arrays.asList(
                    "ID~DateTime~Admin~Action"
            ));
        }
    }

    public static void logAdminAction(String adminName, String action) {
        ensureLogFile();
        List<String> lines = FileHelper.readAllLinesToList(FILE_PATH);
        int nextId = 1;
        if (lines != null && lines.size() > 1) {
            // Last non-empty line id + 1
            for (int i = lines.size() - 1; i >= 1; i--) {
                String line = lines.get(i);
                if (line == null || line.trim().isEmpty()) continue;
                String[] parts = line.split("~", -1);
                if (parts.length > 0) {
                    try { nextId = Integer.parseInt(parts[0].trim()) + 1; } catch (Exception ignored) {}
                    break;
                }
            }
        }
        String dt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String data = nextId + "~" + dt + "~" + adminName + "~" + action;
        FileHelper.appendStringToFile(FILE_PATH, data);
    }
}