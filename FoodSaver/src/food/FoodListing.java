/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package food;

/**
 *
 * @author jsisk
 */
public abstract class FoodListing implements Collectable {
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
    
    //Abstract methods to be implemented by subclasses
    public abstract String getDetails();
    
    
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
