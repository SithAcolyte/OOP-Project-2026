import users.*;
import java.io.*;
import java.util.ArrayList;

public class VerifyMigration {
    public static void main(String[] args) throws Exception {
        ASHUserManager manager = new ASHUserManager();
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("foodsaver-users.txt"))) {
            ArrayList<?> original = (ArrayList<?>) input.readObject();
            if (!manager.isDataLoaded() || original.size() > manager.getUsers().size()) {
                throw new AssertionError("Profile count mismatch");
            }
            for (Object item : original) {
                User old = (User) item;
                ASHUser current = manager.findUser(old.getUserID());
                if (current == null || !old.getDetails().equals(current.getDetails())) {
                    throw new AssertionError("Profile details mismatch");
                }
            }
            System.out.println("PASS: All " + original.size() + " migrated profiles retain their complete details.");
        }
    }
}
