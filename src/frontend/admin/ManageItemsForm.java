package frontend.admin;

import javax.swing.SpinnerNumberModel;
import backend.utility.IconHelper;
import backend.utility.FileHelper;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import backend.models.inventory.InventoryService;
import backend.utility.DateTime;
import backend.models.inventory.InputValidation;
import java.awt.Color;
import javax.swing.Timer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import backend.models.assistance.ActivityLogger;
import javax.swing.JOptionPane;

public class ManageItemsForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManageItemsForm.class.getName());

    public ManageItemsForm() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        SpinnerNumberModel model = (SpinnerNumberModel) spn_MinStock.getModel();
        model.setMinimum(0);
        SpinnerNumberModel model2 = (SpinnerNumberModel) spn_quantity.getModel();
        model2.setMinimum(0);
        
        SpinnerNumberModel priceModel = new SpinnerNumberModel(0.00, 0.00, 99999.99, 0.05);
        spn_UnitPrice.setModel(priceModel);
        
        jDateChooser.setIcon(IconHelper.getCalendarIcon());
        
        InsertPic();
        lbl_logo.setIcon(IconHelper.resizeIcon(IconHelper.getMedicineIcon("0.png"), 44, 44));
        
        SetID();
        
        InitializeCBO();
        
        // Auto-populate details based on selectedId
        populateItemDetails();
    }
    
    private Integer selectedId;
    
    // Load selected record from Inventory.txt and fill controls
    private void populateItemDetails() {
        try {
            if (selectedId == null) {
                return;
            }
            final String inventoryPath = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            List<String> lines = FileHelper.readDataToList(inventoryPath);
            if (lines == null) return;
            
            String category = null;
            String itemName = null;
            String supplier = null;
            String quantity = null;
            String unitPrice = null;
            String expireDate = null;
            String lastUpdated = null;
            String minStock = null;
            String picture = null;
            
            for (String line : lines) {
                if (line == null || line.trim().isEmpty()) continue;
                String[] p = line.split("~", -1);
                if (p.length == 0) continue;
                int id = 0;
                try { id = Integer.parseInt(p[0].trim()); } catch (Exception ignored) {}
                if (id == selectedId.intValue()) {
                    category = p.length > 1 ? p[1].trim() : "";
                    itemName = p.length > 2 ? p[2].trim() : "";
                    supplier = p.length > 3 ? p[3].trim() : "";
                    quantity = p.length > 4 ? p[4].trim() : "";
                    unitPrice = p.length > 5 ? p[5].trim() : "";
                    expireDate = p.length > 6 ? p[6].trim() : "";
                    lastUpdated = p.length > 7 ? p[7].trim() : "";
                    minStock = p.length > 8 ? p[8].trim() : "";
                    picture = p.length > 9 ? p[9].trim() : "";
                    break;
                }
            }
            
            if (itemName != null) {
                txt_item.setText(itemName);
            }
            if (quantity != null && !quantity.isEmpty()) {
                try { spn_quantity.setValue(Integer.parseInt(quantity)); } catch (Exception ignored) {}
            }
            if (unitPrice != null && !unitPrice.isEmpty()) {
                try { spn_UnitPrice.setValue(Double.parseDouble(unitPrice)); } catch (Exception ignored) {}
            }
            if (expireDate != null && !expireDate.isEmpty()) {
                try {
                    // Use utility to convert yyyy-MM-dd -> dd MMM yyyy for display
                    String displayDate = DateTime.convertFromStandardToDisplay(expireDate);
                    if (displayDate != null) {
                        // JDateChooser expects java.util.Date; parse using matching formatter
                        java.text.SimpleDateFormat displayFmt = new java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.ENGLISH);
                        java.util.Date date = displayFmt.parse(displayDate);
                        jDateChooser.setDate(date);
                    }
                } catch (Exception ignored) {}
            }
            if (minStock != null && !minStock.isEmpty()) {
                try { spn_MinStock.setValue(Integer.parseInt(minStock)); } catch (Exception ignored) {}
            }
            
            // Also set category/supplier selections or text fields appropriately
            if (category != null && !category.isEmpty()) {
                boolean found = false;
                for (int i = 0; i < cbo_categories.getItemCount(); i++) {
                    if (category.equalsIgnoreCase(String.valueOf(cbo_categories.getItemAt(i)))) { cbo_categories.setSelectedIndex(i); found = true; break; }
                }
                if (!found) {
                    cbo_categories.setSelectedItem("Add New");
                    txt_categories.setEnabled(true);
                    txt_categories.setText(category);
                }
            }
            if (supplier != null && !supplier.isEmpty()) {
                boolean found = false;
                for (int i = 0; i < cbo_supplier.getItemCount(); i++) {
                    if (supplier.equalsIgnoreCase(String.valueOf(cbo_supplier.getItemAt(i)))) { cbo_supplier.setSelectedIndex(i); found = true; break; }
                }
                if (!found) {
                    cbo_supplier.setSelectedItem("Add New");
                    txt_supplier.setEnabled(true);
                    txt_supplier.setText(supplier);
                }
            }
            
            // Set picture icon from inventory's picture field if available
            if (picture != null && !picture.isEmpty()) {
                lbl_ItemPic.setIcon(IconHelper.resizeIcon(IconHelper.getMedicineIcon(picture), 214, 187));
            }
            
            if (lastUpdated != null && !lastUpdated.isEmpty()) {
                lbl_LastUpdate.setText("Last Update: " + lastUpdated);
            }
        } catch (Exception e) {
            logger.warning("Failed to populate item details: " + e.getMessage());
        }
    }
    
    private void SetID() {
        selectedId = InventoryForm.getSelectedInventoryId();
        // Push selected ID into shared InventoryService for cross-form access
        InventoryService.setSelectedInventoryId(selectedId);
        if (selectedId != null) {
            lbl_ID.setText("ID: " + selectedId);
        } else {
            lbl_ID.setText("ID: ");
        }
    }
    
    // Populate categories and suppliers from Inventory.txt (avoid duplicates, sort A-Z, add 'Add New')
    private void InitializeCBO() {
        try {
            final String inventoryPath = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            List<String> lines = FileHelper.readDataToList(inventoryPath); // skips header
            Set<String> categories = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            Set<String> suppliers = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
            String defCategory = null;
            String defSupplier = null;
            if (lines != null) {
                for (String line : lines) {
                    if (line == null || line.trim().isEmpty()) continue;
                    String[] p = line.split("~", -1);
                    String cat = p.length > 1 ? p[1].trim() : "";
                    String sup = p.length > 3 ? p[3].trim() : "";
                    if (!cat.isEmpty()) categories.add(cat);
                    if (!sup.isEmpty()) suppliers.add(sup);
                    // Capture defaults for currently selected ID
                    if (defCategory == null || defSupplier == null) {
                        try {
                            int id = Integer.parseInt((p.length > 0 ? p[0].trim() : "0"));
                            if (selectedId != null && id == selectedId.intValue()) {
                                defCategory = cat;
                                defSupplier = sup;
                            }
                        } catch (Exception ignored) {}
                    }
                }
            }
            // Fill combo boxes (sorted by TreeSet), then add 'Add New'
            cbo_categories.removeAllItems();
            for (String c : categories) { cbo_categories.addItem(c); }
            // avoid duplicate 'Add New'
            if (cbo_categories.getItemCount() == 0 || !"Add New".equalsIgnoreCase(String.valueOf(cbo_categories.getItemAt(cbo_categories.getItemCount()-1)))) {
                cbo_categories.addItem("Add New");
            }
            
            cbo_supplier.removeAllItems();
            for (String s : suppliers) { cbo_supplier.addItem(s); }
            if (cbo_supplier.getItemCount() == 0 || !"Add New".equalsIgnoreCase(String.valueOf(cbo_supplier.getItemAt(cbo_supplier.getItemCount()-1)))) {
                cbo_supplier.addItem("Add New");
            }
            
            // Set default selections based on selected record
            if (defCategory != null && !defCategory.isEmpty()) {
                cbo_categories.setSelectedItem(defCategory);
            }
            if (defSupplier != null && !defSupplier.isEmpty()) {
                cbo_supplier.setSelectedItem(defSupplier);
            }
            
        } catch (Exception e) {
            System.out.println("Failed to populate combos: " + e);
        }
        
        // Enable/Disable text fields based on current selection (use 'Add New' to enable)
        boolean catAddNew = false;
        Object catSel = cbo_categories.getSelectedItem();
        if (catSel != null) catAddNew = "Add New".equalsIgnoreCase(catSel.toString().trim());
        txt_categories.setEnabled(catAddNew);
        
        boolean supAddNew = false;
        Object supSel = cbo_supplier.getSelectedItem();
        if (supSel != null) supAddNew = "Add New".equalsIgnoreCase(supSel.toString().trim());
        txt_supplier.setEnabled(supAddNew);
    }
    
    private void InsertPic() {
        String ext = InventoryService.getSelectedInventoryPictureExtension();
        String imageName = (ext != null && !ext.trim().isEmpty() && selectedId != null)
                ? (selectedId + ext)
                : "0.png";
        lbl_ItemPic.setIcon(IconHelper.resizeIcon(IconHelper.getMedicineIcon(imageName), 214, 187));
     }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl_background = new javax.swing.JPanel();
        pnl_header = new javax.swing.JPanel();
        pnl_medicine = new javax.swing.JPanel();
        lbl_ID = new javax.swing.JLabel();
        lbl_categories = new javax.swing.JLabel();
        lbl_item = new javax.swing.JLabel();
        txt_categories = new javax.swing.JTextField();
        lbl_supplier = new javax.swing.JLabel();
        lbl_quantity = new javax.swing.JLabel();
        spn_quantity = new javax.swing.JSpinner();
        lbl_UnitPrice = new javax.swing.JLabel();
        lbl_ExpireDate = new javax.swing.JLabel();
        jDateChooser = new com.toedter.calendar.JDateChooser();
        lbl_MinStock = new javax.swing.JLabel();
        spn_MinStock = new javax.swing.JSpinner();
        lbl_picture = new javax.swing.JLabel();
        pnl_picture = new javax.swing.JPanel();
        lbl_ItemPic = new javax.swing.JLabel();
        btn_upload = new javax.swing.JButton();
        btn_Delete = new javax.swing.JButton();
        btn_save = new javax.swing.JButton();
        lbl_status = new javax.swing.JLabel();
        txt_item = new javax.swing.JTextField();
        spn_UnitPrice = new javax.swing.JSpinner();
        lbl_LastUpdate = new javax.swing.JLabel();
        cbo_supplier = new javax.swing.JComboBox<>();
        txt_supplier = new javax.swing.JTextField();
        cbo_categories = new javax.swing.JComboBox<>();
        btn_back = new javax.swing.JButton();
        lbl_logo = new javax.swing.JLabel();
        lbl_title = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnl_background.setBackground(new java.awt.Color(248, 252, 255));

        pnl_header.putClientProperty("FlatLaf.style", "arc: 50;");
        pnl_header.setBackground(new java.awt.Color(54, 152, 254));

        pnl_medicine.putClientProperty("FlatLaf.style", "arc: 50;");
        pnl_medicine.setBackground(new java.awt.Color(254, 255, 255));

        lbl_ID.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ID.setText("ID: ");

        lbl_categories.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_categories.setText("Categories:");

        lbl_item.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_item.setText("Item:");

        txt_categories.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_categories.putClientProperty("JTextField.showClearButton", true);
        txt_categories.putClientProperty("JTextField.placeholderText", "Enter new category");
        txt_categories.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_categories.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_categoriesActionPerformed(evt);
            }
        });

        lbl_supplier.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_supplier.setText("Supplier:");

        lbl_quantity.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_quantity.setText("Quantity:");

        spn_quantity.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spn_quantity.putClientProperty("JComponent.roundRect", true);
        spn_quantity.putClientProperty("FlatLaf.style", "arc:999");

        lbl_UnitPrice.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_UnitPrice.setText("Unit Price (RM) :");

        lbl_ExpireDate.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_ExpireDate.setText("Expire Date:");

        jDateChooser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jDateChooser.setDateFormatString("dd MMM yyyy");
        // Removed: jDateChooser.setLocale(java.util.Locale.ENGLISH);

        lbl_MinStock.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_MinStock.setText("Min Stock Level:");

        spn_MinStock.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spn_MinStock.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        spn_MinStock.putClientProperty("JComponent.roundRect", true);
        spn_MinStock.putClientProperty("FlatLaf.style", "arc:999");

        lbl_picture.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_picture.setText("Picture");

        pnl_picture.setBackground(new java.awt.Color(223, 241, 255));
        pnl_picture.putClientProperty("FlatLaf.style", "arc: 30;");

        lbl_ItemPic.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_upload.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_upload.setText("Change Picture");
        btn_upload.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_upload.putClientProperty("FlatLaf.style", "arc: 20;");
        btn_upload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_uploadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_pictureLayout = new javax.swing.GroupLayout(pnl_picture);
        pnl_picture.setLayout(pnl_pictureLayout);
        pnl_pictureLayout.setHorizontalGroup(
            pnl_pictureLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_pictureLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_pictureLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_upload, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(lbl_ItemPic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnl_pictureLayout.setVerticalGroup(
            pnl_pictureLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_pictureLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbl_ItemPic, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_upload, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        btn_Delete.setBackground(new java.awt.Color(221, 113, 111));
        btn_Delete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_Delete.setForeground(new java.awt.Color(255, 255, 255));
        btn_Delete.setText("DELETE");
        btn_Delete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_Delete.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_DeleteActionPerformed(evt);
            }
        });

        btn_save.setBackground(new java.awt.Color(64, 157, 255));
        btn_save.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btn_save.setForeground(new java.awt.Color(255, 255, 255));
        btn_save.setText("SAVE");
        btn_save.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_save.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_saveActionPerformed(evt);
            }
        });

        lbl_status.putClientProperty("FlatLaf.style", "arc:30");
        lbl_status.setBackground(new java.awt.Color(0, 204, 51));
        lbl_status.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_status.setForeground(new java.awt.Color(255, 255, 255));
        lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/success.png"))); // NOI18N
        lbl_status.setText("   Login Failed! Incorrect username or password!");
        lbl_status.setOpaque(true);

        txt_item.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_item.putClientProperty("JTextField.showClearButton", true);
        txt_item.putClientProperty("JTextField.placeholderText", "Enter item name");
        txt_item.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_item.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        spn_UnitPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spn_UnitPrice.putClientProperty("JComponent.roundRect", true);
        spn_UnitPrice.putClientProperty("FlatLaf.style", "arc:999");

        lbl_LastUpdate.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lbl_LastUpdate.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_LastUpdate.setText("Last Update:");

        cbo_supplier.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_supplier.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_supplier.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_supplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_supplierActionPerformed(evt);
            }
        });

        txt_supplier.putClientProperty("FlatLaf.style", "arc: 20;");
        txt_supplier.putClientProperty("JTextField.showClearButton", true);
        txt_supplier.putClientProperty("JTextField.placeholderText", "Enter new supplier");
        txt_supplier.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_supplier.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txt_supplier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_supplierActionPerformed(evt);
            }
        });

        cbo_categories.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbo_categories.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cbo_categories.putClientProperty("FlatLaf.style", "arc: 20;");
        cbo_categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_categoriesActionPerformed(evt);
            }
        });

        btn_back.setBackground(new java.awt.Color(254, 255, 255));
        btn_back.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btn_back.setForeground(new java.awt.Color(66, 142, 206));
        btn_back.setText("Back");
        btn_back.setBorderPainted(false);
        btn_back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_back.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btn_Delete.putClientProperty("FlatLaf.style", "arc: 30;");
        btn_back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_backActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnl_medicineLayout = new javax.swing.GroupLayout(pnl_medicine);
        pnl_medicine.setLayout(pnl_medicineLayout);
        pnl_medicineLayout.setHorizontalGroup(
            pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_medicineLayout.createSequentialGroup()
                .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnl_medicineLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_medicineLayout.createSequentialGroup()
                                .addComponent(lbl_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lbl_LastUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnl_medicineLayout.createSequentialGroup()
                                .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnl_medicineLayout.createSequentialGroup()
                                        .addComponent(lbl_item)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txt_item, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnl_medicineLayout.createSequentialGroup()
                                        .addComponent(lbl_categories)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txt_categories, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cbo_categories, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(pnl_medicineLayout.createSequentialGroup()
                                        .addGap(1, 1, 1)
                                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_medicineLayout.createSequentialGroup()
                                                    .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(pnl_medicineLayout.createSequentialGroup()
                                                            .addComponent(lbl_quantity)
                                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                            .addComponent(spn_quantity, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(pnl_medicineLayout.createSequentialGroup()
                                                            .addComponent(lbl_ExpireDate)
                                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                            .addComponent(jDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                    .addGap(32, 32, 32))
                                                .addGroup(pnl_medicineLayout.createSequentialGroup()
                                                    .addComponent(lbl_MinStock)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(spn_MinStock, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGroup(pnl_medicineLayout.createSequentialGroup()
                                                    .addComponent(lbl_UnitPrice)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(spn_UnitPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(pnl_medicineLayout.createSequentialGroup()
                                                .addComponent(lbl_supplier)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txt_supplier, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(cbo_supplier, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 150, Short.MAX_VALUE)
                                .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnl_picture, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbl_picture)))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_medicineLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_medicineLayout.createSequentialGroup()
                                .addComponent(btn_back)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btn_Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lbl_status, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(22, 22, 22))
        );
        pnl_medicineLayout.setVerticalGroup(
            pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_medicineLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_ID)
                    .addComponent(lbl_LastUpdate))
                .addGap(18, 18, 18)
                .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_medicineLayout.createSequentialGroup()
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbo_categories, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_categories))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_categories, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_item)
                            .addComponent(txt_item, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_supplier)
                            .addGroup(pnl_medicineLayout.createSequentialGroup()
                                .addComponent(cbo_supplier, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_supplier, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_quantity)
                            .addComponent(spn_quantity, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_UnitPrice)
                            .addComponent(spn_UnitPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbl_ExpireDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(spn_MinStock, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_MinStock)))
                    .addGroup(pnl_medicineLayout.createSequentialGroup()
                        .addComponent(lbl_picture)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnl_picture, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(lbl_status, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnl_medicineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_save, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_back))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_logo.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        lbl_title.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbl_title.setForeground(new java.awt.Color(255, 255, 255));
        lbl_title.setText("Manage Items");

        javax.swing.GroupLayout pnl_headerLayout = new javax.swing.GroupLayout(pnl_header);
        pnl_header.setLayout(pnl_headerLayout);
        pnl_headerLayout.setHorizontalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_headerLayout.createSequentialGroup()
                .addGroup(pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_headerLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(lbl_logo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_title))
                    .addGroup(pnl_headerLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnl_medicine, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnl_headerLayout.setVerticalGroup(
            pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_headerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnl_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbl_title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbl_logo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnl_medicine, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnl_backgroundLayout = new javax.swing.GroupLayout(pnl_background);
        pnl_background.setLayout(pnl_backgroundLayout);
        pnl_backgroundLayout.setHorizontalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
        pnl_backgroundLayout.setVerticalGroup(
            pnl_backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_backgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(pnl_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnl_background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnl_background, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_DeleteActionPerformed
        try {
            if (selectedId == null) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   No selected item ID.");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this item?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            final String inventoryPath = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";

            // Read header to keep it
            List<String> allLines = FileHelper.readAllLinesToList(inventoryPath);
            String header = (allLines != null && !allLines.isEmpty()) ? allLines.get(0) : null;

            // Read data rows (skips header)
            List<String> lines = FileHelper.readDataToList(inventoryPath); // skips header
            if (lines == null) lines = new ArrayList<>();

            List<String> edited = new ArrayList<>();
            if (header != null) {
                edited.add(header);
            }

            boolean removed = false;
            for (String line : lines) {
                if (line == null || line.trim().isEmpty()) {
                    continue; // skip empty lines
                }
                String[] parts = line.split("~", -1);
                int idInFile = -1;
                try { idInFile = Integer.parseInt(parts[0].trim()); } catch (Exception ignored) {}

                if (idInFile == selectedId.intValue()) {
                    removed = true; // skip this line (delete)
                } else {
                    edited.add(line);
                }
            }

            if (!removed) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Item not found.");
                return;
            }

            FileHelper.editAndOverwriteFile(inventoryPath, edited);

            // 3.1 Append admin log using FileHelper.appendStringToFile
            final String logPath = FileHelper.getBaseDirectory() + "log/Admin_log.txt"; // keep consistent with project
            List<String> logLines = FileHelper.readAllLinesToList(logPath);
            int nextId = 1;
            if (logLines != null && !logLines.isEmpty()) {
                for (int i = logLines.size() - 1; i >= 0; i--) {
                    String l = logLines.get(i);
                    if (l == null || l.trim().isEmpty()) continue;
                    if (l.startsWith("ID~")) continue; // skip header if present
                    String[] p = l.split("~", -1);
                    if (p.length > 0) {
                        try { nextId = Integer.parseInt(p[0].trim()) + 1; } catch (Exception ignored) {}
                        break;
                    }
                }
            }
            String adminName = InventoryService.getCurrentAdminName();
            if (adminName == null || adminName.trim().isEmpty()) {
                adminName = "Unknown Admin";
            }
            String dt = DateTime.getDT();
            String action = "Deleted Inventory.txt data for ID: " + selectedId;
            String logLine = nextId + "~" + dt + "~" + adminName + "~" + action;
            FileHelper.appendStringToFile(logPath, logLine);

            // Success UI feedback
            lbl_status.setBackground(new Color(0, 204, 51));
            lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/success.png")));
            lbl_status.setText("   Successfully deleted!");

            Timer t = new Timer(1000, e -> {
                ((Timer) e.getSource()).stop();
                this.dispose();
            });
            t.setRepeats(false);
            t.start();
        } catch (Exception ex) {
            logger.warning("Delete failed: " + ex.getMessage());
            lbl_status.setBackground(new Color(255, 59, 59));
            lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
            lbl_status.setText("   Failed to delete: " + ex.getMessage());
        }
    }//GEN-LAST:event_btn_DeleteActionPerformed

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_saveActionPerformed
        try {
            // 1) Collect UI data
            if (selectedId == null) {
                // No ID selected, cannot proceed
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   No selected item ID.");
                return;
            }

            // Categories
            String category;
            Object catSel = cbo_categories.getSelectedItem();
            if (catSel != null && !"Add New".equalsIgnoreCase(catSel.toString().trim())) {
                category = catSel.toString().trim();
            } else {
                category = txt_categories.getText() != null ? txt_categories.getText().trim() : "";
            }

            // Item
            String item = txt_item.getText() != null ? txt_item.getText().trim() : "";

            // Supplier
            String supplier;
            Object supSel = cbo_supplier.getSelectedItem();
            if (supSel != null && !"Add New".equalsIgnoreCase(supSel.toString().trim())) {
                supplier = supSel.toString().trim();
            } else {
                supplier = txt_supplier.getText() != null ? txt_supplier.getText().trim() : "";
            }

            // Quantity
            String quantityStr = String.valueOf(spn_quantity.getValue());

            // Unit Price (format to 2 decimals)
            double unitPriceVal = 0.0;
            try { unitPriceVal = Double.parseDouble(String.valueOf(spn_UnitPrice.getValue())); } catch (Exception ignored) {}
            String unitPriceStr = String.format(java.util.Locale.ROOT, "%.2f", unitPriceVal);

            // Expire Date from chooser
            java.util.Date pickedDate = jDateChooser.getDate();
            String displayDateStr = null;
            if (pickedDate != null) {
                displayDateStr = new SimpleDateFormat("dd MMM yyyy", java.util.Locale.ENGLISH).format(pickedDate);
            }
            // Convert to DB format
            String expireDateDB = (displayDateStr != null) ? DateTime.convertFromDisplayToStandard(displayDateStr) : null;

            // Min Stock Level
            String minStockStr = String.valueOf(spn_MinStock.getValue());

            // Picture: selectedId + extension
            String ext = InventoryService.getSelectedInventoryPictureExtension();
            String pictureName = (ext != null && !ext.trim().isEmpty()) ? (selectedId + ext) : "0.png";

            // Last Updated
            String lastUpdated = DateTime.getDT();

            // 2) Validation using InputValidation
            if (!InputValidation.validateCategory(category)) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Invalid category.");
                return;
            }
            if (!InputValidation.validateItem(item)) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Invalid item name.");
                return;
            }
            if (!InputValidation.validateSupplier(supplier)) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Invalid supplier.");
                return;
            }
            if (!InputValidation.validateQuantity(quantityStr)) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Quantity must be an integer >= 0.");
                return;
            }
            if (!InputValidation.validateUnitPrice(unitPriceStr)) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Unit price must be a positive number with 2 decimals.");
                return;
            }
            if (displayDateStr == null || !InputValidation.validateExpireDate(displayDateStr)) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Invalid expire date.");
                return;
            }
            if (!InputValidation.validateMinStockLevel(minStockStr)) {
                lbl_status.setBackground(new Color(255, 59, 59));
                lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
                lbl_status.setText("   Min stock level must be an integer >= 0.");
                return;
            }

            // 3) Update inventory.txt
            final String inventoryPath = FileHelper.getBaseDirectory() + "Inventory/Inventory.txt";
            List<String> allLines = FileHelper.readAllLinesToList(inventoryPath);
            if (allLines == null) allLines = new ArrayList<>();
            List<String> edited = new ArrayList<>();
            boolean updated = false;

            for (int i = 0; i < allLines.size(); i++) {
                String line = allLines.get(i);
                if (i == 0) { // header
                    edited.add(line);
                    continue;
                }
                if (line == null || line.trim().isEmpty()) {
                    edited.add(line);
                    continue;
                }
                String[] parts = line.split("~", -1);
                int idInFile = -1;
                try { idInFile = Integer.parseInt(parts[0].trim()); } catch (Exception ignored) {}

                if (idInFile == selectedId.intValue()) {
                    // Preserve existing picture if extension missing
                    String existingPic = (parts.length > 9) ? parts[9].trim() : "";
                    String picToWrite = (pictureName != null) ? pictureName : existingPic;

                    String newLine = selectedId + "~" + category + "~" + item + "~" + supplier + "~" +
                            quantityStr + "~" + unitPriceStr + "~" + expireDateDB + "~" + lastUpdated + "~" +
                            minStockStr;
                    if (parts.length > 9 || picToWrite != null) {
                        newLine = newLine + "~" + (picToWrite != null ? picToWrite : "");
                    }
                    edited.add(newLine);
                    updated = true;
                } else {
                    edited.add(line);
                }
            }

            if (updated) {
                FileHelper.editAndOverwriteFile(inventoryPath, edited);
            } else {
                // Not found: append as new line (fallback)
                String newLine = selectedId + "~" + category + "~" + item + "~" + supplier + "~" +
                        quantityStr + "~" + unitPriceStr + "~" + expireDateDB + "~" + lastUpdated + "~" +
                        minStockStr + (pictureName != null ? ("~" + pictureName) : "");
                edited.add(newLine);
                FileHelper.editAndOverwriteFile(inventoryPath, edited);
            }

            // 3.1) Log admin action: write to Admin_log.txt with next ascending ID
            String adminName = InventoryService.getCurrentAdminName();
            if (adminName == null || adminName.trim().isEmpty()) {
                adminName = "Unknown Admin";
            }
            ActivityLogger.logAdminAction(adminName, "Updated Inventory.txt data for ID: " + selectedId);

            // 4) Update status display
            lbl_status.setBackground(new Color(0, 204, 51));
            lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/success.png")));
            lbl_status.setText("   Successfully updated!");
            lbl_LastUpdate.setText("Last Update: " + lastUpdated);

            // 5) Auto close after 1 second
            Timer t = new Timer(1000, e -> {
                ((Timer) e.getSource()).stop();
                this.dispose();
            });
            t.setRepeats(false);
            t.start();
        } catch (Exception ex) {
            logger.warning("Save failed: " + ex.getMessage());
            lbl_status.setBackground(new Color(255, 59, 59));
            lbl_status.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/images/common/error.png")));
            lbl_status.setText("   Failed to update: " + ex.getMessage());
        }
    }//GEN-LAST:event_btn_saveActionPerformed

    private void txt_categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_categoriesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_categoriesActionPerformed

    private void txt_supplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_supplierActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_supplierActionPerformed

    private void cbo_supplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_supplierActionPerformed
        // Enable text field only when 'Add New' is selected; otherwise disable
        Object sel = cbo_supplier.getSelectedItem();
        boolean addNew = sel != null && "Add New".equalsIgnoreCase(sel.toString().trim());
        txt_supplier.setEnabled(addNew);
    }//GEN-LAST:event_cbo_supplierActionPerformed

    private void cbo_categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_categoriesActionPerformed
        // Enable text field only when 'Add New' is selected; otherwise disable
        Object sel = cbo_categories.getSelectedItem();
        boolean addNew = sel != null && "Add New".equalsIgnoreCase(sel.toString().trim());
        txt_categories.setEnabled(addNew);
    }//GEN-LAST:event_cbo_categoriesActionPerformed

    private void btn_uploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_uploadActionPerformed
        // Create and show the UploadItemsForm
        UploadItemsForm uploadForm = new UploadItemsForm();
        
        // Add window listener to detect when the UploadItemsForm is closed
        uploadForm.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                // Call InsertPic() when the UploadItemsForm window is closed
                InsertPic();
            }
        });
        
        uploadForm.setVisible(true);
    }//GEN-LAST:event_btn_uploadActionPerformed

    private void btn_backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_backActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btn_backActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ManageItemsForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Delete;
    private javax.swing.JButton btn_back;
    private javax.swing.JButton btn_save;
    private javax.swing.JButton btn_upload;
    private javax.swing.JComboBox<String> cbo_categories;
    private javax.swing.JComboBox<String> cbo_supplier;
    private com.toedter.calendar.JDateChooser jDateChooser;
    private javax.swing.JLabel lbl_ExpireDate;
    private javax.swing.JLabel lbl_ID;
    private javax.swing.JLabel lbl_ItemPic;
    private javax.swing.JLabel lbl_LastUpdate;
    private javax.swing.JLabel lbl_MinStock;
    private javax.swing.JLabel lbl_UnitPrice;
    private javax.swing.JLabel lbl_categories;
    private javax.swing.JLabel lbl_item;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_picture;
    private javax.swing.JLabel lbl_quantity;
    private javax.swing.JLabel lbl_status;
    private javax.swing.JLabel lbl_supplier;
    private javax.swing.JLabel lbl_title;
    private javax.swing.JPanel pnl_background;
    private javax.swing.JPanel pnl_header;
    private javax.swing.JPanel pnl_medicine;
    private javax.swing.JPanel pnl_picture;
    private javax.swing.JSpinner spn_MinStock;
    private javax.swing.JSpinner spn_UnitPrice;
    private javax.swing.JSpinner spn_quantity;
    private javax.swing.JTextField txt_categories;
    private javax.swing.JTextField txt_item;
    private javax.swing.JTextField txt_supplier;
    // End of variables declaration//GEN-END:variables
}
