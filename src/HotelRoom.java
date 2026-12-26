public class HotelRoom {
    private static int nextId = 1;

    private final int id;
    private String roomType;
    private double pricePerNight;
    private boolean available;

    public HotelRoom(String roomType, double pricePerNight) {
        this.id = nextId++;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.available = true;
    }

    public HotelRoom(String roomType) {
        this(roomType, 20000);
    }

    public int getId() {
        return id;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }
}
