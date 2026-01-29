package monarchHotel;

import java.util.ArrayList;

public class Record {
    ArrayList<Bookings> bookings;

    public Record() {
        bookings = new ArrayList<>();
    }

    public void addBooking(Bookings booking) {
        this.bookings.add(booking);
    }

    public ArrayList<Bookings> getBookings() {
        return bookings;
    }
}
