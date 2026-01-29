package monarchHotel;

import java.util.Date;

public class Bookings {
    private Guest guestDetails;
    private Date date;
    private double amount;
    private Room roomBooked;

    public Bookings() {}


    public Bookings(Guest guestDetails, double amount) {
        this.guestDetails = guestDetails;
        this.amount = amount;
    }

    public Room getRoomBooked() {
        return roomBooked;
    }

    public void setRoomBooked(Room roomBooked) {
        this.roomBooked = roomBooked;
    }

    public Guest getGuestDetails() {
        return guestDetails;
    }

    public void setGuestDetails(Guest guestDetails) {
        this.guestDetails = guestDetails;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

}
