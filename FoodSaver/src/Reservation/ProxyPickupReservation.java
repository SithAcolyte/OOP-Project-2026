
package Reservation;

public class ProxyPickupReservation extends Reservation
        implements CollectionMethod {

    private String proxyName;
    private String relationship;

    public ProxyPickupReservation(String reservationID, String foodName,
            String requesterName, String pickupLocation,
            String pickupDate, String pickupTime,
            String proxyName, String relationship) {

        super(reservationID, foodName, requesterName,
                pickupLocation, pickupDate, pickupTime);

        this.proxyName = proxyName;
        this.relationship = relationship;
    }

    public String getProxyName() {
        return proxyName;
    }

    public String getRelationship() {
        return relationship;
    }

    @Override
    public void collectReservation() {
       setStatus("Complete");   
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nCollected by: " + proxyName
                + "\nRelationship: " + relationship;
    }
}
