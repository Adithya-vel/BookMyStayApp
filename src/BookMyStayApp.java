import java.util.*;

public class BookMyStayApp {

    static Scanner sc = new Scanner(System.in);

    // UC3 - Centralized Inventory using HashMap
    static HashMap<String, ArrayList<Room>> roomInventory = new HashMap<>();

    public static void main(String[] args) {

        initializeInventory();

        int choice;

        do {
            System.out.println("\n===== BOOK MY STAY APPLICATION =====");
            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Search Rooms By Type");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewAllRooms();
                    break;
                case 2:
                    viewAvailableRooms();
                    break;
                case 3:
                    searchRoomsByType();
                    break;
                case 4:
                    System.out.println("Exiting Application...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);
    }

    // UC3 - Initialize centralized inventory
    static void initializeInventory() {

        roomInventory.put("Standard", new ArrayList<>());
        roomInventory.put("Deluxe", new ArrayList<>());
        roomInventory.put("Suite", new ArrayList<>());

        roomInventory.get("Standard").add(new Room(101, "Standard", true));
        roomInventory.get("Standard").add(new Room(102, "Standard", true));

        roomInventory.get("Deluxe").add(new Room(201, "Deluxe", true));
        roomInventory.get("Deluxe").add(new Room(202, "Deluxe", false));

        roomInventory.get("Suite").add(new Room(301, "Suite", true));
    }

    // View all rooms
    static void viewAllRooms() {
        System.out.println("\n--- All Rooms ---");

        for (String type : roomInventory.keySet()) {
            System.out.println("\nRoom Type: " + type);
            for (Room room : roomInventory.get(type)) {
                System.out.println(room);
            }
        }
    }

    // View only available rooms
    static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");

        for (String type : roomInventory.keySet()) {
            boolean found = false;

            for (Room room : roomInventory.get(type)) {
                if (room.available) {
                    if (!found) {
                        System.out.println("\nRoom Type: " + type);
                        found = true;
                    }
                    System.out.println(room);
                }
            }
        }
    }

    // Search rooms by room type
    static void searchRoomsByType() {
        System.out.print("Enter room type (Standard / Deluxe / Suite): ");
        String type = sc.nextLine();

        if (roomInventory.containsKey(type)) {
            System.out.println("\n--- Rooms in " + type + " Category ---");
            for (Room room : roomInventory.get(type)) {
                System.out.println(room);
            }
        } else {
            System.out.println("Invalid room type");
        }
    }
}

class Room {
    int roomNumber;
    String roomType;
    boolean available;

    Room(int roomNumber, String roomType, boolean available) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.available = available;
    }

    public String toString() {
        return "Room Number: " + roomNumber +
                " | Type: " + roomType +
                " | Available: " + available;
    }
}