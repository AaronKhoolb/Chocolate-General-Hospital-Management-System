package backend.models.inventory;

public class InventoryService {
    // Holds the currently selected  ID (shared across forms, for rename items use)
    private static Integer Id;

    // Added: holds the currently selected picture filename (e.g., "1.png")
    private static String selectedPicture;

    // Added: holds the currently selected picture extension (e.g., ".png", ".jpg")
    private static String selectedPictureExtension;

    // Added: holds the current admin name for logging purposes
    private static String currentAdminName;

    // Setter: store selected inventory ID
    public static void setSelectedInventoryId(Integer id) {
        Id = id;
    }

    // Getter: retrieve selected inventory ID
    public static Integer getSelectedInventoryId() {
        return Id;
    }

    // Optional helper: clear the stored ID
    public static void clearSelectedInventoryId() {
        Id = null;
    }

    // Setter for selected inventory picture filename (e.g., "1.png")
    public static void setSelectedInventoryPicture(String pictureFileName) {
        selectedPicture = pictureFileName;
    }

    // Getter for selected inventory picture filename
    public static String getSelectedInventoryPicture() {
        return selectedPicture;
    }

    // Setter for selected inventory picture extension (e.g., ".png")
    public static void setSelectedInventoryPictureExtension(String extension) {
        selectedPictureExtension = extension;
    }

    // Getter for selected inventory picture extension
    public static String getSelectedInventoryPictureExtension() {
        return selectedPictureExtension;
    }

    // Setter for current admin name
    public static void setCurrentAdminName(String adminName) {
        currentAdminName = adminName;
    }

    // Getter for current admin name
    public static String getCurrentAdminName() {
        return currentAdminName;
    }
}
