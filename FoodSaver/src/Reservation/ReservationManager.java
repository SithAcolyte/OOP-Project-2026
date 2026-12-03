package Reservation;

import java.util.ArrayList;
import java.util.Iterator;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReservationManager {

    private ArrayList<Reservation> reservations;

    public ReservationManager() {
        reservations = new ArrayList<>();
    }

    // Add reservation
    public boolean addReservation(Reservation reservation) {
        if (searchReservation(reservation.getReservationID()) != null) {
            return false;
        }

        reservations.add(reservation);
        return true;
    }

    // Display all reservations
    public ArrayList<Reservation> getAllReservations() {
        return reservations;
    }

    // Search reservation by ID
    public Reservation searchReservation(String reservationID) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationID().equalsIgnoreCase(reservationID)) {
                return reservation;
            }
        }
        return null;
    }

    // Update reservation status
    public boolean updateReservationStatus(String reservationID, String newStatus) {
        Reservation reservation = searchReservation(reservationID);

        if (reservation != null) {
            reservation.setStatus(newStatus);
            return true;
        }

        return false;
    }

    // Delete reservation
    public boolean deleteReservation(String reservationID) {
        // Iterator goes through the list one reservation at a time
        Iterator<Reservation> it = reservations.iterator();

        while (it.hasNext()) {                    // is there another reservation?
            Reservation reservation = it.next();  // get that reservation

            if (reservation.getReservationID().equalsIgnoreCase(reservationID)) {
                it.remove();                      // safely remove it from the list
                return true;
            }
        }

        return false; // ID not found, nothing deleted
    }

    // Confirm self collection
    public boolean collectByRequester(String reservationID) {
        Reservation reservation = searchReservation(reservationID);

        if (reservation instanceof SelfPickupReservation) {
            ((SelfPickupReservation) reservation).collectReservation();
            return true;
        }

        return false;
    }

    // Confirm proxy collection
    public boolean collectByProxy(String reservationID) {
        Reservation reservation = searchReservation(reservationID);

        if (reservation instanceof ProxyPickupReservation) {
            ((ProxyPickupReservation) reservation).collectReservation();
            return true;
        }

        return false;
    }

    // Save reservations to a text file
    public boolean saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("reservations.txt"))) {

            for (Reservation reservation : reservations) {

                if (reservation instanceof ProxyPickupReservation) {
                    ProxyPickupReservation proxy =
                            (ProxyPickupReservation) reservation;

                    writer.write("PROXY|"
                            + reservation.getReservationID() + "|"
                            + reservation.getFoodName() + "|"
                            + reservation.getRequesterName() + "|"
                            + reservation.getPickupLocation() + "|"
                            + reservation.getPickupDate() + "|"
                            + reservation.getPickupTime() + "|"
                            + proxy.getProxyName() + "|"
                            + proxy.getRelationship() + "|"
                            + reservation.getStatus());

                } else {
                    writer.write("SELF|"
                            + reservation.getReservationID() + "|"
                            + reservation.getFoodName() + "|"
                            + reservation.getRequesterName() + "|"
                            + reservation.getPickupLocation() + "|"
                            + reservation.getPickupDate() + "|"
                            + reservation.getPickupTime() + "|"
                            + reservation.getStatus());
                }

                writer.newLine();
            }

            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Load reservations from a text file
    public boolean loadFromFile() {
        ArrayList<Reservation> loadedReservations = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader("reservations.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data[0].equals("SELF") && data.length == 8) {
                    SelfPickupReservation reservation =
                            new SelfPickupReservation(
                                    data[1], data[2], data[3],
                                    data[4], data[5], data[6]);

                    reservation.setStatus(data[7]);
                    loadedReservations.add(reservation);

                } else if (data[0].equals("PROXY") && data.length == 10) {
                    ProxyPickupReservation reservation =
                            new ProxyPickupReservation(
                                    data[1], data[2], data[3],
                                    data[4], data[5], data[6],
                                    data[7], data[8]);

                    reservation.setStatus(data[9]);
                    loadedReservations.add(reservation);
                }
            }

            reservations.clear();
            reservations.addAll(loadedReservations);

            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}