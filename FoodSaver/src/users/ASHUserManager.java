/**
 * Stores profiles and reads/writes the lecturer-style text file.
 * @author ASH
 */
package users;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class ASHUserManager {
    // One static reference is shared by all windows (the singleton in the notes).
    private static ASHUserManager sharedInstance;
    // The list holds superclass references to donor and recipient objects.
    private final ArrayList<ASHUser> users;
    private final File userFile;
    private String lastError;
    private boolean dataLoaded;

    public ASHUserManager() {
        this(new File("ash-users.txt")); // Default file in the project working folder.
    }

    // An overloaded constructor lets tests use a separate file.
    public ASHUserManager(File userFile) {
        this.userFile = userFile;
        users = new ArrayList<ASHUser>(); // Initialise before calling list methods.
        lastError = "";
        dataLoaded = loadUsers(); // Restore saved profiles on startup.
    }

    public static ASHUserManager getSharedInstance() {
        if (sharedInstance == null) {
            sharedInstance = new ASHUserManager(); // Create only on the first call.
        }
        return sharedInstance; // Home navigation will reuse the same list.
    }

    public String getLastError() {
        return lastError; // Let the GUI explain errors instead of crashing.
    }

    public boolean isDataLoaded() {
        return dataLoaded; // Disable changes when an existing file cannot be read.
    }

    // Add a complete object after checking that its ID is unique.
    public void addUser(ASHUser user) {
        if (!dataLoaded) {
            throw new IllegalStateException("Fix the data file and restart before adding users.");
        }
        if (user == null || user.getUserID() == null || user.getUserID().trim().isEmpty()) {
            throw new IllegalArgumentException("A profile needs a user ID.");
        }
        if (findUser(user.getUserID()) != null) {
            throw new IllegalArgumentException("That user ID already exists.");
        }
        users.add(user); // ArrayList grows automatically when adding an object.
    }

    public ArrayList<ASHUser> getUsers() {
        // A copy stops callers accidentally adding/removing stored entries.
        return new ArrayList<ASHUser>(users);
    }

    // Find an exact ID for editing, deletion or duplicate detection.
    public ASHUser findUser(String userID) {
        for (ASHUser user : users) {
            if (user.getUserID().equalsIgnoreCase(userID)) {
                return user;
            }
        }
        return null; // No object matched the ID.
    }

    // Partial ID/name search; a blank query means Display All.
    public ArrayList<ASHUser> searchUsers(String query) {
        ArrayList<ASHUser> matches = new ArrayList<ASHUser>();
        String text = query.trim().toLowerCase(Locale.ROOT);
        for (ASHUser user : users) {
            if (user.getUserID().toLowerCase(Locale.ROOT).contains(text)
                    || user.getName().toLowerCase(Locale.ROOT).contains(text)) {
                matches.add(user); // Collect matching objects for the GUI table.
            }
        }
        return matches;
    }

    // Follow the lecture's Iterator hasNext/next/remove technique.
    public boolean deleteUser(String userID) {
        if (!dataLoaded) {
            return false;
        }
        Iterator<ASHUser> it = users.iterator();
        while (it.hasNext()) { // Is there another profile?
            ASHUser user = it.next(); // Get that object.
            if (user.getUserID().equalsIgnoreCase(userID)) {
                it.remove(); // Safely remove the most recently returned object.
                return true;
            }
        }
        return false; // Nothing was deleted because the ID was not found.
    }

    public String generateUserID(String userType) {
        String prefix;
        if ("Donor".equals(userType)) {
            prefix = "D";
        } else if ("Recipient".equals(userType)) {
            prefix = "R";
        } else {
            throw new IllegalArgumentException("Unknown user type.");
        }
        int number = 1;
        String id = String.format(Locale.ROOT, "%s%03d", prefix, number);
        while (findUser(id) != null) { // Skip existing IDs, even after deletion.
            number++;
            id = String.format(Locale.ROOT, "%s%03d", prefix, number);
        }
        return id;
    }

    // Preserve separators and multiline instructions within one record line.
    private String encode(String text) {
        // Escape percent first so we do not change our newly added markers.
        return text.replace("%", "%25").replace("|", "%7C")
                .replace("\r", "%0D").replace("\n", "%0A");
    }

    private String decode(String text) {
        // Restore percent last so literal text such as %0A remains literal text.
        return text.replace("%7C", "|").replace("%0D", "\r")
                .replace("%0A", "\n").replace("%25", "%");
    }

    public boolean saveUsers() {
        if (!dataLoaded) {
            lastError = "Fix the unreadable data file and restart before saving.";
            return false; // Never replace unreadable data with an empty list.
        }
        BufferedWriter bWriter = null;
        boolean saved = false;
        try {
            // FileWriter and BufferedWriter match the text-file lecture example.
            FileWriter fw = new FileWriter(userFile);
            bWriter = new BufferedWriter(fw);
            bWriter.write("ASH-USERS-1\n"); // Identify our expected text format.
            for (ASHUser user : users) {
                String extra1 = "";
                String extra2 = "";
                if (user instanceof ASHDonor) {
                    ASHDonor donor = (ASHDonor) user;
                    extra1 = donor.getCollectionAddress();
                    extra2 = donor.getCollectionInstructions();
                } else if (user instanceof ASHRecipient) {
                    ASHRecipient recipient = (ASHRecipient) user;
                    extra1 = recipient.getPreferredCollectionMethod();
                }
                // The actual subclass supplies getRole(): this is polymorphism.
                bWriter.write(user.getRole() + "|" + encode(user.getUserID()) + "|"
                        + encode(user.getName()) + "|" + encode(user.getPhone()) + "|"
                        + encode(user.getEmail()) + "|" + encode(extra1) + "|" + encode(extra2));
                bWriter.write("\n"); // Put the next profile on a new line.
            }
            saved = true;
            lastError = "";
        } catch (IOException e) {
            lastError = "Problem writing " + userFile + ": " + e.getMessage();
            System.out.println(lastError);
        } finally {
            // finally runs even after an exception, allowing reliable stream closure.
            if (bWriter != null) {
                try {
                    bWriter.close(); // Flush the buffered text and release the file.
                } catch (IOException e) {
                    lastError = "Problem closing the saved file: " + e.getMessage();
                    saved = false; // A failed flush must not be reported as success.
                }
            }
        }
        return saved;
    }

    private boolean loadUsers() {
        if (!userFile.exists()) {
            return true; // First run: saving later will create the file.
        }
        BufferedReader bReader = null;
        ArrayList<ASHUser> loadedUsers = new ArrayList<ASHUser>();
        boolean loaded = false;
        try {
            FileReader fr = new FileReader(userFile);
            bReader = new BufferedReader(fr);
            if (!"ASH-USERS-1".equals(bReader.readLine())) {
                throw new IOException("Unrecognised file header.");
            }
            String line = bReader.readLine(); // First profile after the header.
            while (line != null) { // null means end of file, as in the notes.
                // -1 preserves the empty last field used for recipients.
                String[] fields = line.split("\\|", -1);
                if (fields.length != 7) {
                    throw new IOException("A profile must contain seven fields.");
                }
                for (int i = 1; i < fields.length; i++) {
                    fields[i] = decode(fields[i]);
                }
                if (fields[1].trim().isEmpty() || fields[2].trim().isEmpty()
                        || fields[3].trim().isEmpty() || fields[4].trim().isEmpty()) {
                    throw new IOException("A profile is missing required details.");
                }
                for (ASHUser existing : loadedUsers) {
                    if (existing.getUserID().equalsIgnoreCase(fields[1])) {
                        throw new IOException("Duplicate user ID in the file.");
                    }
                }
                ASHUser user; // Rebuild the correct subclass from its role label.
                if ("Donor".equals(fields[0])) {
                    if (fields[5].trim().isEmpty()) {
                        throw new IOException("A donor needs a collection address.");
                    }
                    user = new ASHDonor(fields[1], fields[2], fields[3], fields[4], fields[5], fields[6]);
                } else if ("Recipient".equals(fields[0])) {
                    if (!"Self-pickup".equals(fields[5]) && !"Volunteer collection".equals(fields[5])) {
                        throw new IOException("Invalid recipient collection method.");
                    }
                    user = new ASHRecipient(fields[1], fields[2], fields[3], fields[4], fields[5]);
                } else if ("User".equals(fields[0])) {
                    user = new ASHUser(fields[1], fields[2], fields[3], fields[4]);
                } else {
                    throw new IOException("Unknown profile type.");
                }
                loadedUsers.add(user);
                line = bReader.readLine(); // Advance so the loop eventually finishes.
            }
            loaded = true;
        } catch (IOException e) {
            lastError = "Problem reading " + userFile + ": " + e.getMessage();
            System.out.println(lastError);
        } finally {
            if (bReader != null) {
                try {
                    bReader.close(); // Release the file even when reading fails.
                } catch (IOException e) {
                    lastError = "Problem closing the input file: " + e.getMessage();
                    loaded = false;
                }
            }
        }
        if (loaded) {
            // Publish only a complete valid read, never a partially loaded list.
            users.addAll(loadedUsers);
        }
        return loaded;
    }

    @Override
    public String toString() {
        return "User manager: " + users.size() + " profiles in " + userFile;
    }
}
