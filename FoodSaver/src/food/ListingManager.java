/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package food;

import java.util.ArrayList;

/**
 * Manages food donation objects using an ArrayList.
 * Provides functionality to add, display, search,
 * update and delete food listings.
 *
 * @author Jamie Sisk
 */

public class ListingManager {
    private ArrayList<FoodListing> listings;
    
    public ListingManager() {
        listings = new ArrayList<>();
    }
    
    public void addListing(FoodListing listing) {
        if (searchListing(listing.getListingID()) !=null) {
            throw new IllegalArgumentException("Listing ID already exists.");
    }
        listings.add(listing);
        System.out.println("Successfully added: " + listing.getTitle());
    }
    
    public void displayListings() {
        System.out.println("\n--- Current Food Listings ---");
        if (listings.isEmpty()) {
            System.out.println("No listings available.");
        } else {
            for (FoodListing l : listings) {
                System.out.println(l.getDetails());
            }
        }
    }
    
    public FoodListing searchListing(String id) {
        for (FoodListing l : listings) {
            if(l.getListingID().equalsIgnoreCase(id)) {
                return l;
            }
        }
        return null;
    }
    
    public boolean updateListingQuantity(String id, int newQuantity) {
        FoodListing l = searchListing(id);
        
        if(newQuantity < 0){
            System.out.println("Quantity cannot be negative.");
            return false;
        }
        
        if (l != null) {
            l.setQuantity(newQuantity);
            System.out.println("Updated listing " + id + " with quantity" + newQuantity);
            return true;
        }
        System.out.println("Listing ID " + id + " not found for update.");
        return false;
    }
    
    public boolean deleteListing(String id) {
        FoodListing l = searchListing(id);
        if (l != null) {
            listings.remove(l);
            System.out.println("Successfully deleted listing ID: " + id);
            return true;
        }
        System.out.println("Listing ID " + id + " not found for deletion.");
        return false;
    }

    public ArrayList<FoodListing> getListings() {
        return new ArrayList<>(listings);
    }
    public void clearListings() {
        listings.clear();
    }
    

    
}
