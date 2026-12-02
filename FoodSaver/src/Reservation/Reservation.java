
package Reservation;

public class Reservation {

    private String reservationID;
    private String foodName;
    private String requesterName;
    private String pickupLocation;
    private String pickupTime;
    private String status;

    // Constructor
    public Reservation(String reservationID, String foodName,
            String requesterName, String pickupLocation,
            String pickupTime) {

        this.reservationID = reservationID;
        this.foodName = foodName;
        this.requesterName = requesterName;
        this.pickupLocation = pickupLocation;
        this.pickupTime = pickupTime;
        this.status = "Reserved";
    }

    // Getters
    public String getReservationID() {
        return reservationID;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getPickupTime() {
        return pickupTime;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }

    // Display reservation information
    @Override
    public String toString() {
        return "Reservation ID: " + reservationID
                + "\nFood: " + foodName
                + "\nRequester: " + requesterName
                + "\nPickup Location: " + pickupLocation
                + "\nPickup Time: " + pickupTime
                + "\nStatus: " + status;
    }
}
