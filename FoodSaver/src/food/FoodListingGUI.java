
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package food;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Provides the main graphical interface for managing food donations.
 * Supports CRUD operations, input validation, persistent file
 * storage and navigation to the food catalogue.
 *
 * @author Jamie Sisk
 */

public class FoodListingGUI extends JFrame {

    private ListingManager manager;
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField idField;
    private JTextField titleField;
    private JTextField quantityField;
    private JTextField donorField;
    private JTextField extraField;
    private JTextField prepTimeField;

    private JComboBox<String> typeComboBox;
    private JCheckBox allergensCheckBox;

    private static final String FILE_NAME
            = "food_donations.txt";
    
private static final Color GREEN = new Color(46, 125, 50);
private static final Color DARK_GREEN = new Color(53, 104, 73);
private static final Color BACKGROUND = new Color(244, 247, 242);
private static final Color LIGHT_GREEN = new Color(234, 242, 232);
private static final Color BLUE = new Color(25, 118, 210);
private static final Color ORANGE = new Color(230, 162, 60);
private static final Color RED = new Color(198, 40, 40);
private static final Color GREY = new Color(117, 117, 117);
private static final Color DARK_GREY = new Color(55, 71, 79);

    public FoodListingGUI() {

        manager = new ListingManager();

        setTitle("Food Saver - Section 1: Food Listing Management");
        setSize(1250, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BACKGROUND);

        // Title
        JLabel titleLabel = new JLabel(
                "Food Listing Management (Jamie Sisk - 25305913)",
                JLabel.CENTER);

        titleLabel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        titleLabel.setOpaque(true);
        titleLabel.setBackground(GREEN);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);

        // Table
        String[] columnNames = {
            "ID",
            "Type",
            "Title",
            "Quantity",
            "Donor ID",
            "Extra Details",
            "Availability"
        };

        tableModel = new DefaultTableModel(columnNames, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setBackground(Color.WHITE);
        table.setForeground(DARK_GREY);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(28);

        table.setSelectionBackground(new Color(190, 220, 190));
        table.setSelectionForeground(Color.BLACK);

        table.setGridColor(new Color(220, 230, 220));
        table.setShowVerticalLines(false);

        table.getTableHeader().setBackground(DARK_GREEN);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setOpaque(true);

        table.getTableHeader().setPreferredSize(
            new Dimension(0, 32));
        
        table.setDefaultRenderer(Object.class,
        new DefaultTableCellRenderer() {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            Component c = super.getTableCellRendererComponent(
                    table, value, isSelected,
                    hasFocus, row, column);

            if (!isSelected) {
                c.setBackground(row % 2 == 0
                        ? Color.WHITE : LIGHT_GREEN);
                c.setForeground(DARK_GREY);
            }

            return c;
        }
    });
        
        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);
        
        table.getColumnModel().getColumn(6).setCellRenderer(
        new DefaultTableCellRenderer() {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            super.getTableCellRendererComponent(
                    table, value, isSelected,
                    hasFocus, row, column);

            setHorizontalAlignment(SwingConstants.CENTER);
            setFont(new Font("Arial", Font.BOLD, 12));

            if (!isSelected) {
                setBackground(row % 2 == 0
                        ? Color.WHITE : LIGHT_GREEN);
            }

            if ("Available".equals(value)) {
                setForeground(GREEN);
            } else {
                setForeground(RED);
            }

            return this;
        }
    });
        
        
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(2).setPreferredWidth(220);
        table.getColumnModel().getColumn(3).setPreferredWidth(70);
        table.getColumnModel().getColumn(4).setPreferredWidth(90);
        table.getColumnModel().getColumn(5).setPreferredWidth(350);
        table.getColumnModel().getColumn(6).setPreferredWidth(110);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Control panel
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(BACKGROUND);
        controlPanel.setLayout(new GridLayout(4, 4, 5, 5));

        controlPanel.setBorder(
        BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(DARK_GREEN),
                "Manage Food Donations (CRUD)",
                0,
                0,
                new Font("Arial", Font.BOLD, 13),
                DARK_GREEN));

        controlPanel.add(new JLabel("Listing ID:"));
        idField = new JTextField();
        controlPanel.add(idField);

        controlPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        controlPanel.add(titleField);

        controlPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        controlPanel.add(quantityField);

        controlPanel.add(new JLabel("Donor ID:"));
        donorField = new JTextField();
        controlPanel.add(donorField);

        controlPanel.add(new JLabel("Listing Type:"));
        typeComboBox = new JComboBox<>(
                new String[]{"Meal Listing", "Bakery Listing"});
        controlPanel.add(typeComboBox);

        controlPanel.add(new JLabel("Dietary / Baked Date:"));
        extraField = new JTextField();
        controlPanel.add(extraField);

        controlPanel.add(new JLabel("Ready By (Meal):"));
        prepTimeField = new JTextField();
        controlPanel.add(prepTimeField);

        controlPanel.add(new JLabel("Allergens (Bakery):"));
        allergensCheckBox = new JCheckBox("Contains allergens");
        allergensCheckBox.setBackground(BACKGROUND);
        controlPanel.add(allergensCheckBox);
        

        allergensCheckBox.setEnabled(false);

        // Enable fields according to listing type
        typeComboBox.addActionListener(e -> {

            boolean isMeal = "Meal Listing".equals(
                    typeComboBox.getSelectedItem());

            prepTimeField.setEnabled(isMeal);
            allergensCheckBox.setEnabled(!isMeal);
        });

        // Button panel
        JPanel buttonPanel = new JPanel(
        new GridLayout(2, 5, 5, 5));
        buttonPanel.setBackground(BACKGROUND);

        JButton addButton = new JButton("Add Listing");
        JButton searchButton = new JButton("Search by ID");
        JButton updateButton = new JButton("Update Quantity");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");
        JButton saveButton = new JButton("Save to File");
        JButton loadButton = new JButton("Load from File");
        JButton browseButton = new JButton("Browse Food");
        JButton homeButton = new JButton("Home/Menu");
        
        styleButton(addButton, GREEN);
        styleButton(searchButton, BLUE);
        styleButton(updateButton, ORANGE);
        styleButton(deleteButton, RED);
        styleButton(clearButton, GREY);
        styleButton(saveButton, GREEN);
        styleButton(loadButton, BLUE);
        styleButton(browseButton, GREEN);
        styleButton(homeButton, DARK_GREY);
        
        updateButton.setForeground(Color.BLACK);

        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(browseButton);
        buttonPanel.add(homeButton);

        JPanel southPanel = new JPanel(new BorderLayout());

        southPanel.add(controlPanel, BorderLayout.CENTER);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(southPanel, BorderLayout.SOUTH);

        // Add listing
        addButton.addActionListener(e -> {

            try {

                String id = idField.getText().trim();
                String title = titleField.getText().trim();

                int quantity = Integer.parseInt(
                        quantityField.getText().trim());

                String donor = donorField.getText().trim();
                String extra = extraField.getText().trim();
                String prepTime = prepTimeField.getText().trim();

                String type = (String) typeComboBox.getSelectedItem();

                if (id.isEmpty() || title.isEmpty()
                        || donor.isEmpty() || extra.isEmpty()) {

                    JOptionPane.showMessageDialog(this,
                            "Please complete all required fields!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                    return;
                }

                if (quantity <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Quantity must be greater than zero!");

                    return;
                }

                if (manager.searchListing(id) != null) {

                    JOptionPane.showMessageDialog(this,
                            "Listing ID already exists!");

                    return;
                }

                // Prevent commas breaking file storage
                if (id.contains(",") || title.contains(",")
                        || donor.contains(",") || extra.contains(",")
                        || prepTime.contains(",")) {

                    JOptionPane.showMessageDialog(this,
                            "Please do not use commas in input fields.");

                    return;
                }

                FoodListing newListing;

                if ("Meal Listing".equals(type)) {

                    if (prepTime.isEmpty()) {

                        JOptionPane.showMessageDialog(this,
                                "Please enter a preparation time.");

                        return;
                    }

                    newListing = new MealListing(
                            id,
                            title,
                            quantity,
                            donor,
                            extra,
                            prepTime);

                } else {

                    newListing = new BakeryListing(
                            id,
                            title,
                            quantity,
                            donor,
                            allergensCheckBox.isSelected(),
                            extra);
                }

                manager.addListing(newListing);

                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(this,
                        "Listing added successfully!");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Please enter a valid whole number for quantity.",
                        "Format Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Search listing
        searchButton.addActionListener(e -> {

            String searchId = idField.getText().trim();

            if (searchId.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Enter a Listing ID to search.");

                return;
            }

            FoodListing found = manager.searchListing(searchId);

            if (found != null) {

                for (int i = 0; i < tableModel.getRowCount(); i++) {

                    if (found.getListingID().equalsIgnoreCase(
                            tableModel.getValueAt(i, 0).toString())) {

                        table.setRowSelectionInterval(i, i);
                        table.scrollRectToVisible(
                                table.getCellRect(i, 0, true));

                        break;
                    }
                }

                // Demonstrates use of the Collectable interface
                Collectable collectable = found;

                JOptionPane.showMessageDialog(this,
                        "Listing Found:\n" + found.getDetails()
                        + "\nAvailable for Collection: "
                        + (collectable.isAvailable() ? "Yes" : "No"),
                        "Search Result",
                        JOptionPane.INFORMATION_MESSAGE);

            } else {

                JOptionPane.showMessageDialog(this,
                        "No listing found with ID: " + searchId);
            }
        });

        // Update quantity
        updateButton.addActionListener(e -> updateQuantity());

        // Delete listing
        deleteButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(this,
                        "Please select a row in the table to delete.",
                        "Selection Required",
                        JOptionPane.WARNING_MESSAGE);

                return;
            }

            String id = (String) tableModel.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete listing " + id + "?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            if (!manager.deleteListing(id)) {

                JOptionPane.showMessageDialog(this,
                        "Listing not found!");

                return;
            }

            refreshTable();

            JOptionPane.showMessageDialog(this,
                    "Listing deleted successfully!");
        });

        // Clear fields
        clearButton.addActionListener(e -> clearFields());

        // Save listings
        saveButton.addActionListener(e -> saveToFile());

        // Load listings
        loadButton.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Loading will replace the current listings. Continue?",
                    "Load Listings",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                loadFromFile();
            }
        });
        
        //Browse available food
        
        browseButton.addActionListener(e -> {
            
            FoodBrowseGUI browsePage =
                    new FoodBrowseGUI(manager, this);
            
            browsePage.setVisible(true);
            
            
            this.setVisible(false);
            
            
        });

        // Return to main menu
        homeButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(this,
                    "Save listings before returning to the main menu?",
                    "Save Listings",
                    JOptionPane.YES_NO_CANCEL_OPTION);

            if (choice == JOptionPane.CANCEL_OPTION
                    || choice == JOptionPane.CLOSED_OPTION) {
                return;
            }

            if (choice == JOptionPane.YES_OPTION) {

                if (!saveToFile()) {
                    return;
                }
            }

            main.MainMenuForm menu = new main.MainMenuForm();

            menu.setLocationRelativeTo(null);
            menu.setVisible(true);

            this.dispose();
        });

        // Load saved listings or sample data
        if (new File(FILE_NAME).exists()) {
            loadFromFile();
        } else {
            loadSampleData();
        }
    }

    private void styleButton(JButton button, Color colour) {

    button.setBackground(colour);
    button.setForeground(Color.WHITE);

    button.setFont(new Font("Arial", Font.BOLD, 12));

    button.setFocusPainted(false);
    button.setBorderPainted(false);
    button.setContentAreaFilled(true);
    button.setOpaque(true);

    button.setCursor(
            new Cursor(Cursor.HAND_CURSOR));

    button.setBorder(
            BorderFactory.createEmptyBorder(10, 12, 10, 12));
}
    // Update quantity - second user input form
    private void updateQuantity() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a listing to update.");

            return;
        }

        String id = (String) tableModel.getValueAt(selectedRow, 0);

        FoodListing listing = manager.searchListing(id);

        if (listing == null) {

            JOptionPane.showMessageDialog(this,
                    "Listing not found!");

            return;
        }

        JTextField newQuantityField = new JTextField(
                String.valueOf(listing.getQuantity()));

        JPanel updatePanel = new JPanel(
                new GridLayout(3, 2, 5, 5));

        updatePanel.add(new JLabel("Listing ID:"));
        updatePanel.add(new JLabel(listing.getListingID()));

        updatePanel.add(new JLabel("Food:"));
        updatePanel.add(new JLabel(listing.getTitle()));

        updatePanel.add(new JLabel("New Quantity:"));
        updatePanel.add(newQuantityField);

        int result = JOptionPane.showConfirmDialog(this,
                updatePanel,
                "Update Food Quantity",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int newQuantity = Integer.parseInt(
                    newQuantityField.getText().trim());

            if (newQuantity < 0) {

                JOptionPane.showMessageDialog(this,
                        "Quantity cannot be negative!");

                return;
            }

            if (manager.updateListingQuantity(id, newQuantity)) {

                refreshTable();

                JOptionPane.showMessageDialog(this,
                        "Listing quantity updated successfully!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Unable to update listing.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid whole number.",
                    "Format Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Refresh table
    public void refreshTable() {

        tableModel.setRowCount(0);

        for (FoodListing l : manager.getListings()) {

            String type = l instanceof MealListing
                    ? "Meal" : "Bakery";

            String extraInfo = "";

            if (l instanceof MealListing) {

                MealListing m = (MealListing) l;

                extraInfo = "Dietary: " + m.getDietaryType()
                        + " | Ready By: " + m.getPrepTime();

            } else if (l instanceof BakeryListing) {

                BakeryListing b = (BakeryListing) l;

                extraInfo = "Baked Date: " + b.getBakedDate()
                        + " | Allergens: "
                        + (b.isContainsAllergens() ? "Yes" : "No");
            }

            Collectable collectable = l;

            Object[] rowData = {
                l.getListingID(),
                type,
                l.getTitle(),
                l.getQuantity(),
                l.getDonorID(),
                extraInfo,
                collectable.isAvailable()
                ? "Available" : "Unavailable"
            };

            tableModel.addRow(rowData);
        }
    }

    // Clear input fields
    private void clearFields() {

        idField.setText("");
        titleField.setText("");
        quantityField.setText("");
        donorField.setText("");
        extraField.setText("");
        prepTimeField.setText("");

        allergensCheckBox.setSelected(false);
        typeComboBox.setSelectedIndex(0);
    }

    // Load sample data
    private void loadSampleData() {

        manager.addListing(new MealListing(
                "M001",
                "Vegan Buddha Bowl",
                5,
                "DNR-101",
                "Vegan",
                "19:30"));

        manager.addListing(new BakeryListing(
                "B001",
                "Sourdough Bread Loaf",
                8,
                "DNR-102",
                true,
                "2026-12-02"));

        refreshTable();
    }

    // Save listings to file
    private boolean saveToFile() {

        try (BufferedWriter writer
                = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (FoodListing l : manager.getListings()) {

                if (l instanceof MealListing) {

                    MealListing m = (MealListing) l;

                    writer.write("MEAL,"
                            + m.getListingID() + ","
                            + m.getTitle() + ","
                            + m.getQuantity() + ","
                            + m.getDonorID() + ","
                            + m.getDietaryType() + ","
                            + m.getPrepTime());

                    writer.newLine();

                } else if (l instanceof BakeryListing) {

                    BakeryListing b = (BakeryListing) l;

                    writer.write("BAKERY,"
                            + b.getListingID() + ","
                            + b.getTitle() + ","
                            + b.getQuantity() + ","
                            + b.getDonorID() + ","
                            + b.isContainsAllergens() + ","
                            + b.getBakedDate());

                    writer.newLine();
                }
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error saving file: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

            return false;
        }

        JOptionPane.showMessageDialog(this,
                "Listings saved to file successfully!");

        return true;
    }

    // Load listings from file
    private void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            JOptionPane.showMessageDialog(this,
                    "No saved file found.");

            return;
        }

        ArrayList<FoodListing> loadedListings
                = new ArrayList<>();

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);

                if (parts.length != 7) {

                    throw new IllegalArgumentException(
                            "Invalid file record.");
                }

                String type = parts[0];
                String id = parts[1];
                String title = parts[2];

                int quantity = Integer.parseInt(parts[3]);

                String donor = parts[4];

                if (quantity < 0) {

                    throw new IllegalArgumentException(
                            "Quantity cannot be negative.");
                }

                for (FoodListing existing : loadedListings) {

                    if (existing.getListingID().equalsIgnoreCase(id)) {

                        throw new IllegalArgumentException(
                                "Duplicate listing ID: " + id);
                    }
                }

                if ("MEAL".equals(type)) {

                    loadedListings.add(new MealListing(
                            id,
                            title,
                            quantity,
                            donor,
                            parts[5],
                            parts[6]));

                } else if ("BAKERY".equals(type)) {

                    if (!parts[5].equalsIgnoreCase("true")
                            && !parts[5].equalsIgnoreCase("false")) {

                        throw new IllegalArgumentException(
                                "Invalid allergen information.");
                    }

                    boolean allergens
                            = Boolean.parseBoolean(parts[5]);

                    loadedListings.add(new BakeryListing(
                            id,
                            title,
                            quantity,
                            donor,
                            allergens,
                            parts[6]));

                } else {

                    throw new IllegalArgumentException(
                            "Unknown listing type.");
                }
            }

            if (scanner.ioException() != null) {
                throw scanner.ioException();
            }

            manager.clearListings();

            for (FoodListing listing : loadedListings) {
                manager.addListing(listing);
            }

            refreshTable();

            JOptionPane.showMessageDialog(this,
                    "Listings loaded from file successfully!");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error loading file: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Standalone testing
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FoodListingGUI().setVisible(true);
        });
    }
}
