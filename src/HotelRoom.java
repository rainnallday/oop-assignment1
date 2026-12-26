public class HotelRoom {
    private static int nextId = 1;

    private final int id;
    private String roomType;
    private double pricePerNight;
    private boolean available;

    public HotelRoom(String roomType, double pricePerNight) {
        setRoomType(roomType);
        setPricePerNight(pricePerNight);
        this.available = true;
        this.id = nextId++;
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

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.pricePerNight = pricePerNight;
    }

    public void setRoomType(String roomType) {
        if (roomType == null || roomType.isBlank()) {
            throw new IllegalArgumentException("Room type must not be empty");
        }
        this.roomType = roomType;
    }



}
