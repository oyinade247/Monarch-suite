package monarchHotel;

public class Guest extends User {


    private String password;

    public Guest(String name, String phoneNumber, String email, String password) {
        super(name, phoneNumber, email);
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public Bookings bookRoom(Room room, Bookings booking){
        if(checkRoomAvailability(room)){
            room.setRoomStatus(RoomStatus.ISOCCUPPIED);
            booking.setRoomBooked(room);
            booking.setGuestDetails(this);
        }
        return booking;
    }
    public boolean checkRoomAvailability(Room room){
        return room.getRoomStatus() == RoomStatus.ISAVAILIABLE;
    }

    public void editProfile(String name,String phoneNumber, String email) {
       setName(name);
        setEmail(email);
        setPhoneNumber(phoneNumber);
    }

    public void cancelRoomBooking(Room room){
        if(room.getRoomStatus() == RoomStatus.ISOCCUPPIED){
            room.setRoomStatus(RoomStatus.ISAVAILIABLE);
        }
    }





}
