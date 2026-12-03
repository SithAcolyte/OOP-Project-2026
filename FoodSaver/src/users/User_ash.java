/**
 * FoodSaver user registration and profile management.
 * @author ASH
 */
package users;


public class User_ash implements UserProfile_ash {
 
    // Private fields hide the profile data; callers use getters and setters.
    private String userID;
    private String name;
    private String phone;
    private String email;

    // The constructor gives each new object its own starting values.
    public User_ash(String userID, String name, String phone, String email) {
        // Store the supplied value in this object.
        this.userID = userID;
        // Store the supplied value in this object.
        this.name = name;
        // Store the supplied value in this object.
        this.phone = phone;
        // Store the supplied value in this object.
        this.email = email;
    }

    // Getters read one field; setters update that field on this object. 
    public String getUserID() {
        // Return this private field to the caller.
        return userID;
    }

    public void setUserID(String userID) {
        // Store the supplied value in this object.
        this.userID = userID;
    }

    public String getName() {
        // Return this private field to the caller.
        return name;
    }

    public void setName(String name) {
        // Store the supplied value in this object.
        this.name = name;
    }

    public String getPhone() {
        // Return this private field to the caller.
        return phone;
    }

    public void setPhone(String phone) {
        // Store the supplied value in this object.
        this.phone = phone;
    }

    public String getEmail() {
        // Return this private field to the caller.
        return email;
    }

    public void setEmail(String email) {
        // Store the supplied value in this object.
        this.email = email;
    }
    
    // to change contact details, for future editing
    @Override
    public void updateContactDetail(String phone, String email){
        // Store the supplied value in this object.
        this.phone = phone;
        // Store the supplied value in this object.
        this.email = email;
    }
    
    //to display details
    @Override
    public String getDetails(){
        return "User ID: " + userID + "\nName: " + name +
         "\nPhone: " + phone + "\nEmail: " + email;       
    }
    
    // A base user has a general role; subclasses override this method.
    @Override
    public String getRole() {
        return "User";
    }

    // Object.toString() now returns useful profile information for every subtype.
    @Override
    public String toString() {
        // Dynamic dispatch calls a donor's or recipient's getDetails() at runtime.
        return getDetails();
    }
}
