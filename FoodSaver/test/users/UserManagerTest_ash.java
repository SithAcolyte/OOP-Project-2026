/**
 * Small regression checks using separate test files, not the real profiles.
 * @author ASH
 */
package users;

import java.io.File;
import java.nio.file.Files;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class UserManagerTest_ash {
    private static int checks;

    private static void check(boolean passed, String message) {
        checks++;
        if (!passed) {
            throw new AssertionError(message);
        }
    }

    // Reflection only in this test: production GUI fields remain private and unchanged.
    private static Object component(Object form, String name) throws Exception {
        java.lang.reflect.Field field = form.getClass().getDeclaredField(name);
        field.setAccessible(true);
        return field.get(form);
    }

    public static void main(String[] args) throws Exception {
        File directory = Files.createTempDirectory(new File("tmp/ash").toPath(), "test-").toFile();
        File file = new File(directory, "users.txt");
        UserManager_ash manager = new UserManager_ash(file);
        check(manager.isDataLoaded() && manager.getUsers().isEmpty(), "First run should be empty");
        Donor_ash donor = new Donor_ash("D001", "Alice", "0123", "a@example.com",
                "NCI | Dublin", "Ring bell\nWait here\r\n100% ready %0A");
        Recipient_ash recipient = new Recipient_ash("R001", "Bob", "0456", "b@example.com", "Self-pickup");
        manager.addUser(donor);
        manager.addUser(recipient);
        check(manager.getUsers().size() == 2, "Add both subclasses");
        check(manager.searchUsers("").size() == 2, "Blank search displays all");
        check(manager.searchUsers(" ALI ").get(0) == donor, "Partial case-insensitive name search");
        check(manager.searchUsers("r001").get(0) == recipient, "Case-insensitive ID search");
        check(manager.searchUsers("missing").isEmpty(), "Missing query");
        check(manager.generateUserID("Donor").equals("D002"), "No duplicate generated ID");
        boolean duplicateRejected = false;
        try {
            manager.addUser(donor);
        } catch (IllegalArgumentException ex) {
            duplicateRejected = true;
        }
        check(duplicateRejected, "Duplicate ID rejected");
        UserProfile_ash profile = donor;
        check(profile.getRole().equals("Donor") && profile.getDetails().contains("NCI | Dublin"), "Interface dispatch");
        User_ash base = recipient;
        check(base.toString().contains("Self-pickup"), "Overridden details through superclass");
        check(new User_ash("U001", "General", "1", "g@example.com").getRole().equals("User"), "Third concrete domain class");
        manager.getUsers().clear();
        check(manager.getUsers().size() == 2, "List structure is encapsulated");
        check(manager.saveUsers(), "Save text");
        check(Files.readString(file.toPath()).startsWith("ASH-USERS-1"), "Human-readable header");
        UserManager_ash loaded = new UserManager_ash(file);
        check(loaded.isDataLoaded() && loaded.getUsers().size() == 2, "Reload both objects");
        check(loaded.findUser("D001") instanceof Donor_ash, "Restore donor subclass");
        check(loaded.findUser("R001") instanceof Recipient_ash, "Restore recipient subclass");
        check(((Donor_ash) loaded.findUser("D001")).getCollectionInstructions().equals(donor.getCollectionInstructions()), "Multiline percent and separator round-trip");
        loaded.findUser("R001").updateContactDetail("0999", "new@example.com");
        check(loaded.saveUsers(), "Save edited contact");
        loaded = new UserManager_ash(file);
        check(loaded.findUser("R001").getPhone().equals("0999"), "Update survives reload");
        check(loaded.deleteUser("d001"), "Delete case-insensitive ID");
        check(!loaded.deleteUser("missing"), "Delete unknown ID");
        check(loaded.saveUsers() && new UserManager_ash(file).getUsers().size() == 1, "Delete survives reload");

        String[] invalidFiles = {"bad header", "ASH-USERS-1\nshort\n",
            "ASH-USERS-1\nUnknown|A|Name|1|a@b||\n",
            "ASH-USERS-1\nUser|A|Name|1|a@b||\nUser|A|Name|1|a@b||\n"};
        for (String invalid : invalidFiles) {
            File badFile = new File(directory, "bad.txt");
            Files.writeString(badFile.toPath(), invalid);
            UserManager_ash bad = new UserManager_ash(badFile);
            check(!bad.isDataLoaded() && bad.getUsers().isEmpty(), "Bad file rejected without partial load");
            check(!bad.saveUsers() && Files.readString(badFile.toPath()).equals(invalid), "Bad file not overwritten");
        }
        File missingParent = new File(directory, "absent/users.txt");
        UserManager_ash cannotSave = new UserManager_ash(missingParent);
        cannotSave.addUser(donor);
        check(!cannotSave.saveUsers() && !cannotSave.getLastError().isEmpty(), "IOException caught on write");

        // Construct both Swing forms on the event dispatch thread and test actual components.
        SwingUtilities.invokeAndWait(() -> {
            ManageUsersGUI_ash manage = new ManageUsersGUI_ash(manager);
            RegisterUserGUI_ash register = new RegisterUserGUI_ash(manager);
            try {
                JTable table = (JTable) component(manage, "usersTable");
                check(table.getRowCount() == 2, "GUI displays list");
                check(table.getValueAt(0, 2).equals("Donor"), "GUI polymorphic role");
                ((JTextField) component(manage, "searchTF")).setText("bob");
                ((JButton) component(manage, "searchBtn")).doClick();
                check(table.getRowCount() == 1 && table.getValueAt(0, 0).equals("R001"), "GUI Search button");
                ((JTextField) component(manage, "searchTF")).setText("");
                ((JButton) component(manage, "searchBtn")).doClick();
                check(table.getRowCount() == 2, "GUI Display All");
                register.loadUserForEditing(donor);
                check(((JTextField) component(register, "nameTF")).getText().equals("Alice"), "Edit loads selected object");
                check(((JButton) component(register, "updateBtn")).isEnabled(), "Update enabled for existing profile");
                check(!((JButton) component(register, "registerBtn")).isEnabled(), "Edit cannot create duplicate profile");
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            } finally {
                manage.dispose();
                register.dispose();
            }
        });
        // Exercise real Add, Edit, Update and Delete button handlers with isolated data.
        SwingUtilities.invokeAndWait(() -> {
            RegisterUserGUI_ash form = new RegisterUserGUI_ash(manager);
            // Automatically acknowledge test dialogs, including the delete confirmation.
            javax.swing.Timer dialogs = new javax.swing.Timer(100, evt -> {
                for (java.awt.Window window : java.awt.Window.getWindows()) {
                    if (window instanceof javax.swing.JDialog && window.isVisible()) {
                        javax.swing.JDialog dialog = (javax.swing.JDialog) window;
                        for (java.awt.Component child : dialog.getContentPane().getComponents()) {
                            if (child instanceof javax.swing.JOptionPane) {
                                ((javax.swing.JOptionPane) child).setValue(javax.swing.JOptionPane.YES_OPTION);
                            }
                        }
                        dialog.dispose();
                    }
                }
            });
            dialogs.start();
            try {
                // Missing fields must not add an object.
                ((JButton) component(form, "registerBtn")).doClick();
                check(manager.getUsers().size() == 2, "GUI rejects missing input");
                ((JTextField) component(form, "nameTF")).setText("Carol");
                ((JTextField) component(form, "phoneTF")).setText("0789");
                ((JTextField) component(form, "emailTF")).setText("c@example.com");
                ((JTextField) component(form, "collectionAddressTF")).setText("Campus");
                ((JButton) component(form, "registerBtn")).doClick();
                check(manager.getUsers().size() == 3, "GUI Add button");
                check(new UserManager_ash(file).findUser("D002") != null, "GUI Add persisted");
                ManageUsersGUI_ash manage = null;
                for (java.awt.Window window : java.awt.Window.getWindows()) {
                    if (window instanceof ManageUsersGUI_ash && window.isVisible()) {
                        manage = (ManageUsersGUI_ash) window;
                    }
                }
                check(manage != null, "Register navigates to Manage");
                JTable table = (JTable) component(manage, "usersTable");
                table.setRowSelectionInterval(2, 2);
                ((JButton) component(manage, "editBtn")).doClick();
                RegisterUserGUI_ash edit = null;
                for (java.awt.Window window : java.awt.Window.getWindows()) {
                    if (window instanceof RegisterUserGUI_ash && window.isVisible()) {
                        edit = (RegisterUserGUI_ash) window;
                    }
                }
                check(edit != null, "Edit opens registration screen");
                ((JTextField) component(edit, "nameTF")).setText("Caroline");
                ((JButton) component(edit, "updateBtn")).doClick();
                check(new UserManager_ash(file).findUser("D002").getName().equals("Caroline"), "GUI Update persisted");
                for (java.awt.Window window : java.awt.Window.getWindows()) {
                    if (window instanceof ManageUsersGUI_ash && window.isVisible()) {
                        manage = (ManageUsersGUI_ash) window;
                    }
                }
                table = (JTable) component(manage, "usersTable");
                table.setRowSelectionInterval(2, 2);
                ((JButton) component(manage, "deleteBtn")).doClick();
                check(manager.findUser("D002") == null && table.getRowCount() == 2, "GUI Delete refreshes display");
                check(new UserManager_ash(file).findUser("D002") == null, "GUI Delete persisted");
                ((JButton) component(manage, "homeBtn")).doClick();
                boolean homeShown = false;
                for (java.awt.Window window : java.awt.Window.getWindows()) {
                    if (window instanceof main.MainMenuForm && window.isVisible()) {
                        homeShown = true;
                    }
                }
                check(homeShown, "Home returns to group landing screen");
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            } finally {
                dialogs.stop();
                for (java.awt.Window window : java.awt.Window.getWindows()) {
                    window.dispose();
                }
            }
        });
        System.out.println("PASS: " + checks + " checks; test files: " + directory);
    }
}
