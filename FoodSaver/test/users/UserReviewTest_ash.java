package users;

import java.awt.Window;
import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import javax.swing.*;

/** Regression tests: real Swing handlers, isolated files, no production data writes. */
public class UserReviewTest_ash {
    private static int checks;

    private static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
        checks++;
    }

    private static Object field(Object form, String name) throws Exception {
        java.lang.reflect.Field f = form.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(form);
    }

    private static void text(Object form, String name, String value) throws Exception {
        ((JTextField) field(form, name)).setText(value);
    }

    private static void click(Object form, String name) throws Exception {
        ((JButton) field(form, name)).doClick();
    }

    private static <T> T visible(Class<T> type) {
        for (Window w : Window.getWindows()) {
            if (type.isInstance(w) && w.isVisible()) return type.cast(w);
        }
        throw new AssertionError("Missing window: " + type);
    }

    public static void main(String[] args) throws Exception {
        File directory = Files.createTempDirectory("foodsaver-review-").toFile();
        File file = new File(directory, "ash-users.txt");
        String old = "ASH-USERS-1\nRecipient|R001|Legacy|1|old@example.com|Volunteer collection|\n"
                + "Recipient|R002|Self|2|self@example.com|Self-pickup|\n";
        Files.writeString(file.toPath(), old);
        UserManager_ash manager = new UserManager_ash(file);
        check(manager.isDataLoaded(), "Legacy file loads");
        check(((Recipient_ash) manager.findUser("R001")).getPreferredCollectionMethod().equals("Proxy Pickup"), "Legacy normalized in memory");
        check(Files.readString(file.toPath()).equals(old), "Load does not rewrite legacy file");
        check(manager.saveUsers(), "Migration save");
        check(!Files.readString(file.toPath()).contains("Volunteer collection"), "Canonical value saved");
        check(new UserManager_ash(file).isDataLoaded(), "Canonical file reloads");

        // A read-only destination forces replacement failure after the temp file is written.
        byte[] before = Files.readAllBytes(file.toPath());
        Files.setAttribute(file.toPath(), "dos:readonly", true);
        try {
            manager.findUser("R001").setName("Unsaved");
            check(!manager.saveUsers(), "Replacement failure reported");
            check(manager.findUser("R001").getName().equals("Legacy"), "Failed update rolled back");
            manager.deleteUser("R002");
            check(!manager.saveUsers() && manager.findUser("R002") != null, "Failed delete rolled back");
            manager.addUser(new Donor_ash("D001", "Unsaved", "1", "a@b.com", "Here", ""));
            check(!manager.saveUsers() && manager.findUser("D001") == null, "Failed add rolled back");
            check(Arrays.equals(before, Files.readAllBytes(file.toPath())), "Existing bytes preserved");
        } finally {
            Files.setAttribute(file.toPath(), "dos:readonly", false);
        }
        check(manager.saveUsers(), "Retry succeeds");

        SwingUtilities.invokeAndWait(() -> {
            Timer dialogs = new Timer(40, evt -> {
                for (Window w : Window.getWindows()) {
                    if (w instanceof JDialog && w.isVisible()) {
                        for (java.awt.Component c : ((JDialog) w).getContentPane().getComponents()) {
                            if (c instanceof JOptionPane) ((JOptionPane) c).setValue(JOptionPane.YES_OPTION);
                        }
                        w.dispose();
                    }
                }
            });
            dialogs.start();
            try {
                RegisterUserGUI_ash form = new RegisterUserGUI_ash(manager);
                form.loadUserForEditing(manager.findUser("R001"));
                check(((JComboBox<?>) field(form, "collectionMethodComboBox")).getSelectedItem().equals("Proxy Pickup"), "Legacy edit displays canonical label");
                ((JComboBox<?>) field(form, "collectionMethodComboBox")).setSelectedItem("Self-pickup");
                click(form, "updateBtn");
                check(((Recipient_ash) new UserManager_ash(file).findUser("R001")).getPreferredCollectionMethod().equals("Self-pickup"), "Recipient method update survives restart");
                visible(ManageUsersGUI_ash.class).dispose();
                form = new RegisterUserGUI_ash(manager);
                text(form, "nameTF", "Donor Test");
                text(form, "phoneTF", "123");
                text(form, "emailTF", "invalid");
                text(form, "collectionAddressTF", "Campus");
                click(form, "registerBtn");
                check(manager.getUsers().size() == 2, "Register rejects bad email");
                text(form, "emailTF", "donor@example.com");
                text(form, "collectionAddressTF", "  ");
                click(form, "registerBtn");
                check(manager.getUsers().size() == 2, "Register rejects blank address");
                text(form, "collectionAddressTF", "Campus");
                Files.setAttribute(file.toPath(), "dos:readonly", true);
                click(form, "registerBtn");
                check(manager.getUsers().size() == 2 && ((JButton) field(form, "registerBtn")).isEnabled(), "Failed registration stays retryable");
                Files.setAttribute(file.toPath(), "dos:readonly", false);
                click(form, "registerBtn");
                check(new UserManager_ash(file).findUser("D001") != null, "Donor registration saved");

                for (String method : new String[]{"Proxy Pickup", "Self-pickup"}) {
                    ManageUsersGUI_ash manage = visible(ManageUsersGUI_ash.class);
                    click(manage, "registerNewBtn");
                    form = visible(RegisterUserGUI_ash.class);
                    ((JComboBox<?>) field(form, "userTypeComboBox")).setSelectedItem("Recipient");
                    text(form, "nameTF", method);
                    text(form, "phoneTF", "456");
                    text(form, "emailTF", "recipient@example.com");
                    ((JComboBox<?>) field(form, "collectionMethodComboBox")).setSelectedItem(method);
                    click(form, "registerBtn");
                    check(manager.searchUsers(method).size() == 1, "Recipient registered: " + method);
                }
                ManageUsersGUI_ash manage = visible(ManageUsersGUI_ash.class);
                JTable table = (JTable) field(manage, "usersTable");
                text(manage, "searchTF", "D001");
                click(manage, "searchBtn");
                table.setAutoCreateRowSorter(true);
                table.getRowSorter().toggleSortOrder(0);
                table.setRowSelectionInterval(0, 0);
                click(manage, "editBtn");
                form = visible(RegisterUserGUI_ash.class);
                check(((JTextField) field(form, "nameTF")).getText().equals("Donor Test"), "Filtered edit uses selected ID");
                for (String name : new String[]{"nameTF", "phoneTF", "emailTF", "collectionAddressTF"}) {
                    JTextField input = (JTextField) field(form, name);
                    String saved = input.getText();
                    input.setText(" ");
                    click(form, "updateBtn");
                    check(manager.findUser("D001").getName().equals("Donor Test"), "Update rejects blank " + name);
                    input.setText(saved);
                }
                text(form, "emailTF", "two@@example.com");
                click(form, "updateBtn");
                check(manager.findUser("D001").getEmail().equals("donor@example.com"), "Update rejects bad email");
                text(form, "emailTF", "donor@example.com");
                text(form, "nameTF", "Changed");
                Files.setAttribute(file.toPath(), "dos:readonly", true);
                click(form, "updateBtn");
                check(((JTextField) field(form, "nameTF")).getText().equals("Donor Test"), "Failed update restores form");
                Files.setAttribute(file.toPath(), "dos:readonly", false);
                text(form, "nameTF", "Changed");
                click(form, "updateBtn");
                check(new UserManager_ash(file).findUser("D001").getName().equals("Changed"), "Update retry saved");
                manage = visible(ManageUsersGUI_ash.class);
                text(manage, "searchTF", "D001");
                click(manage, "searchBtn");
                table = (JTable) field(manage, "usersTable");
                table.setRowSelectionInterval(0, 0);
                Files.setAttribute(file.toPath(), "dos:readonly", true);
                click(manage, "deleteBtn");
                check(table.getRowCount() == 1 && manager.findUser("D001") != null, "Failed delete restores filtered table");
                Files.setAttribute(file.toPath(), "dos:readonly", false);
                table.setRowSelectionInterval(0, 0);
                click(manage, "deleteBtn");
                check(table.getRowCount() == 0 && new UserManager_ash(file).findUser("D001") == null, "Filtered delete saved correct ID");
                check(manager.findUser("R001") != null, "Other profiles untouched");
                click(manage, "homeBtn");
                main.MainMenuForm home = visible(main.MainMenuForm.class);
                click(home, "userDonationsBtn");
                manage = visible(ManageUsersGUI_ash.class);
                click(manage, "registerNewBtn");
                form = visible(RegisterUserGUI_ash.class);
                click(form, "manageUsersBtn");
                check(visible(ManageUsersGUI_ash.class) != null, "Main Users / Register / Back navigation");
                click(visible(ManageUsersGUI_ash.class), "registerNewBtn");
                click(visible(RegisterUserGUI_ash.class), "homeBtn");
                check(visible(main.MainMenuForm.class) != null, "Register Home navigation");
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            } finally {
                try { Files.setAttribute(file.toPath(), "dos:readonly", false); } catch (Exception ignored) { }
                dialogs.stop();
                for (Window w : Window.getWindows()) w.dispose();
            }
        });
        check(new UserManager_ash(file).getUsers().size() == 4, "Restart retains all recipients");
        main.FoodSaverApp.main(new String[0]);
        SwingUtilities.invokeAndWait(() -> {
            check(visible(main.MainMenuForm.class) != null, "FoodSaverApp launches Main Menu");
            for (Window w : Window.getWindows()) w.dispose();
        });
        System.out.println("PASS: " + checks + " review checks; isolated data: " + directory);
    }
}
