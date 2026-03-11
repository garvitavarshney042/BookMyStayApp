import java.util.*;

// Domain Model: Room
class Room {
    private String type;
    private double price;
    private String amenities;

    public Room(String type, double price, String amenities) {
        this.type = type;
        this.price = price;
        this.amenities = amenities;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String getAmenities() {
        return amenities;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + type);
        System.out.println("Price per Night: ₹" + price);
        System.out.println("Amenities: " + amenities);
    }
}

// Inventory (State Holder)
class Inventory {

    private Map<String, Integer> roomAvailability = new HashMap<>();

    public void addRoomType(String type, int count) {
        roomAvailability.put(type, count);
    }

    public int getAvailability(String type) {
        return roomAvailability.getOrDefault(type, 0);
    }

    public Set<String> getRoomTypes() {
        return roomAvailability.keySet();
    }
}

// Search Service (Read-Only Access)
class SearchService {

    public void searchRooms(Inventory inventory, Map<String, Room> roomCatalog) {

        System.out.println("Available Rooms:");
        System.out.println("--------------------------");

        for (String type : inventory.getRoomTypes()) {

            int available = inventory.getAvailability(type);

            // Validation: show only available rooms
            if (available > 0) {

                Room room = roomCatalog.get(type);

                if (room != null) {
                    room.displayDetails();
                    System.out.println("Available Count: " + available);
                    System.out.println("--------------------------");
                }
            }
        }
    }
}

// Main Class
public class BookMyStayApp {

    public static void main(String[] args) {

        // Create Inventory
        Inventory inventory = new Inventory();

        inventory.addRoomType("Single", 5);
        inventory.addRoomType("Double", 3);
        inventory.addRoomType("Suite", 0); // Not available

        // Create Room Catalog
        Map<String, Room> roomCatalog = new HashMap<>();

        roomCatalog.put("Single", new Room("Single", 1000, "WiFi, AC, TV"));
        roomCatalog.put("Double", new Room("Double", 1800, "WiFi, AC, TV, Mini Fridge"));
        roomCatalog.put("Suite", new Room("Suite", 3500, "WiFi, AC, TV, Jacuzzi, Living Area"));

        // Guest searches for rooms
        SearchService searchService = new SearchService();
        searchService.searchRooms(inventory, roomCatalog);
    }
}