/**
 * FoodSaver user registration and profile management.
 * @author ASH
 */
package users;

public class Recipient_ash extends User_ash {

    private String preferredCollectionMethod;

    public Recipient_ash(String userID, String name, String phone,
                     String email, String preferredCollectionMethod) {
        // Initialise the shared fields using the superclass constructor.
        super(userID, name, phone, email);
        // Save the value in this profile.
        setPreferredCollectionMethod(preferredCollectionMethod);
    }

    public String getPreferredCollectionMethod() {
        return preferredCollectionMethod;
    }

    public void setPreferredCollectionMethod(String method) {
        // Save the value in this profile.
        this.preferredCollectionMethod = "Volunteer collection".equals(method)
                ? "Proxy Pickup" : method;
    }

    // Override the inherited method to include details specific to this role.
    @Override
    public String getDetails() {
        return super.getDetails()
                + "\nPreferred Collection Method: " + preferredCollectionMethod;
    }

    // The table calls this method through an User_ash reference (polymorphism).
    @Override
    public String getRole() {
        return "Recipient";
    }

    // Return the complete details when this object is displayed as text.
    @Override
    public String toString() {
        return getDetails();
    }
}
