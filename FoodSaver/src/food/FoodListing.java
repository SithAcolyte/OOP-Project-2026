/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package food;

/**
 * Abstract superclass representing a food donation.
 * Stores common attributes shared by meal and bakery listings.
 * Implements the Collectable interface to determine availability.
 *
 * @author Jamie Sisk
 */

public abstract class FoodListing implements Collectable {
    
    // Protected attributes are shared with the MealListing
// and BakeryListing subclasses through inheritance.
    
    protected String listingID;
    protected String title;
    protected int quantity;
    protected String donorID;

    //Constructor
    public FoodListing(String listingID, String title, int quantity, String donorID) {
        this.listingID = listingID;
        this.title = title;
        setQuantity(quantity);
        this.donorID = donorID;
    }
    
    
   // Abstract method requiring each subclass to provide
    // its own implementation of the listing details.
    public abstract String getDetails();
    
    
    // Implements the Collectable interface.
// A donation is available when its quantity is greater than zero.
    @Override
    public boolean isAvailable() {
        return quantity > 0;
    }
    
    //Getters and Setters

    public String getListingID() {
        return listingID;
    }

    public void setListingID(String listingID) {
        this.listingID = listingID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDonorID() {
        return donorID;
    }

    public void setDonorID(String donorID) {
        this.donorID = donorID;
    }
  
}
