import java.io.*;

public class FileManager {

    public static void saveBooking(Booking booking) {

        try {

            FileWriter writer =
                    new FileWriter("bookings.txt", true);

            writer.write(booking.toString() + "\n");

            writer.close();

        } catch (Exception e) {

            System.out.println("Error saving booking.");
        }
    }

    public static void displayBookings() {

        try {

            BufferedReader reader =
                    new BufferedReader(
                    new FileReader("bookings.txt"));

            String line;

            System.out.println("\n===== BOOKING DETAILS =====");

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                System.out.println(
                        "Booking ID: " + data[0] +
                        " | Customer: " + data[1] +
                        " | Room: " + data[2] +
                        " | Category: " + data[3] +
                        " | Amount: Rs." + data[4]);
            }

            reader.close();

        } catch (Exception e) {

            System.out.println("No bookings found.");
        }
    }
} 