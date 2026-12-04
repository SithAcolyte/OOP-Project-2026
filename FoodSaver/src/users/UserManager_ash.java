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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class UserManager_ash {
    // One static reference is shared by all windows (the singleton in the notes).
    private static UserManager_ash sharedInstance;
    // The list holds superclass references to donor and recipient objects.
    private final ArrayList<User_ash> users;
    private final File userFile;
    private String lastError;
    private boolean dataLoaded;

    public UserManager_ash() {
        this(new File("ash-users.txt")); // Default file in the project working folder.
    }

    // An overloaded constructor lets tests use a separate file.
    public UserManager_ash(File userFile) {
        this.userFile = userFile;
        users = new ArrayList<User_ash>(); // Initialise before calling list methods.
        lastError = "";
        dataLoaded = loadUsers(); // Restore saved profiles on startup.
    }

    public static UserManager_ash getSharedInstance() {
        if (sharedInstance == null) {
            sharedInstance = new UserManager_ash(); // Create only on the first call.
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
    public void addUser(User_ash user) {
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

    public ArrayList<User_ash> getUsers() {
        // A copy stops callers accidentally adding/removing stored entries.
        return new ArrayList<User_ash>(users);
    }

    // Find an exact ID for editing, deletion or duplicate detection.
    public User_ash findUser(String userID) {
        for (User_ash user : users) {
            if (user.getUserID().equalsIgnoreCase(userID)) {
                return user;
            }
        }
        return null; // No object matched the ID.
    }

    // Partial ID/name search; a blank query means Display All.
    public ArrayList<User_ash> searchUsers(String query) {
        ArrayList<User_ash> matches = new ArrayList<User_ash>();
        String text = query.trim().toLowerCase(Locale.ROOT);
        for (User_ash user : users) {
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
        Iterator<User_ash> it = users.iterator();
        while (it.hasNext()) { // Is there another profile?
            User_ash user = it.next(); // Get that object.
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
        Path temporary = null;
        try {
            // Write beside the original, then replace it only after close succeeds.
            temporary = Files.createTempFile(userFile.getAbsoluteFile().getParentFile().toPath(),
                    "ash-users-", ".tmp");
            // FileWriter and BufferedWriter match the text-file lecture example.
            try (BufferedWriter bWriter = new BufferedWriter(new FileWriter(temporary.toFile()))) {
                bWriter.write("ASH-USERS-1\n"); // Identify our expected text format.
                for (User_ash user : users) {
                    String extra1 = "";
                    String extra2 = "";
                    if (user instanceof Donor_ash) {
                        Donor_ash donor = (Donor_ash) user;
                        extra1 = donor.getCollectionAddress();
                        extra2 = donor.getCollectionInstructions();
                    } else if (user instanceof Recipient_ash) {
                        Recipient_ash recipient = (Recipient_ash) user;
                        extra1 = recipient.getPreferredCollectionMethod();
                    }
                    // The actual subclass supplies getRole(): this is polymorphism.
                    bWriter.write(user.getRole() + "|" + encode(user.getUserID()) + "|"
                            + encode(user.getName()) + "|" + encode(user.getPhone()) + "|"
                            + encode(user.getEmail()) + "|" + encode(extra1) + "|" + encode(extra2));
                    bWriter.write("\n"); // Put the next profile on a new line.
                }
            }
            // No non-atomic fallback: if unsupported, retain the original file.
            Files.move(temporary, userFile.toPath(), StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
            lastError = "";
            return true;
        } catch (IOException e) {
            String saveError = "Changes were not saved. Problem writing " + userFile + ": " + e.getMessage();
            // Discard pending additions, edits and deletions; rebuild from disk.
            users.clear();
            dataLoaded = loadUsers();
            lastError = saveError + (dataLoaded ? " Saved profiles restored."
                    : " " + lastError + " Restart after fixing the file.");
            return false;
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException e) {
                    System.out.println("Could not remove temporary file: " + temporary);
                }
            }
        }
    }

    private boolean loadUsers() {
        if (!userFile.exists()) {
            return true; // First run: saving later will create the file.
        }
        BufferedReader bReader = null;
        ArrayList<User_ash> loadedUsers = new ArrayList<User_ash>();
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
                for (User_ash existing : loadedUsers) {
                    if (existing.getUserID().equalsIgnoreCase(fields[1])) {
                        throw new IOException("Duplicate user ID in the file.");
                    }
                }
                User_ash user; // Rebuild the correct subclass from its role label.
                if ("Donor".equals(fields[0])) {
                    if (fields[5].trim().isEmpty()) {
                        throw new IOException("A donor needs a collection address.");
                    }
                    user = new Donor_ash(fields[1], fields[2], fields[3], fields[4], fields[5], fields[6]);
                } else if ("Recipient".equals(fields[0])) {
                    if (!"Self-pickup".equals(fields[5]) && !"Volunteer collection".equals(fields[5])
                            && !"Proxy Pickup".equals(fields[5])) {
                        throw new IOException("Invalid recipient collection method.");
                    }
                    user = new Recipient_ash(fields[1], fields[2], fields[3], fields[4], fields[5]);
                } else if ("User".equals(fields[0])) {
                    user = new User_ash(fields[1], fields[2], fields[3], fields[4]);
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
