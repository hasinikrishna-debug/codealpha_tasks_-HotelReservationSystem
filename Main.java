import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        while (true) {

            System.out.println(
                    "\n===== HOTEL RESERVATION SYSTEM =====");

            System.out.println(
                    "1. View All Rooms");

            System.out.println(
                    "2. Search Room Category");

            System.out.println(
                    "3. Book Room");

            System.out.println(
                    "4. Cancel Reservation");

            System.out.println(
                    "5. View Booking Details");

            System.out.println(
                    "6. Exit");

            System.out.print(
                    "Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    hotel.displayRooms();
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print(
                            "Enter Category (Standard/Deluxe/Suite): ");

                    String category =
                            sc.nextLine();

                    hotel.searchByCategory(
                            category);

                    break;

                case 3:

                    System.out.print(
                            "Enter Room Number: ");

                    int roomNo =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Customer Name: ");

                    String name =
                            sc.nextLine();

                    hotel.bookRoom(
                            roomNo,
                            name);

                    break;

                case 4:

                    System.out.print(
                            "Enter Room Number: ");

                    int cancelRoom =
                            sc.nextInt();

                    hotel.cancelBooking(
                            cancelRoom);

                    break;

                case 5:

                    FileManager.displayBookings();
                    break;

                case 6:

                    System.out.println(
                            "Thank You!");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
} 