/**
 * FoodSaver user registration and profile management.
 * @author ASH
 */
package users;

public class Donor_ash extends User_ash {
    
    private String collectionAddress;
    private String collectionInstructions;
    
    public Donor_ash(String userID, String name,
            String phone, String email,
            String collectionAddress, String collectionInstructions){
        
        // Initialise the shared fields using the superclass constructor.
        super(userID, name, phone, email);
        
        // Save the value in this profile.
        this.collectionAddress = collectionAddress;
        // Save the value in this profile.
        this.collectionInstructions = collectionInstructions;
    }
    
    public String getCollectionAddress(){
        return collectionAddress;
    }
    
    public String getCollectionInstructions(){
        return collectionInstructions;
    }
    
    public void updateCollectionDetails(
            String collectionAddress,
            String collectionInstructions) {
        
        // Save the value in this profile.
        this.collectionAddress = collectionAddress;
        // Save the value in this profile.
        this.collectionInstructions = collectionInstructions;        
    }
    
    // Override the inherited method to include details specific to this role.
    @Override
    public String getDetails(){
        return super.getDetails() + "\nCollection Address: " + collectionAddress+ "\nCollection Instructions: " + collectionInstructions;
    }
    

    // The table calls this method through an User_ash reference (polymorphism).
    @Override
    public String getRole() {
        return "Donor";
    }

    // Return the complete details when this object is displayed as text.
    @Override
    public String toString() {
        return getDetails();
    }

    // Allow the collection address to be changed without exposing the field.
    public void setCollectionAddress(String collectionAddress) {
        // Save the value in this profile.
        this.collectionAddress = collectionAddress;
    }

    // Allow the donor to revise their pickup instructions.
    public void setCollectionInstructions(String collectionInstructions) {
        // Save the value in this profile.
        this.collectionInstructions = collectionInstructions;
    }
}
