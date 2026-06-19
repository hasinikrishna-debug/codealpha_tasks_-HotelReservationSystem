public class Booking {

    private int bookingId;
    private String customerName;
    private int roomNumber;
    private String category;
    private double amount;

    public Booking(int bookingId,
                   String customerName,
                   int roomNumber,
                   String category,
                   double amount) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amount = amount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    @Override
    public String toString() {

        return bookingId + "," +
               customerName + "," +
               roomNumber + "," +
               category + "," +
               amount;
    }

    public void displayBooking() {

        System.out.println("\nBooking ID : " + bookingId);
        System.out.println("Customer   : " + customerName);
        System.out.println("Room No    : " + roomNumber);
        System.out.println("Category   : " + category);
        System.out.println("Amount     : Rs." + amount);
    }
} 