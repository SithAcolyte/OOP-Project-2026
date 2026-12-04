/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package food;

/**
 * Represents a bakery food donation.
 * Extends FoodListing with allergen information
 * and the date the product was baked.
 *
 * @author Jamie Sisk
 */

public class BakeryListing extends FoodListing {
    private boolean containsAllergens;
    private String bakedDate;  
    
    public BakeryListing(String listingID, String title, int quantity, String donorID, boolean containsAllergens, String bakedDate) {
        super(listingID, title, quantity, donorID);
        this.containsAllergens = containsAllergens;
        this.bakedDate = bakedDate;
    }
      
        @Override
        public String getDetails() {
            return "Bakery Listing [ID: " + listingID 
                    + ", Title: " + title 
                    + ", Baked Date: " + bakedDate 
                    + ", Allergens Present: " + containsAllergens
                    +", Quantity: " + quantity
                    +", Status: "              
                    + (isAvailable() ? "Available" : "Unavailable")
                    + "]";
        }
        //Getters and Setters

    public boolean isContainsAllergens() {
        return containsAllergens;
    }

    public void setContainsAllergens(boolean containsAllergens) {
        this.containsAllergens = containsAllergens;
    }

    public String getBakedDate() {
        return bakedDate;
    }

    public void setBakedDate(String bakedDate) {
        this.bakedDate = bakedDate;
    }
}




