package monarchHotel;

import java.util.Date;

public class Room {
    private RoomType roomType;
    private RoomStatus roomStatus;
    private double price;
    private int RoomNumber;
    private static int number;
    private Date checkIn;
    private Date checkOut;

    public Room(){

    }
    public Room(RoomType roomType, RoomStatus roomStatus) {
        number++;
        this.roomType = roomType;
        this.roomStatus = roomStatus;
        RoomNumber = number;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(Date checkIn) {
        this.checkIn = checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(Date checkOut) {
        this.checkOut = checkOut;
    }



    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getRoomNumber() {
        return RoomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        RoomNumber = roomNumber;
    }


}
