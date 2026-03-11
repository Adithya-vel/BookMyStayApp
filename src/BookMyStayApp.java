import java.util.Scanner;

public class BookMyStayApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      BOOK MY STAY APPLICATION   ");
        System.out.println("   Hotel Booking Management App  ");
        System.out.println("=================================");

        int choice;

        do {

            System.out.println("\nMain Menu");
            System.out.println("1. View Rooms");
            System.out.println("2. Search Rooms");
            System.out.println("3. Booking Request");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Room viewing feature will be implemented in UC2.");
                    break;

                case 2:
                    System.out.println("Room search feature will be implemented in UC4.");
                    break;

                case 3:
                    System.out.println("Booking request feature will be implemented in UC5.");
                    break;

                case 4:
                    System.out.println("Thank you for using BookMyStayApp!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);
    }
}