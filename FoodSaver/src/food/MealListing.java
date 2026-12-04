/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package food;

/**
 * Represents a prepared meal donation.
 * Inherits common attributes from FoodListing and adds
 * dietary information and preparation time.
 *
 * @author Jamie Sisk
 */
public class MealListing extends FoodListing {

private String dietaryType; // Example: Vegan, Gluten-Free etc...
private String prepTime; // Example: 6pm today

  public MealListing(String listingID, String title, 
          int quantity, String donorID, 
          String dietaryType, String prepTime) {
      super(listingID, title, quantity, donorID);
        
        this.dietaryType = dietaryType;
        this.prepTime = prepTime;
    }
  
@Override
public String getDetails() {
    
    return "Meal Listing [ID: " + listingID 
            + ", Title: " + title 
            + ", Dietary: " + dietaryType 
            + ", Ready By: " + prepTime 
            + ", Quantity: " + quantity
            +", Status: "
            + (isAvailable() ? "Available" : "Unavailable")
            + "]";
    
}

//Getters and Setters

    public String getDietaryType() {
        return dietaryType;
    }

    public void setDietaryType(String dietaryType) {
        this.dietaryType = dietaryType;
    }

    public String getPrepTime() {
        return prepTime;
    }

    public void setPrepTime(String prepTime) {
        this.prepTime = prepTime;
    }

}
