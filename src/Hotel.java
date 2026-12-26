    public class Hotel {
        private HotelRoom[] rooms;
        private int count;

        public Hotel(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacity must be positive");
            }
            rooms = new HotelRoom[capacity];
            count = 0;
        }

        public boolean add(HotelRoom room) {
            if (room == null) {
                throw new IllegalArgumentException("Room must not be null");
            }
            if (count == rooms.length) {
                return false;
            }
            rooms[count] = room;
            count++;
            return true;
        }

        public HotelRoom findById(int id) {
            for (int i = 0; i < count; i++) {
                if (rooms[i].getId() == id) {
                    return rooms[i];
                }
            }
            return null;
        }

        public boolean removeById(int id) {
            for (int i = 0; i < count; i++) {
                if (rooms[i].getId() == id) {
                    for (int j = i; j < count - 1; j++) {
                        rooms[j] = rooms[j + 1];
                    }
                    rooms[count - 1] = null;
                    count--;
                    return true;
                }
            }
            return false;
        }

        public int getCount() {
            return count;
        }

        public double averagePrice() {
            if (count == 0) {
                return 0;
            }
            double sum = 0;
            for (int i = 0; i < count; i++) {
                sum = sum + rooms[i].getPricePerNight();
            }
            return sum / count;
        }

        public int countAvailable() {
            int result = 0;
            for (int i = 0; i < count; i++) {
                if (rooms[i].isAvailable()) {
                    result++;
                }
            }
            return result;
        }

        public void printAvailable() {
            if (countAvailable() == 0) {
                System.out.println("No available rooms");
                return;
            }
            for (int i = 0; i < count; i++) {
                if (rooms[i].isAvailable()) {
                    System.out.println(rooms[i]);
                }
            }
        }

        public void printAll() {
            if (count == 0) {
                System.out.println("Hotel is empty");
                return;
            }
            for (int i = 0; i < count; i++) {
                System.out.println(rooms[i]);
            }
        }
    }
