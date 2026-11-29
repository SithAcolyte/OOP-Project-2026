/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package users;

import java.util.ArrayList;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author hteto
 */
public class UserManager {

    // Created in the app's working folder on the first successful save.
    // Object streams store binary objects, even with a .txt extension.
    private static final String USER_FILE = "foodsaver-users.txt";

    private final ArrayList<User> users = new ArrayList<>();

    // Restore saved profiles when the app starts.
    public UserManager() {
        loadUsers();
    }
    
    // Write the full list after an add, update or delete.
    public boolean saveUsers() {
        File outFile;
        FileOutputStream fStream;
        ObjectOutputStream oStream;

        try {
            outFile = new File(USER_FILE);
            fStream = new FileOutputStream(outFile);
            // Close both streams even if writing fails.
            try (FileOutputStream fileOutput = fStream) {
                oStream = new ObjectOutputStream(fileOutput);
                try (ObjectOutputStream objectOutput = oStream) {
                    objectOutput.writeObject(users);
                }
            }
            return true;
        } catch (IOException e) {
            System.out.println(e);
            return false;
        }
    }

    private void loadUsers() {
        File inFile = new File(USER_FILE);
        if (!inFile.exists()) {
            return;
        }
        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(inFile))) {
            Object savedData = input.readObject();
            if (!(savedData instanceof ArrayList<?>)) {
                throw new IOException("The saved file does not contain a user list.");
            }
            ArrayList<User> loadedUsers = new ArrayList<>();
            for (Object item : (ArrayList<?>) savedData) {
                if (!(item instanceof User)) {
                    throw new IOException("The saved list contains an invalid profile.");
                }
                loadedUsers.add((User) item);
            }
            users.addAll(loadedUsers);
        } catch (IOException | ClassNotFoundException ex) {
            throw new IllegalStateException("Could not load " + USER_FILE, ex);
        }
    }

    // Keep separate ID sequences for donors and recipients, including saved users.
    public String generateUserID(String userType) {
        String prefix;
        if ("Donor".equals(userType)) {
            prefix = "D";
        } else if ("Recipient".equals(userType)) {
            prefix = "R";
        } else {
            throw new IllegalArgumentException("Unknown user type: " + userType);
        }

        int nextNumber = 1;
        for (User user : users) {
            String id = user.getUserID();
            if (id != null && id.matches(prefix + "[0-9]+")) {
                int number = Integer.parseInt(id.substring(1));
                nextNumber = Math.max(nextNumber, number + 1);
            }
        }
        return String.format(java.util.Locale.ROOT, "%s%03d", prefix, nextNumber);
    }

    //create a profile
    public void addUser(User user) {
        users.add(user);
    }

    //the copy of the list to show in the table
    public ArrayList<User> getUsers() {
        return new ArrayList<User>(users);
    }

    public boolean deleteUser(String userID){
        for (int i = 0; i< users.size(); i++){
            if(users.get(i).getUserID().equals(userID)){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

}
