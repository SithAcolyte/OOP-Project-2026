
package Reservation;

public class SelfPickupReservation extends Reservation
        implements CollectionMethod {

    public SelfPickupReservation(String reservationID, String foodName,
            String requesterName, String pickupLocation,
            String pickupDate, String pickupTime) {

        super(reservationID, foodName, requesterName,
                pickupLocation, pickupDate, pickupTime);
    }

    @Override
    public void collectReservation() {
        setStatus("Complete");
    }
}
