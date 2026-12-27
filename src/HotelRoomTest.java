public class HotelRoomTest {
    public static void main(String[] args) {
        // normal cases
        HotelRoom room = new HotelRoom("Lux", 45000);
        check("price is saved", room.getPricePerNight() == 45000);
        check("default price is 20000", new HotelRoom("Standard").getPricePerNight() == 20000);
        check("free room can be booked", room.book());
        room.applyDiscount(10);
        check("10% discount works", room.getPricePerNight() == 40500);
        System.out.println();

        // boundary cases
        check("price 0.01 is accepted", new HotelRoom("Cheap", 0.01).getPricePerNight() == 0.01);
        Hotel hotel = new Hotel(1);
        check("average price of empty hotel is 0", hotel.averagePrice() == 0);
        check("last free place can be used", hotel.add(room));
        check("full hotel does not accept a room", !hotel.add(new HotelRoom("Extra")));
        System.out.println();

        // invalid cases
        try {
            new HotelRoom("Lux", 0);
            check("price 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("price 0 is rejected", true);
        }
        try {
            new HotelRoom("", 20000);
            check("empty room type is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty room type is rejected", true);
        }
        try {
            room.applyDiscount(100);
            check("100% discount is rejected", false);
        } catch (IllegalArgumentException e) {
            check("100% discount is rejected", true);
        }
        try {
            new Hotel(0);
            check("hotel with 0 places is rejected", false);
        } catch (IllegalArgumentException e) {
            check("hotel with 0 places is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        if (ok) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}