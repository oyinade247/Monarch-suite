package monarchHotel;

import java.util.ArrayList;
import java.util.Objects;

public class Admin extends User {

    private Hotel hotel;
    private String password;

    public Admin(String name, String phoneNumber, String email, String password) {
        super(name, phoneNumber, email);
        this.hotel = new Hotel();
        this.password = password;
    }

    public void addRoom(Room room) {
        hotel.addRooms(room);
    }

    public ArrayList<Room> viewAllRoom() {
        return hotel.getRooms();
    }

//    public void manageReservation(monarchHotel.Guest guest, monarchHotel.Bookings bookings){
//        if(guest.getName().equals(bookings.getGuestDetails())){
//            bookings.setGuestDetails(guest);
//        }
//    }


    public String getPassword() {
        return password;
    }

    public Bookings guestDetails(int roomNumber) {
        ArrayList<Bookings> bookings = hotel.getBookings();

        for (Bookings bookings1 : bookings) {
            if (bookings1.getRoomBooked().getRoomNumber() == roomNumber) {
                return bookings1;
            }
        }
        return null;
    }

    public void markRoomMaintenance(Room room) {
        if (room.getRoomStatus() == RoomStatus.ONMAINTANANCE) {
            room.setRoomStatus(RoomStatus.ONMAINTANANCE);
        }
    }

    public ArrayList<Bookings> getGuestBookings(String email) {
        ArrayList<Bookings> bookings = hotel.getBookings();
        ArrayList<Bookings> userBookings = new ArrayList<>();
        for (Bookings booking : bookings) {
            if (Objects.equals(booking.getGuestDetails().getEmail(), email)) {
                userBookings.add(booking);
            }
        }
        return userBookings;
    }

//    public void generateReports() {
//
//    }


    public void addBooking(Bookings booking) {
        this.hotel.addBookings(booking);
    }


    public Guest loginGuest(String email, String password) {
        return hotel.loginGuest(email, password);
    }


    public void addGuest(Guest guest) {
        hotel.addGuest(guest);
    }
}
