public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel(3);

        HotelRoom lux = new HotelRoom("Lux", 45000);
        HotelRoom standard = new HotelRoom("Standard");
        HotelRoom family = new HotelRoom("Family", 25000);

        hotel.add(lux);
        hotel.add(standard);
        hotel.add(family);

        System.out.println("All rooms:");
        hotel.printAll();
        System.out.println();

        System.out.println("Search ID 2: " + hotel.findById(2));
        System.out.println("Search ID 99: " + hotel.findById(99));
        System.out.println();

        System.out.println("Book Lux: " + lux.book());
        System.out.println("Book Lux again: " + lux.book());
        System.out.println("Is Lux available: " + lux.isAvailable());
        System.out.println("Available rooms:");
        hotel.printAvailable();
        System.out.println("Release Lux: " + lux.release());
        System.out.println();

        family.applyDiscount(10);
        System.out.println("Family price after 10% discount: " + family.getPricePerNight());
        System.out.println();

        standard.setRoomType("Comfort");
        standard.setPricePerNight(30000);
        System.out.println("Room " + standard.getId() + " is now " + standard.getRoomType());
        System.out.println(standard);
        System.out.println();

        System.out.println("Number of rooms: " + hotel.getCount());
        System.out.println("Number of available rooms: " + hotel.countAvailable());
        System.out.println("Average price: " + hotel.averagePrice());
        System.out.println();

        HotelRoom economy = new HotelRoom("Economy", 10000);
        System.out.println("Add Economy to full hotel: " + hotel.add(economy));
        System.out.println("Remove ID 2: " + hotel.removeById(2));
        System.out.println("Remove ID 99: " + hotel.removeById(99));
        System.out.println("Add Economy again: " + hotel.add(economy));
        hotel.printAll();
        System.out.println();

        Hotel emptyHotel = new Hotel(2);
        emptyHotel.printAll();
        System.out.println("Average price in empty hotel: " + emptyHotel.averagePrice());
        System.out.println();

        try {
            new HotelRoom("Lux", -500);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            family.applyDiscount(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("The program is still working");
    }
}
