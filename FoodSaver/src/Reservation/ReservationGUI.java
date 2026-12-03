/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Reservation;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author chaca
 */
public class ReservationGUI extends javax.swing.JFrame {

    public static ReservationManager manager = new ReservationManager();
    private Reservation firstDisplayedReservation;
    private Reservation secondDisplayedReservation;
    private JPanel reservationListPanel;
    private String currentFilter = "All";

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ReservationGUI.class.getName());

    /**
     * Creates new form ReservationGUI
     */
    public ReservationGUI() {
        initComponents();
        manager.loadFromFile();

        styleDashboard();
        setupDashboardLayout();

        AllBtn.addActionListener(evt -> showAllReservations());
        ActiveBtn.addActionListener(evt -> showActiveReservations());

        refreshReservationCards("All");
    }

    private void setupDashboardLayout() {

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(new Color(245, 248, 245));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Heading and action buttons
        JPanel headingRow = new JPanel(new BorderLayout());
        headingRow.setOpaque(false);

        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionButtons.setOpaque(false);
        NewRequestBtn.setText("+ Add Request");
        BackToDashboardBtn.setText("Home");
        actionButtons.add(BackToDashboardBtn);
        actionButtons.add(NewRequestBtn);

        headingRow.add(HeadingLbl, BorderLayout.WEST);
        headingRow.add(actionButtons, BorderLayout.EAST);

        // Filter buttons
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);
        filterPanel.add(AllBtn);
        filterPanel.add(ActiveBtn);
        filterPanel.add(CompleteBtn);

        // Top section
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);
        topPanel.add(headingRow);
        topPanel.add(Box.createVerticalStrut(20));
        topPanel.add(filterPanel);

        // Dynamic reservation cards
        reservationListPanel = new JPanel();
        reservationListPanel.setLayout(
                new BoxLayout(reservationListPanel, BoxLayout.Y_AXIS)
        );
        reservationListPanel.setBackground(new Color(245, 248, 245));

        JScrollPane scrollPane = new JScrollPane(reservationListPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setBackground(new Color(245, 248, 245));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Hide the two old example cards
        firstPnl.setVisible(false);
        jPanel3.setVisible(false);

        setContentPane(mainPanel);
        setSize(1100, 800);
        setMinimumSize(new Dimension(850, 650));
        setLocationRelativeTo(null);
    }

    private void styleDashboard() {

        Color background = new Color(245, 248, 245);
        Color white = Color.WHITE;
        Color darkGreen = new Color(48, 91, 65);
        Color softGreen = new Color(225, 239, 226);
        Color textColor = new Color(45, 55, 48);

        // Window
        setTitle("FoodSaver - My Reservations");
        setSize(1100, 800);
        setMinimumSize(new Dimension(950, 700));
        setLocationRelativeTo(null);

        getContentPane().setBackground(background);

        // Main heading
        HeadingLbl.setText("My Food Reservations");
        HeadingLbl.setFont(new Font("SansSerif", Font.BOLD, 28));
        HeadingLbl.setForeground(darkGreen);

        // Reservation cards
        JPanel[] cards = {firstPnl, jPanel3};

        for (JPanel card : cards) {
            card.setBackground(white);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(215, 228, 216), 1),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
            ));
        }

        // Inner panels
        Panel1Pnl.setBackground(softGreen);
        jPanel6.setBackground(softGreen);

        // Food names
        jLabel4.setFont(new Font("SansSerif", Font.BOLD, 21));
        jLabel4.setForeground(darkGreen);

        FoodLbl2.setFont(new Font("SansSerif", Font.BOLD, 21));
        FoodLbl2.setForeground(darkGreen);

        // Reservation information
        JLabel[] details = {
            ReservationIdLbl1, LocationLbl1, PickUpLbl1,
            ReservationIdLbl2, LocationLbl2, PickUpLbl2
        };

        for (JLabel label : details) {
            label.setFont(new Font("SansSerif", Font.PLAIN, 15));
            label.setForeground(textColor);
        }

        // Buttons
        JButton[] buttons = {
            NewRequestBtn, BackToDashboardBtn,
            AllBtn, ActiveBtn, CompleteBtn,
            CancelBtn1, CancelBtn2, ViewVBtn1, ViewBtn2
        };

        for (JButton button : buttons) {
            button.setFont(new Font("SansSerif", Font.BOLD, 14));
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        // Main action buttons
        // Home and New Request buttons
        JButton[] navigationButtons = {BackToDashboardBtn, NewRequestBtn};

        for (JButton button : navigationButtons) {
            button.setFont(new Font("SansSerif", Font.BOLD, 14));

            button.setBackground(Color.WHITE);
            button.setForeground(new Color(48, 91, 65));

            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

// Home button
        BackToDashboardBtn.setForeground(new Color(48, 91, 65));
        BackToDashboardBtn.setBorderPainted(false);

// View buttons (old example cards)
        ViewVBtn1.setBackground(new Color(48, 91, 65));
        ViewVBtn1.setForeground(Color.WHITE);

        ViewBtn2.setBackground(new Color(48, 91, 65));
        ViewBtn2.setForeground(Color.WHITE);

// Cancel buttons
        CancelBtn1.setBackground(new Color(250, 235, 232));
        CancelBtn2.setBackground(new Color(250, 235, 232));
        CancelBtn1.setForeground(new Color(160, 65, 55));
        CancelBtn2.setForeground(new Color(160, 65, 55));

// Filter buttons
        JButton[] filters = {AllBtn, ActiveBtn, CompleteBtn};

        for (JButton button : filters) {
            button.setBackground(new Color(225, 239, 226));
            button.setForeground(new Color(48, 91, 65));
            button.setBorderPainted(false);
            button.setOpaque(true);
            button.setContentAreaFilled(true);
        }

        // Dashboard background
        getContentPane().setBackground(background);

        // Fix button text visibility
        JButton[] allButtons = {
            NewRequestBtn, BackToDashboardBtn,
            AllBtn, ActiveBtn, CompleteBtn,
            CancelBtn1, CancelBtn2, ViewVBtn1, ViewBtn2
        };

        for (JButton button : allButtons) {
            button.setFont(new Font("SansSerif", Font.BOLD, 14));
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setEnabled(true);
        }

        NewRequestBtn.setText("+ Add Request");
        BackToDashboardBtn.setText("Home");
        AllBtn.setText("All");
        ActiveBtn.setText("Active");
        CompleteBtn.setText("Complete");
        CancelBtn1.setText("Cancel");
        CancelBtn2.setText("Cancel");
        ViewVBtn1.setText("View");
        ViewBtn2.setText("View");
    }

    private void showAllReservations() {
        refreshReservationCards("All");
    }

    private void showActiveReservations() {
        refreshReservationCards("Active");
    }

    private void showCompleteReservations() {
        refreshReservationCards("Complete");
    }

    // Display reservation data
    private void refreshReservationCards(String filter) {

        currentFilter = filter;
        reservationListPanel.removeAll();

        java.util.ArrayList<Reservation> reservations
                = new java.util.ArrayList<>();

        for (Reservation r : manager.getAllReservations()) {

            if (filter.equals("All")) {
                reservations.add(r);

            } else if (filter.equals("Active")
                    && !"Complete".equalsIgnoreCase(r.getStatus())) {
                reservations.add(r);

            } else if (filter.equals("Complete")
                    && "Complete".equalsIgnoreCase(r.getStatus())) {
                reservations.add(r);
            }
        }

        if (reservations.isEmpty()) {
            JLabel emptyLabel = new JLabel("No reservations found.");
            emptyLabel.setFont(new Font("SansSerif", Font.PLAIN, 17));
            emptyLabel.setForeground(new Color(100, 110, 100));
            emptyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            reservationListPanel.add(Box.createVerticalStrut(20));
            reservationListPanel.add(emptyLabel);

        } else {

            for (Reservation r : reservations) {

                JPanel card = new JPanel(new BorderLayout(15, 10));
                card.setBackground(Color.WHITE);
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215, 228, 216)
                        ),
                        BorderFactory.createEmptyBorder(18, 20, 18, 20)
                ));

                card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 170));
                card.setAlignmentX(Component.LEFT_ALIGNMENT);

                // Reservation details
                JPanel details = new JPanel();
                details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
                details.setOpaque(false);

                JLabel foodName = new JLabel(r.getFoodName());
                foodName.setFont(new Font("SansSerif", Font.BOLD, 21));
                foodName.setForeground(new Color(48, 91, 65));

                JLabel id = new JLabel(
                        "Reservation ID: " + r.getReservationID()
                );

                JLabel location = new JLabel(
                        "Location: " + r.getPickupLocation()
                );

                JLabel pickup = new JLabel(
                        "Pickup: " + r.getPickupDate() + " " + r.getPickupTime()
                );

                JLabel status = new JLabel("Status: " + r.getStatus());

                details.add(foodName);
                details.add(Box.createVerticalStrut(8));
                details.add(id);
                details.add(location);
                details.add(pickup);
                details.add(status);

                // Card buttons
                JPanel buttons = new JPanel(
                        new FlowLayout(FlowLayout.RIGHT)
                );
                buttons.setOpaque(false);

                JButton viewButton = new JButton("View");
                JButton cancelButton = new JButton("Cancel");

// View button styling
                viewButton.setFont(new Font("SansSerif", Font.BOLD, 14));
                viewButton.setBackground(new Color(48, 91, 65));
                viewButton.setForeground(Color.WHITE);
                viewButton.setOpaque(true);
                viewButton.setContentAreaFilled(true);
                viewButton.setBorderPainted(false);
                viewButton.setFocusPainted(false);
                viewButton.setEnabled(true);

// Cancel button styling
                cancelButton.setFont(new Font("SansSerif", Font.BOLD, 14));
                cancelButton.setBackground(new Color(250, 235, 232));
                cancelButton.setForeground(new Color(160, 65, 55));
                cancelButton.setOpaque(true);
                cancelButton.setContentAreaFilled(true);
                cancelButton.setBorderPainted(false);
                cancelButton.setFocusPainted(false);

                viewButton.setBackground(new Color(48, 91, 65));
                viewButton.setForeground(Color.WHITE);
                viewButton.setFocusPainted(false);

                cancelButton.setBackground(new Color(250, 235, 232));
                cancelButton.setForeground(new Color(160, 65, 55));
                cancelButton.setFocusPainted(false);

                buttons.add(cancelButton);
                buttons.add(viewButton);

                // View reservation
                viewButton.addActionListener(evt -> {
                    ViewGUI viewPage = new ViewGUI(this, r);
                    viewPage.setLocationRelativeTo(this);
                    viewPage.setVisible(true);
                    this.setVisible(false);
                });

                // Cancel reservation
                cancelButton.addActionListener(evt -> {

                    int confirm = JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to cancel this reservation?",
                            "Cancel Reservation",
                            JOptionPane.YES_NO_OPTION
                    );

                    if (confirm == JOptionPane.YES_OPTION) {
                        manager.deleteReservation(r.getReservationID());
                        manager.saveToFile();
                        refreshReservationCards(currentFilter);

                        JOptionPane.showMessageDialog(
                                this,
                                "Reservation cancelled successfully!"
                        );
                    }
                });

                card.add(details, BorderLayout.CENTER);
                card.add(buttons, BorderLayout.SOUTH);

                reservationListPanel.add(card);
                reservationListPanel.add(Box.createVerticalStrut(15));
            }
        }

        reservationListPanel.revalidate();
        reservationListPanel.repaint();
    }

    /**
     * This method is called from within the constructor
     */
    @SuppressWarnings("unchecked")


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        NewRequestBtn = new javax.swing.JButton();
        BackToDashboardBtn = new javax.swing.JButton();
        firstPnl = new javax.swing.JPanel();
        Panel1Pnl = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        CancelBtn1 = new javax.swing.JButton();
        ViewVBtn1 = new javax.swing.JButton();
        ReservationIdLbl1 = new javax.swing.JLabel();
        LocationLbl1 = new javax.swing.JLabel();
        PickUpLbl1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        FoodLbl2 = new javax.swing.JLabel();
        ViewBtn2 = new javax.swing.JButton();
        CancelBtn2 = new javax.swing.JButton();
        ReservationIdLbl2 = new javax.swing.JLabel();
        LocationLbl2 = new javax.swing.JLabel();
        PickUpLbl2 = new javax.swing.JLabel();
        HeadingLbl = new javax.swing.JLabel();
        AllBtn = new javax.swing.JButton();
        ActiveBtn = new javax.swing.JButton();
        CompleteBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        NewRequestBtn.setText("+ Add Request");
        NewRequestBtn.addActionListener(this::NewRequestBtnActionPerformed);

        BackToDashboardBtn.setText("home");
        BackToDashboardBtn.addActionListener(this::BackToDashboardBtnActionPerformed);

        firstPnl.setBackground(new java.awt.Color(204, 204, 204));

        jLabel4.setText("Vegetable Box");

        javax.swing.GroupLayout Panel1PnlLayout = new javax.swing.GroupLayout(Panel1Pnl);
        Panel1Pnl.setLayout(Panel1PnlLayout);
        Panel1PnlLayout.setHorizontalGroup(
            Panel1PnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel1PnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(367, Short.MAX_VALUE))
        );
        Panel1PnlLayout.setVerticalGroup(
            Panel1PnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Panel1PnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                .addContainerGap())
        );

        CancelBtn1.setText("Cancel");
        CancelBtn1.addActionListener(this::CancelBtn1ActionPerformed);

        ViewVBtn1.setText("View");
        ViewVBtn1.addActionListener(this::ViewVBtn1ActionPerformed);

        ReservationIdLbl1.setText("Reservation ID : FS001");

        LocationLbl1.setText("Location: NCI Campus");

        PickUpLbl1.setText("PIckup:12.30PM");

        javax.swing.GroupLayout firstPnlLayout = new javax.swing.GroupLayout(firstPnl);
        firstPnl.setLayout(firstPnlLayout);
        firstPnlLayout.setHorizontalGroup(
            firstPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(firstPnlLayout.createSequentialGroup()
                .addGroup(firstPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(firstPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, firstPnlLayout.createSequentialGroup()
                            .addGap(279, 279, 279)
                            .addComponent(CancelBtn1)
                            .addGap(18, 18, 18)
                            .addComponent(ViewVBtn1))
                        .addGroup(firstPnlLayout.createSequentialGroup()
                            .addGap(16, 16, 16)
                            .addComponent(jLabel2)))
                    .addGroup(firstPnlLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(firstPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Panel1Pnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LocationLbl1)
                            .addComponent(ReservationIdLbl1)
                            .addComponent(PickUpLbl1))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        firstPnlLayout.setVerticalGroup(
            firstPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(firstPnlLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Panel1Pnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ReservationIdLbl1, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LocationLbl1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PickUpLbl1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(firstPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CancelBtn1)
                    .addComponent(ViewVBtn1))
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));

        FoodLbl2.setText("Random Box");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FoodLbl2, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(340, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(FoodLbl2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );

        ViewBtn2.setText("View");
        ViewBtn2.addActionListener(this::ViewBtn2ActionPerformed);

        CancelBtn2.setText("Cancel");
        CancelBtn2.addActionListener(this::CancelBtn2ActionPerformed);

        ReservationIdLbl2.setText("Reservation ID : FS002");

        LocationLbl2.setText("Location: NCI Campus");

        PickUpLbl2.setText("PIckup:12.00PM");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(277, 277, 277)
                        .addComponent(CancelBtn2)
                        .addGap(18, 18, 18)
                        .addComponent(ViewBtn2))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(ReservationIdLbl2))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LocationLbl2))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(PickUpLbl2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ReservationIdLbl2, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LocationLbl2, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(PickUpLbl2)
                .addGap(8, 8, 8)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ViewBtn2)
                    .addComponent(CancelBtn2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        HeadingLbl.setText("Your Food Request");

        AllBtn.setText("All");

        ActiveBtn.setText("Active");

        CompleteBtn.setText("Complete");
        CompleteBtn.addActionListener(this::CompleteBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(HeadingLbl)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(AllBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(CompleteBtn)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ActiveBtn)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(BackToDashboardBtn)
                                .addGap(26, 26, 26)
                                .addComponent(NewRequestBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(firstPnl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NewRequestBtn)
                    .addComponent(BackToDashboardBtn)
                    .addComponent(HeadingLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AllBtn)
                    .addComponent(ActiveBtn)
                    .addComponent(CompleteBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(firstPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CompleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CompleteBtnActionPerformed
        showCompleteReservations();
    }//GEN-LAST:event_CompleteBtnActionPerformed

    private void CancelBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelBtn2ActionPerformed
        if (secondDisplayedReservation != null) {
            int confirm = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel this reservation?",
                    "Cancel Reservation",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                Reservation reservation = secondDisplayedReservation;

                manager.deleteReservation(reservation.getReservationID());
                manager.saveToFile();
                refreshReservationCards("All");

                javax.swing.JOptionPane.showMessageDialog(
                        this, "Reservation cancelled successfully!");
            }
        }
    }//GEN-LAST:event_CancelBtn2ActionPerformed

    private void ViewBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewBtn2ActionPerformed
        if (secondDisplayedReservation != null) {
            ViewGUI view = new ViewGUI(this, secondDisplayedReservation);
            view.setLocationRelativeTo(this);
            view.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_ViewBtn2ActionPerformed

    private void ViewVBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewVBtn1ActionPerformed
        if (firstDisplayedReservation != null) {
            ViewGUI view = new ViewGUI(this, firstDisplayedReservation);
            view.setLocationRelativeTo(this);
            view.setVisible(true);
            this.setVisible(false);
        }
    }//GEN-LAST:event_ViewVBtn1ActionPerformed

    private void BackToDashboardBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackToDashboardBtnActionPerformed

        main.MainMenuForm home = new main.MainMenuForm();
        home.setLocationRelativeTo(null);
        home.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_BackToDashboardBtnActionPerformed

    private void NewRequestBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NewRequestBtnActionPerformed
        NewRequestGUI newRequest = new NewRequestGUI();
        newRequest.setLocationRelativeTo(this);
        newRequest.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_NewRequestBtnActionPerformed

    private void CancelBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelBtn1ActionPerformed
        if (firstDisplayedReservation != null) {

            int confirm = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel this reservation?",
                    "Cancel Reservation",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                Reservation reservation = firstDisplayedReservation;

                manager.deleteReservation(reservation.getReservationID());
                manager.saveToFile();
                refreshReservationCards("All");

                javax.swing.JOptionPane.showMessageDialog(
                        this, "Reservation cancelled successfully!");
            }
        }
    }//GEN-LAST:event_CancelBtn1ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ReservationGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ActiveBtn;
    private javax.swing.JButton AllBtn;
    private javax.swing.JButton BackToDashboardBtn;
    private javax.swing.JButton CancelBtn1;
    private javax.swing.JButton CancelBtn2;
    private javax.swing.JButton CompleteBtn;
    private javax.swing.JLabel FoodLbl2;
    private javax.swing.JLabel HeadingLbl;
    private javax.swing.JLabel LocationLbl1;
    private javax.swing.JLabel LocationLbl2;
    private javax.swing.JButton NewRequestBtn;
    private javax.swing.JPanel Panel1Pnl;
    private javax.swing.JLabel PickUpLbl1;
    private javax.swing.JLabel PickUpLbl2;
    private javax.swing.JLabel ReservationIdLbl1;
    private javax.swing.JLabel ReservationIdLbl2;
    private javax.swing.JButton ViewBtn2;
    private javax.swing.JButton ViewVBtn1;
    private javax.swing.JPanel firstPnl;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel6;
    // End of variables declaration//GEN-END:variables
}
