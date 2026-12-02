import java.io.*;
import java.util.ArrayList;
import users.*;

/** One-time local conversion; the original binary file is never changed. */
public class MigrateUsers {
    private static String text(String value) {
        return value.replace("%", "%25").replace("|", "%7C")
                .replace("\r", "%0D").replace("\n", "%0A");
    }
    public static void main(String[] args) throws Exception {
        File destination = new File("ash-users.txt");
        if (destination.exists()) throw new IOException("Destination already exists");
        ArrayList<?> list;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("foodsaver-users.txt"))) {
            list = (ArrayList<?>) in.readObject();
        }
        try (BufferedWriter out = new BufferedWriter(new FileWriter(destination))) {
            out.write("ASH-USERS-1");
            out.newLine();
            for (Object item : list) {
                User user = (User) item;
                String type = "User", extra1 = "", extra2 = "";
                if (user instanceof Donor) {
                    type = "Donor";
                    extra1 = ((Donor) user).getCollectionAddress();
                    extra2 = ((Donor) user).getCollectionInstructions();
                } else if (user instanceof Recipient) {
                    type = "Recipient";
                    extra1 = ((Recipient) user).getPreferredCollectionMethod();
                }
                out.write(type + "|" + text(user.getUserID()) + "|" + text(user.getName())
                        + "|" + text(user.getPhone()) + "|" + text(user.getEmail())
                        + "|" + text(extra1) + "|" + text(extra2));
                out.newLine();
            }
        }
        System.out.println("Converted " + list.size() + " profiles; original file preserved.");
    }
}
