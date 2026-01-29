package monarchHotel;

public enum RoomType {
    SINGLE(4500),DOUBLE(3000),SUITE(9000);
    private int price;

    RoomType(int price) {
        this.price = price;
    }

    public int getPrice() {
        return this.price;
    }


    public void setPrice(int newPrice) {
        this.price = newPrice;
    }
}
