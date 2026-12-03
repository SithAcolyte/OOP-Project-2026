/**
 * Shared behaviour promised by every FoodSaver user profile.
 * @author ASH
 */
package users;

// An interface declares WHAT a profile can do; implementing classes provide HOW.
public interface UserProfile_ash {
    // Method declarations end with semicolons because the bodies are in User_ash.
    public String getDetails();

    // Donors and recipients provide different roles using the same method name.
    public String getRole();

    // All profile types support updating their shared contact information.
    public void updateContactDetail(String phone, String email);
}
