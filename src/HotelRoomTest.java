public class HotelRoomTest {
    public static void main(String[] args) {
        HotelRoom room = new HotelRoom("Lux", 45000);
        check("price is saved", room.getPricePerNight() == 45000);
        check("default price is 20000", new HotelRoom("Standard").getPricePerNight() == 20000);
        check("free room can be booked", room.book());
        room.applyDiscount(10);
        check("10% discount works", room.getPricePerNight() == 40500);
    }

    static void check(String name, boolean ok) {
        if (ok) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}