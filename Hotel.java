import java.util.*;

public class Hotel {

    private ArrayList<Room> rooms =
            new ArrayList<>();

    private int bookingCounter = 1001;

    public Hotel() {

        rooms.add(new Room(101,
                "Standard", 2000, true));

        rooms.add(new Room(102,
                "Standard", 2000, true));

        rooms.add(new Room(201,
                "Deluxe", 3500, true));

        rooms.add(new Room(202,
                "Deluxe", 3500, true));

        rooms.add(new Room(301,
                "Suite", 5000, true));

        rooms.add(new Room(302,
                "Suite", 5000, true));
    }

    public void displayRooms() {

        System.out.println("\n===== ALL ROOMS =====");

        for (Room room : rooms) {

            room.displayRoom();
        }
    }

    public void searchByCategory(
            String category) {

        boolean found = false;

        System.out.println(
                "\nAvailable " + category + " Rooms");

        for (Room room : rooms) {

            if (room.getCategory()
                    .equalsIgnoreCase(category)
                    && room.isAvailable()) {

                room.displayRoom();
                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No rooms available.");
        }
    }

    public void bookRoom(
            int roomNumber,
            String customerName) {

        for (Room room : rooms) {

            if (room.getRoomNumber()
                    == roomNumber &&
                    room.isAvailable()) {

                System.out.println(
                        "\nProcessing Payment...");

                System.out.println(
                        "Payment Successful!");

                room.setAvailable(false);

                Booking booking =
                        new Booking(
                                bookingCounter++,
                                customerName,
                                room.getRoomNumber(),
                                room.getCategory(),
                                room.getPrice());

                FileManager.saveBooking(
                        booking);

                booking.displayBooking();

                return;
            }
        }

        System.out.println(
                "Room unavailable.");
    }

    public void cancelBooking(
            int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber()
                    == roomNumber) {

                room.setAvailable(true);

                System.out.println(
                        "Reservation Cancelled.");

                return;
            }
        }

        System.out.println(
                "Room not found.");
    }
} 