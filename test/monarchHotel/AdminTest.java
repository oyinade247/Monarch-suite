package monarchHotel;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class AdminTest {


    @Test
    void testThatAdminCanViewAllRoom() {
        Admin admin = new Admin("oyin","2243", "shs@","password");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ISAVAILIABLE);
        admin.addRoom(room);

        assertTrue(admin.viewAllRoom().contains(room));
        assertEquals(1, admin.viewAllRoom().size());

    }

    @Test
    void adminCanAddMoreRooms(){
        Admin admin = new Admin("oyin","2243", "shs@","password");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ISAVAILIABLE);
        Hotel hotel = new Hotel();
        admin.addRoom(room);
        assertTrue(admin.viewAllRoom().contains(room));
    }



    @Test
    void testThatAdminCanGetGuestDetails() {
        Admin admin = new Admin("oyin","2243", "shs@", "password");
        Guest guest = new Guest("oyin", "09023150060", "bse@hone", "dfkjfdj");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ISAVAILIABLE);
        admin.addRoom(room);
        Bookings bookings = new Bookings();
        Bookings bookingResult = guest.bookRoom(room, bookings);
        admin.addBooking(bookingResult);
        assertNotNull(admin.getGuestBookings("bse@hone"));
        Bookings booking1 = admin.guestDetails(1);
        assertNotNull(booking1);
        assertEquals(guest,booking1.getGuestDetails());
    }

    @Test
    void markRoomMaintenance() {
        Admin admin = new Admin("oyin","2243", "shs@","password");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ONMAINTANANCE);
        admin.addRoom(room);
        assertEquals(RoomStatus.ONMAINTANANCE, room.getRoomStatus());
    }

    @Test
    void testThatAdminCangetGuestBookings() {
        Admin admin = new Admin("oyin","2243", "shs@","password");
        Guest guest = new Guest("oyin", "09023150060", "bse@hone", "dfkjfdj");
        Guest guest1 = new Guest("eric","090455","ere@hone","222");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ONMAINTANANCE);
        Room room1 = new Room(RoomType.DOUBLE, RoomStatus.ONMAINTANANCE);
        admin.addRoom(room);
        admin.addRoom(room1);
        Bookings bookings = new Bookings();
        Bookings bookings1 = new Bookings();
        Bookings bookingss = guest.bookRoom(room,bookings);
        Bookings bookings2 = guest1.bookRoom(room1,bookings1);
        assertNotNull(admin.getGuestBookings("bse@hone"));
        assertNotNull(admin.getGuestBookings("ere@hone"));


    }

//    @Test
//    void adminCanGenerateReports() {
//        Admin admin = new Admin("oyin","2243", "shs@","password");
//
//    }
}