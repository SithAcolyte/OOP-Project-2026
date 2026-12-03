/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Reservation;
import java.awt.*;
import javax.swing.*;

public class ViewGUI extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger
            = java.util.logging.Logger.getLogger(ViewGUI.class.getName());

    private ReservationGUI previousPage;
    private Reservation selectedReservation;

    public ViewGUI() {
        initComponents();
        centerDesign();
    }
    
    
private void centerDesign() {
    setSize(1100, 800);
    setMinimumSize(new Dimension(950, 700));
    setLocationRelativeTo(null);

    // Same colours as ReservationGUI
    Color background = new Color(245, 248, 245);
    Color white = Color.WHITE;
    Color softGreen = new Color(225, 239, 226);
    Color darkGreen = new Color(48, 91, 65);
    Color textColor = new Color(45, 55, 48);

    // Main cards
    jPanel1.setBackground(white);
    jPanel2.setBackground(white);
    jPanel3.setBackground(softGreen);

    jPanel1.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(215, 228, 216)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));

    jPanel2.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    // Title
    DetailLbl.setFont(new Font("SansSerif", Font.BOLD, 28));
    DetailLbl.setForeground(darkGreen);

    IdLbl.setFont(new Font("SansSerif", Font.PLAIN, 15));
    IdLbl.setForeground(textColor);

    FoodInfoLbl.setFont(new Font("SansSerif", Font.BOLD, 21));
    FoodInfoLbl.setForeground(darkGreen);

    // Information labels
    JLabel[] informationLabels = {
        FoodNameLbl,
        RequesterLbl,
        LocationLbl,
        DateLbl,
        TimeLbl,
        collectorLbl
    };

    for (JLabel label : informationLabels) {
        label.setFont(new Font("SansSerif", Font.PLAIN, 15));
        label.setForeground(textColor);
    }

    // Status
    statusPnl.setBackground(new Color(220, 239, 220));
    statusLbl.setFont(new Font("SansSerif", Font.BOLD, 15));
    statusLbl.setForeground(darkGreen);

    // Navigation buttons
    JButton[] navigationButtons = {
        Homebtn, AddBtn, BackBtn
    };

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

    // Collect button
    jButton1.setText("Collect");
    jButton1.setFont(new Font("SansSerif", Font.BOLD, 14));
    jButton1.setBackground(darkGreen);
    jButton1.setForeground(white);
    jButton1.setOpaque(true);
    jButton1.setContentAreaFilled(true);
    jButton1.setBorderPainted(false);
    jButton1.setFocusPainted(false);
    jButton1.setCursor(new Cursor(Cursor.HAND_CURSOR));

    // Background layout
    JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 15));
    topBar.setBackground(background);
    topBar.add(Homebtn);
    topBar.add(AddBtn);

    JPanel centerArea = new JPanel(new GridBagLayout());
    centerArea.setBackground(background);
    centerArea.add(jPanel1);

    JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
    mainPanel.setBackground(background);
    mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
    mainPanel.add(topBar, BorderLayout.NORTH);
    mainPanel.add(centerArea, BorderLayout.CENTER);

    setContentPane(mainPanel);
}



    public ViewGUI(ReservationGUI previousPage,
            Reservation selectedReservation) {

        this();
        this.previousPage = previousPage;
        this.selectedReservation = selectedReservation;
        displayReservation();
    }

    private void displayReservation() {

        if (selectedReservation == null) {
            return;
        }

        IdLbl.setText("Reservation ID: "
                + selectedReservation.getReservationID());

        FoodNameLbl.setText("Food Name: "
                + selectedReservation.getFoodName());

        RequesterLbl.setText("Requester: "
                + selectedReservation.getRequesterName());

        LocationLbl.setText("Pickup Location: "
                + selectedReservation.getPickupLocation());

        DateLbl.setText("Pickup Date: "
                + selectedReservation.getPickupDate());

        TimeLbl.setText("Pickup Time: "
                + selectedReservation.getPickupTime());

        if (selectedReservation instanceof ProxyPickupReservation) {
            ProxyPickupReservation proxy
                    = (ProxyPickupReservation) selectedReservation;

            collectorLbl.setText("Collector: "
                    + proxy.getProxyName()
                    + " (" + proxy.getRelationship() + ")");
        } else {
            collectorLbl.setText("Collector: Myself");
        }

        statusLbl.setText(selectedReservation.getStatus());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Homebtn = new javax.swing.JButton();
        AddBtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        FoodNameLbl = new javax.swing.JLabel();
        RequesterLbl = new javax.swing.JLabel();
        LocationLbl = new javax.swing.JLabel();
        DateLbl = new javax.swing.JLabel();
        TimeLbl = new javax.swing.JLabel();
        collectorLbl = new javax.swing.JLabel();
        statusPnl = new javax.swing.JPanel();
        statusLbl = new javax.swing.JLabel();
        FoodInfoLbl = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        DetailLbl = new javax.swing.JLabel();
        IdLbl = new javax.swing.JLabel();
        BackBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Homebtn.setText("Home");
        Homebtn.addActionListener(this::HomebtnActionPerformed);

        AddBtn.setText("+ Add Request");
        AddBtn.addActionListener(this::AddBtnActionPerformed);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));

        FoodNameLbl.setText("Food Name : Vegetable Box");

        RequesterLbl.setText("Requester : Ash");

        LocationLbl.setText("PickUp Location : NCI Campus");

        DateLbl.setText("PickUp Date : 12 November 2026");

        TimeLbl.setText("PickUp Time : 12.30 PM");

        collectorLbl.setText("Collector : Myself");

        statusLbl.setText("Pending");

        javax.swing.GroupLayout statusPnlLayout = new javax.swing.GroupLayout(statusPnl);
        statusPnl.setLayout(statusPnlLayout);
        statusPnlLayout.setHorizontalGroup(
            statusPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPnlLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(statusLbl)
                .addContainerGap(22, Short.MAX_VALUE))
        );
        statusPnlLayout.setVerticalGroup(
            statusPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(statusLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        FoodInfoLbl.setText("food Information");

        jButton1.setText("Collect");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(statusPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel3)
                        .addGap(15, 15, 15)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(FoodNameLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(RequesterLbl)
                            .addComponent(LocationLbl)
                            .addComponent(DateLbl)
                            .addComponent(collectorLbl)
                            .addComponent(TimeLbl)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(271, 271, 271)
                        .addComponent(FoodInfoLbl)))
                .addContainerGap(292, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(FoodInfoLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FoodNameLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(RequesterLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LocationLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DateLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(TimeLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(collectorLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                    .addComponent(statusPnl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );

        DetailLbl.setText("Reservation Detail");

        IdLbl.setText("Reservation ID: FS001");

        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IdLbl)
                    .addComponent(DetailLbl))
                .addContainerGap(36, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BackBtn)
                .addGap(56, 56, 56))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(DetailLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(IdLbl)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BackBtn)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap(38, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(714, Short.MAX_VALUE)
                .addComponent(Homebtn)
                .addGap(40, 40, 40)
                .addComponent(AddBtn)
                .addGap(22, 22, 22))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Homebtn)
                    .addComponent(AddBtn))
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void HomebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomebtnActionPerformed
        // TODO add your handling code here:
        main.MainMenuForm home = new main.MainMenuForm();
        home.setLocationRelativeTo(null);
        home.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_HomebtnActionPerformed

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        // TODO add your handling code here:
        if (previousPage != null) {
            previousPage.setVisible(true);
        }
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (selectedReservation == null) {
            return;
        }

        if (selectedReservation.getStatus().equalsIgnoreCase("Complete")) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "This reservation is already completed.");
            return;
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Have you collected this food?",
                "Confirm Collection",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {

            boolean collected;

            if (selectedReservation instanceof ProxyPickupReservation) {
                collected = ReservationGUI.manager.collectByProxy(
                        selectedReservation.getReservationID());
            } else {
                collected = ReservationGUI.manager.collectByRequester(
                        selectedReservation.getReservationID());
            }

            if (collected) {
                ReservationGUI.manager.saveToFile();

                statusLbl.setText(selectedReservation.getStatus());
                jButton1.setEnabled(false);

                javax.swing.JOptionPane.showMessageDialog(
                        this, "Food collection completed successfully!");
            }
        }


    }//GEN-LAST:event_jButton1ActionPerformed

    private void AddBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddBtnActionPerformed
        NewRequestGUI newRequest = new NewRequestGUI();
        newRequest.setLocationRelativeTo(this);
        newRequest.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_AddBtnActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ViewGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddBtn;
    private javax.swing.JButton BackBtn;
    private javax.swing.JLabel DateLbl;
    private javax.swing.JLabel DetailLbl;
    private javax.swing.JLabel FoodInfoLbl;
    private javax.swing.JLabel FoodNameLbl;
    private javax.swing.JButton Homebtn;
    private javax.swing.JLabel IdLbl;
    private javax.swing.JLabel LocationLbl;
    private javax.swing.JLabel RequesterLbl;
    private javax.swing.JLabel TimeLbl;
    private javax.swing.JLabel collectorLbl;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel statusLbl;
    private javax.swing.JPanel statusPnl;
    // End of variables declaration//GEN-END:variables
}
