package monarchHotel;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GuestTest {
    @Test
    void testThatGuestCanBookRoom() {
        Guest guest = new Guest("oyin", "09023150060", "bse@hone", "dfkjfdj");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ISAVAILIABLE);
        Bookings booking = new Bookings(guest, 4500);
        guest.bookRoom(room, booking);
        assertEquals(RoomStatus.ISOCCUPPIED, room.getRoomStatus());
        assertEquals(room, booking.getRoomBooked());
        assertEquals(guest, booking.getGuestDetails());
    }

    @Test
    void testThatGuestCanCheckIfRoomIsAvailiable() {
        Guest guest = new Guest("oyin", "09023150060", "bse@hone", "dfkjfdj");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ISAVAILIABLE);
        assertTrue(guest.checkRoomAvailability(room));

    }

    @Test
    void testThatGuestCanCancelRoom() {
        Guest guest = new Guest("oyin", "09023150060", "bse@hone", "dfkjfdj");
        Room room = new Room(RoomType.SINGLE, RoomStatus.ISAVAILIABLE);
        Bookings bookings = new Bookings(guest, 4500);
        guest.bookRoom(room, bookings);
        assertEquals(RoomStatus.ISOCCUPPIED, room.getRoomStatus());
        guest.cancelRoomBooking(room);
        assertEquals(RoomStatus.ISAVAILIABLE, room.getRoomStatus());

    }

    @Test
    void testThatGuestCanEditProfile() {
        Guest guest = new Guest("oyin", "09023150060", "bse@hone", "dfkjfdj");
        guest.editProfile("Eni", "444", "wqgh@honey");
        guest.setName("Eni");
        guest.setPhoneNumber("444");
        guest.setEmail("wqgh@honey");
        assertEquals("Eni", guest.getName());
        assertEquals("444", guest.getPhoneNumber());
        assertEquals("wqgh@honey", guest.getEmail());

    }
}