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
        CompleteBtn.addActionListener(evt -> showCompleteReservations());

        refreshReservationCards("All");
    }

    private void setupDashboardLayout() {

        Color background = new Color(245, 248, 245);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(background);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JPanel headingRow = new JPanel(new BorderLayout());
        headingRow.setOpaque(false);

        JPanel actionButtons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionButtons.setOpaque(false);

        actionButtons.add(BackToDashboardBtn);
        actionButtons.add(NewRequestBtn);

        headingRow.add(HeadingLbl, BorderLayout.WEST);
        headingRow.add(actionButtons, BorderLayout.EAST);

        JPanel filterPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);

        filterPanel.add(AllBtn);
        filterPanel.add(ActiveBtn);
        filterPanel.add(CompleteBtn);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        topPanel.add(headingRow);
        topPanel.add(Box.createVerticalStrut(20));
        topPanel.add(filterPanel);

        reservationListPanel = new JPanel();
        reservationListPanel.setLayout(
                new BoxLayout(reservationListPanel, BoxLayout.Y_AXIS));
        reservationListPanel.setBackground(background);

        JScrollPane scrollPane = new JScrollPane(reservationListPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setBackground(background);

        firstPnl.setVisible(false);
        jPanel3.setVisible(false);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        setContentPane(mainPanel);
        setTitle("FoodSaver - My Reservations");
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

        setTitle("FoodSaver - My Reservations");
        getContentPane().setBackground(background);

        HeadingLbl.setText("My Food Reservations");
        HeadingLbl.setFont(new Font("SansSerif", Font.BOLD, 28));
        HeadingLbl.setForeground(darkGreen);

        JPanel[] cards = {firstPnl, jPanel3};

        for (JPanel card : cards) {
            card.setBackground(white);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(215, 228, 216), 1),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
            ));
        }

        Panel1Pnl.setBackground(softGreen);
        jPanel6.setBackground(softGreen);

        JLabel[] details = {
            ReservationIdLbl1, LocationLbl1, PickUpLbl1,
            ReservationIdLbl2, LocationLbl2, PickUpLbl2
        };

        for (JLabel label : details) {
            label.setFont(new Font("SansSerif", Font.PLAIN, 15));
            label.setForeground(textColor);
        }

        JButton[] navigationButtons = {BackToDashboardBtn, NewRequestBtn};

        for (JButton button : navigationButtons) {
            button.setFont(new Font("SansSerif", Font.BOLD, 14));
            button.setBackground(white);
            button.setForeground(darkGreen);
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        JButton[] filters = {AllBtn, ActiveBtn, CompleteBtn};

        for (JButton button : filters) {
            button.setFont(new Font("SansSerif", Font.BOLD, 14));
            button.setBackground(softGreen);
            button.setForeground(darkGreen);
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        NewRequestBtn.setText("+ Add Request");
        BackToDashboardBtn.setText("Home");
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

    /* Show Reservation Data */
    private void refreshReservationCards(String filter) {

        currentFilter = filter;
        reservationListPanel.removeAll();

        int count = 0;

        for (Reservation r : manager.getAllReservations()) {

            boolean complete
                    = "Complete".equalsIgnoreCase(r.getStatus());

            if (filter.equals("All")
                    || (filter.equals("Active") && !complete)
                    || (filter.equals("Complete") && complete)) {

                reservationListPanel.add(createReservationCard(r));

                reservationListPanel.add(
                        Box.createVerticalStrut(10));

                count++;
            }
        }

        if (count == 0) {
            reservationListPanel.add(
                    new JLabel("No reservations found."));
        }

        reservationListPanel.revalidate();
        reservationListPanel.repaint();
    }

    private JPanel createReservationCard(Reservation r) {

        JPanel card = new JPanel(new BorderLayout(10, 10));

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(200, 215, 200)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        card.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 200));

        JLabel title = new JLabel(r.getFoodName());

        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(46, 125, 50));

        JPanel details = new JPanel(new GridLayout(4, 1, 5, 5));

        details.setOpaque(false);

        details.add(new JLabel(
                "Reservation ID: " + r.getReservationID()));

        details.add(new JLabel(
                "Location: " + r.getPickupLocation()));

        details.add(new JLabel(
                "Pickup: " + r.getPickupDate()
                + " " + r.getPickupTime()));

        details.add(new JLabel(
                "Status: " + r.getStatus()));

        JButton viewButton = new JButton("View");
        JButton cancelButton = new JButton("Cancel");

        viewButton.addActionListener(evt -> {

            ViewGUI view = new ViewGUI(this, r);

            view.setLocationRelativeTo(this);
            view.setVisible(true);

            this.setVisible(false);
        });

        cancelButton.setEnabled(
                !"Complete".equalsIgnoreCase(r.getStatus()));

        cancelButton.addActionListener(evt -> {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel this reservation?",
                    "Cancel Reservation",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                if (manager.deleteReservation(r.getReservationID())) {

                    if (manager.saveToFile()) {

                        JOptionPane.showMessageDialog(this,
                                "Reservation cancelled successfully!");

                    } else {

                        manager.addReservation(r);

                        JOptionPane.showMessageDialog(this,
                                "Cancellation could not be saved.");
                    }

                    refreshReservationCards(currentFilter);
                }
            }
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        buttons.setOpaque(false);
        buttons.add(cancelButton);
        buttons.add(viewButton);

        card.add(title, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);

        return card;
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

        NewRequestBtn.setText("+ New Request");
        NewRequestBtn.addActionListener(this::NewRequestBtnActionPerformed);

        BackToDashboardBtn.setText("Home");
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(BackToDashboardBtn)
                                .addGap(37, 37, 37)
                                .addComponent(NewRequestBtn))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ActiveBtn)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addComponent(firstPnl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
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
