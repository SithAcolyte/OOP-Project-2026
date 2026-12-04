/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package food;

/**
 * Displays detailed information about a selected food donation.
 * Validates recipient identifiers and requested quantities
 * before opening the Requests and Collections reservation form.
 *
 * @author Jamie Sisk
 */
import Reservation.NewRequestGUI;
import users.UserManager_ash;
import users.User_ash;
import users.Recipient_ash;
import javax.swing.*;
import java.awt.*;

public class FoodDetailsGUI extends JFrame {

    private ListingManager manager;
    private FoodListing listing;
    private FoodBrowseGUI previousPage;

    private JSpinner quantitySpinner;
    private JTextField recipientField;
    private JLabel availableLabel;
    private JButton reserveButton;

    private static final Color GREEN =
            new Color(46, 125, 50);

    private static final Color DARK_GREEN =
            new Color(53, 104, 73);

    private static final Color BACKGROUND =
            new Color(244, 247, 242);

    private static final Color DARK_GREY =
            new Color(55, 71, 79);

    public FoodDetailsGUI(ListingManager manager,
            FoodListing listing,
            FoodBrowseGUI previousPage) {

        this.manager = manager;
        this.listing = listing;
        this.previousPage = previousPage;

        setTitle("Food Saver - Food Details");
        setSize(650, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(BACKGROUND);

        // Header

        JLabel headerLabel = new JLabel(
                "Food Saver - Food Details",
                JLabel.CENTER);

        headerLabel.setOpaque(true);
        headerLabel.setBackground(GREEN);
        headerLabel.setForeground(Color.WHITE);

        headerLabel.setFont(
                new Font("Arial", Font.BOLD, 22));

        headerLabel.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(headerLabel, BorderLayout.NORTH);

        // Main content

        JPanel contentPanel = new JPanel();

        contentPanel.setLayout(
                new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        contentPanel.setBackground(BACKGROUND);

        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel foodName = new JLabel(listing.getTitle());

        foodName.setFont(
                new Font("Arial", Font.BOLD, 24));

        foodName.setForeground(DARK_GREEN);
        foodName.setAlignmentX(Component.LEFT_ALIGNMENT);

        contentPanel.add(foodName);

        contentPanel.add(Box.createVerticalStrut(10));

        JLabel donationLabel = new JLabel(
                "Available for free collection");

        donationLabel.setForeground(GREEN);

        donationLabel.setFont(
                new Font("Arial", Font.BOLD, 15));

        donationLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        contentPanel.add(donationLabel);

        contentPanel.add(Box.createVerticalStrut(20));

        // Food details

        JPanel detailsPanel = new JPanel(
                new GridLayout(0, 2, 10, 10));

        detailsPanel.setBackground(BACKGROUND);

        detailsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        detailsPanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(DARK_GREEN),
                        "Donation Information"));

        addDetail(detailsPanel, "Listing ID:",
                listing.getListingID());

        addDetail(detailsPanel, "Donor ID:",
                listing.getDonorID());

        addDetail(detailsPanel, "Food Type:",
                listing instanceof MealListing ? "Meal" : "Bakery");

        detailsPanel.add(new JLabel("Available Quantity:"));

        availableLabel = new JLabel(
                String.valueOf(listing.getQuantity()));

        availableLabel.setForeground(GREEN);

        detailsPanel.add(availableLabel);

        if (listing instanceof MealListing) {

            MealListing meal = (MealListing) listing;

            addDetail(detailsPanel, "Dietary Type:",
                    meal.getDietaryType());

            addDetail(detailsPanel, "Ready By:",
                    meal.getPrepTime());

        } else if (listing instanceof BakeryListing) {

            BakeryListing bakery = (BakeryListing) listing;

            addDetail(detailsPanel, "Baked Date:",
                    bakery.getBakedDate());

            addDetail(detailsPanel, "Contains Allergens:",
                    bakery.isContainsAllergens() ? "Yes" : "No");
        }

        contentPanel.add(detailsPanel);

        contentPanel.add(Box.createVerticalStrut(20));

        // Reservation form

        JPanel reservationPanel = new JPanel(
                new GridLayout(0, 2, 10, 10));

        reservationPanel.setBackground(BACKGROUND);

        reservationPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        reservationPanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(DARK_GREEN),
                        "Reservation Details"));

        reservationPanel.add(new JLabel("Recipient ID:"));

        recipientField = new JTextField();

        reservationPanel.add(recipientField);

        reservationPanel.add(new JLabel("Quantity Required:"));

        quantitySpinner = new JSpinner(
                new SpinnerNumberModel(
                        1,
                        1,
                        Math.max(1, listing.getQuantity()),
                        1));

        quantitySpinner.setEnabled(listing.isAvailable());

        reservationPanel.add(quantitySpinner);

        contentPanel.add(reservationPanel);

        contentPanel.add(Box.createVerticalGlue());

        add(new JScrollPane(contentPanel), BorderLayout.CENTER);

        // Buttons

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.setBackground(BACKGROUND);

        reserveButton = new JButton("Continue Reservation");

        JButton backButton = new JButton("Back to Available Food");

        styleButton(reserveButton, GREEN);
        styleButton(backButton, DARK_GREY);

        reserveButton.setEnabled(listing.isAvailable());

        buttonPanel.add(reserveButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Event listeners

        reserveButton.addActionListener(e -> reserveFood());

        backButton.addActionListener(e -> goBack());

        addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                goBack();
            }
        });
    }

    // Add information to the details panel

    private void addDetail(JPanel panel,
            String label, String value) {

        JLabel nameLabel = new JLabel(label);

        nameLabel.setFont(
                new Font("Arial", Font.BOLD, 13));

        panel.add(nameLabel);
        panel.add(new JLabel(value));
    }

    // Validate reservation request

    private void reserveFood() {

        String recipientID = recipientField.getText().trim();

        if (recipientID.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter your Recipient ID.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }
            
            UserManager_ash userManager =
        UserManager_ash.getSharedInstance();

User_ash recipient = userManager.findUser(recipientID);

if (!(recipient instanceof Recipient_ash)) {
    JOptionPane.showMessageDialog(this,
            "Please enter a valid registered recipient ID.",
            "Invalid Recipient",
            JOptionPane.ERROR_MESSAGE);
    return;
}

String requesterName = recipient.getName();
        

        try {

            quantitySpinner.commitEdit();

        } catch (java.text.ParseException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid quantity.");

            return;
        }

        int requestedQuantity =
                (Integer) quantitySpinner.getValue();

        FoodListing currentListing =
                manager.searchListing(listing.getListingID());

        if (currentListing == null
                || !currentListing.isAvailable()) {

            JOptionPane.showMessageDialog(this,
                    "This food is no longer available.");

            return;
        }
        
        

        if (requestedQuantity <= 0
                || requestedQuantity > currentListing.getQuantity()) {

            JOptionPane.showMessageDialog(this,
                    "The requested quantity is not available.");

            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(this,
                "Food: " + currentListing.getTitle()
                + "\nRecipient ID: " + recipientID
                + "\nQuantity: " + requestedQuantity
                + "\nDonor: " + currentListing.getDonorID()
                + "\n\nPrepare this reservation request?",
                "Review Reservation",
                JOptionPane.YES_NO_OPTION);

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }


        // Open the Requests and Collections reservation form
        NewRequestGUI requestPage = new NewRequestGUI(
                currentListing.getTitle(),
                requesterName,
                this
        );

        requestPage.setLocationRelativeTo(null);
        requestPage.setVisible(true);

        this.setVisible(false);
    }

    // Return to food catalogue

    private void goBack() {

        previousPage.refreshFood();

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