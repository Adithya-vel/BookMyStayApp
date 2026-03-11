import java.util.*;

public class BookMyStayApp {

    static Scanner sc = new Scanner(System.in);

    // Centralized inventory
    static HashMap<String, ArrayList<Room>> roomInventory = new HashMap<>();

    public static void main(String[] args) {

        initializeInventory();

        int choice;

        do {
            System.out.println("\n===== BOOK MY STAY APPLICATION =====");
            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Search Rooms By Type");
            System.out.println("4. Search Available Rooms By Type");
            System.out.println("5. Check Specific Room Availability");
            System.out.println("6. Exit");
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
                    searchAvailableRoomsByType();
                    break;
                case 5:
                    checkSpecificRoomAvailability();
                    break;
                case 6:
                    System.out.println("Exiting Application...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }

    static void initializeInventory() {
        roomInventory.put("Standard", new ArrayList<>());
        roomInventory.put("Deluxe", new ArrayList<>());
        roomInventory.put("Suite", new ArrayList<>());

        roomInventory.get("Standard").add(new Room(101, "Standard", true));
        roomInventory.get("Standard").add(new Room(102, "Standard", false));

        roomInventory.get("Deluxe").add(new Room(201, "Deluxe", true));
        roomInventory.get("Deluxe").add(new Room(202, "Deluxe", true));

        roomInventory.get("Suite").add(new Room(301, "Suite", false));
        roomInventory.get("Suite").add(new Room(302, "Suite", true));
    }

    static void viewAllRooms() {
        System.out.println("\n--- All Rooms ---");
        for (String type : roomInventory.keySet()) {
            System.out.println("\nRoom Type: " + type);
            for (Room room : roomInventory.get(type)) {
                System.out.println(room);
            }
        }
    }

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

    static void searchAvailableRoomsByType() {
        System.out.print("Enter room type (Standard / Deluxe / Suite): ");
        String type = sc.nextLine();

        if (roomInventory.containsKey(type)) {
            boolean found = false;
            System.out.println("\n--- Available " + type + " Rooms ---");

            for (Room room : roomInventory.get(type)) {
                if (room.available) {
                    System.out.println(room);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No available rooms found in this category.");
            }
        } else {
            System.out.println("Invalid room type");
        }
    }

    static void checkSpecificRoomAvailability() {
        System.out.print("Enter room number to check: ");
        int roomNumber = sc.nextInt();

        boolean found = false;

        for (String type : roomInventory.keySet()) {
            for (Room room : roomInventory.get(type)) {
                if (room.roomNumber == roomNumber) {
                    found = true;
                    if (room.available) {
                        System.out.println("Room " + roomNumber + " is available.");
                    } else {
                        System.out.println("Room " + roomNumber + " is not available.");
                    }
                }
            }
        }

        if (!found) {
            System.out.println("Room not found.");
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