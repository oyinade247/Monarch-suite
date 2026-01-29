package monarchHotel;

import java.util.ArrayList;

public class Hotel {
    private ArrayList<Room> rooms;
    private ArrayList<Guest> guests;
    private Record records;

    public Hotel() {
        records = new Record();
        rooms = new ArrayList<>();
        guests = new ArrayList<>();
    }


    public void addBookings(Bookings booking) {
        records.addBooking(booking);
    }


    public void addRooms(Room room){
            rooms.add(room);
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public ArrayList<Bookings> getBookings() {
        return records.getBookings();
    }

    public void addGuest(Guest guest) {
        this.guests.add(guest);
    }

    public ArrayList<Guest>  getGuest(){
        return guests;
    }

    public Guest loginGuest(String email, String password) {
        return guests.stream()
                .filter(guest -> guest.getPassword().equals(password) && guest.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }

}
