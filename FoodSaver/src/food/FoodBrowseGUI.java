/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package food;

/**
 * Displays available food donations in a searchable catalogue.
 * Allows recipients to filter listings by category
 * and view individual food donation details.
 *
 * @author Jamie Sisk
 */

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class FoodBrowseGUI extends JFrame {

    private ListingManager manager;
    private FoodListingGUI previousPage;

    private JPanel foodPanel;
    private JTextField searchField;
    private JComboBox<String> categoryBox;
    private JLabel resultsLabel;

    private static final Color GREEN =
            new Color(46, 125, 50);

    private static final Color DARK_GREEN =
            new Color(53, 104, 73);

    private static final Color BACKGROUND =
            new Color(244, 247, 242);

    private static final Color DARK_GREY =
            new Color(55, 71, 79);

    public FoodBrowseGUI(ListingManager manager,
            FoodListingGUI previousPage) {

        this.manager = manager;
        this.previousPage = previousPage;

        setTitle("Food Saver - Browse Available Food");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(BACKGROUND);

        // Header

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(GREEN);

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel(
                "Food Saver - Available Food", JLabel.CENTER);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24));

        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(
                "Rescue food. Reduce waste. Support your community.",
                JLabel.CENTER);

        subtitleLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel);
        headerPanel.add(subtitleLabel);

        // Search and filter panel

        JPanel filterPanel = new JPanel(new FlowLayout());
        filterPanel.setBackground(BACKGROUND);

        searchField = new JTextField(25);

        categoryBox = new JComboBox<>(
                new String[]{"All Categories", "Meals", "Bakery"});

        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        styleButton(searchButton, GREEN);
        styleButton(clearButton, DARK_GREY);

        filterPanel.add(new JLabel("Search Food:"));
        filterPanel.add(searchField);

        filterPanel.add(new JLabel("Category:"));
        filterPanel.add(categoryBox);

        filterPanel.add(searchButton);
        filterPanel.add(clearButton);

        JPanel northPanel = new JPanel(new BorderLayout());

        northPanel.add(headerPanel, BorderLayout.NORTH);
        northPanel.add(filterPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);

        // Food catalogue

        foodPanel = new JPanel(
                new GridLayout(0, 3, 15, 15));

        foodPanel.setBackground(BACKGROUND);

        foodPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel cataloguePanel = new JPanel(new BorderLayout());

        cataloguePanel.setBackground(BACKGROUND);
        cataloguePanel.add(foodPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(cataloguePanel);

        scrollPane.setBorder(null);

        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setBackground(BACKGROUND);

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15));

        resultsLabel = new JLabel();

        JButton backButton = new JButton("Back to Food Management");

        styleButton(backButton, DARK_GREY);

        bottomPanel.add(resultsLabel, BorderLayout.WEST);
        bottomPanel.add(backButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Event listeners

        searchButton.addActionListener(e -> refreshFood());

        categoryBox.addActionListener(e -> refreshFood());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            categoryBox.setSelectedIndex(0);
            refreshFood();
        });

        backButton.addActionListener(e -> goBack());

        addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                goBack();
            }
        });

        // Automatically search while typing

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                refreshFood();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refreshFood();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refreshFood();
            }
        });

        refreshFood();
    }

    // Display available food

    public void refreshFood() {

        foodPanel.removeAll();

        String search = searchField.getText().trim()
                .toLowerCase(java.util.Locale.ROOT);

        String category = (String) categoryBox.getSelectedItem();

        int count = 0;

        for (FoodListing listing : manager.getListings()) {

            // Hide unavailable food

            if (!listing.isAvailable()) {
                continue;
            }

            // Search by title or listing ID

            boolean matchesSearch =
                    listing.getTitle().toLowerCase(
                            java.util.Locale.ROOT).contains(search)
                    || listing.getListingID().toLowerCase(
                            java.util.Locale.ROOT).contains(search);

            if (!matchesSearch) {
                continue;
            }

            // Filter by category

            if ("Meals".equals(category)
                    && !(listing instanceof MealListing)) {
                continue;
            }

            if ("Bakery".equals(category)
                    && !(listing instanceof BakeryListing)) {
                continue;
            }

            foodPanel.add(createFoodCard(listing));

            count++;
        }

        if (count == 0) {

            JLabel emptyLabel = new JLabel(
                    "No available food matches your search.");

            emptyLabel.setForeground(DARK_GREY);

            foodPanel.add(emptyLabel);
        }

        resultsLabel.setText(
                count + " available food listings");

        foodPanel.revalidate();
        foodPanel.repaint();
    }

    // Create an individual food card

    private JPanel createFoodCard(FoodListing listing) {

        JPanel card = new JPanel(new BorderLayout(8, 8));

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_GREEN),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));

        // Food name

        JTextArea nameLabel = new JTextArea(listing.getTitle());

        nameLabel.setFont(
                new Font("Arial", Font.BOLD, 17));

        nameLabel.setForeground(DARK_GREEN);
        nameLabel.setEditable(false);
        nameLabel.setOpaque(false);
        nameLabel.setLineWrap(true);
        nameLabel.setWrapStyleWord(true);
        nameLabel.setFocusable(false);
        nameLabel.setRows(2);

        card.add(nameLabel, BorderLayout.NORTH);

        // Food information

        JPanel informationPanel = new JPanel(
                new GridLayout(0, 1, 4, 4));

        informationPanel.setBackground(Color.WHITE);

        String type = listing instanceof MealListing
                ? "Meal Donation" : "Bakery Donation";

        informationPanel.add(new JLabel(type));

        informationPanel.add(new JLabel(
                "Listing ID: " + listing.getListingID()));

        informationPanel.add(new JLabel(
                "Donor: " + listing.getDonorID()));

        JLabel quantityLabel = new JLabel(
                listing.getQuantity() + " available");

        quantityLabel.setForeground(GREEN);

        quantityLabel.setFont(
                new Font("Arial", Font.BOLD, 14));

        informationPanel.add(quantityLabel);

        if (listing instanceof MealListing) {

            MealListing meal = (MealListing) listing;

            informationPanel.add(new JLabel(
                    "Dietary: " + meal.getDietaryType()));

            informationPanel.add(new JLabel(
                    "Ready by: " + meal.getPrepTime()));

        } else if (listing instanceof BakeryListing) {

            BakeryListing bakery = (BakeryListing) listing;

            informationPanel.add(new JLabel(
                    "Baked: " + bakery.getBakedDate()));

            informationPanel.add(new JLabel(
                    "Allergens: "
                    + (bakery.isContainsAllergens() ? "Yes" : "No")));
        }

        card.add(informationPanel, BorderLayout.CENTER);

        // View details button

        JButton detailsButton = new JButton("View Details");

        styleButton(detailsButton, GREEN);

        detailsButton.addActionListener(e -> {

            FoodDetailsGUI detailsPage =
                    new FoodDetailsGUI(manager, listing, this);

            detailsPage.setVisible(true);

            this.setVisible(false);
        });

        card.add(detailsButton, BorderLayout.SOUTH);

        return card;
    }

    // Return to the management page

    private void goBack() {

        previousPage.refreshTable();

        previousPage.setVisible(true);

        this.dispose();
    }

    // Button styling

    private void styleButton(JButton button, Color colour) {

        button.setBackground(colour);
        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("Arial", Font.BOLD, 12));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15));
    }
}
