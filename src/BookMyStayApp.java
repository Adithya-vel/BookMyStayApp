import java.util.*;

public class BookMyStayApp {

    static Scanner sc = new Scanner(System.in);

    // Room list (Static Inventory)
    static ArrayList<Room> rooms = new ArrayList<>();

    public static void main(String[] args) {

        initializeRooms(); // UC2 setup

        int choice;

        do {

            System.out.println("\n===== BOOK MY STAY APPLICATION =====");

            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewAllRooms();
                    break;

                case 2:
                    viewAvailableRooms();
                    break;

                case 3:
                    System.out.println("Exiting Application...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }

    // UC2 – Initialize static rooms
    static void initializeRooms() {

        rooms.add(new Room(101, "Standard", true));
        rooms.add(new Room(102, "Standard", true));
        rooms.add(new Room(201, "Deluxe", true));
        rooms.add(new Room(202, "Deluxe", false));
        rooms.add(new Room(301, "Suite", true));
    }

    // View all rooms
    static void viewAllRooms() {

        System.out.println("\n--- All Rooms ---");

        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    // View available rooms
    static void viewAvailableRooms() {

        System.out.println("\n--- Available Rooms ---");

        for (Room room : rooms) {

            if (room.available) {
                System.out.println(room);
            }
        }
    }
}


// Room class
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