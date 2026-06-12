import java.util.ArrayList;
import java.util.List;

public class BookingHistory {

    private List<Booking> bookings = new ArrayList<>();

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }

//    public void displayBookings() {
//        for (Booking b : bookings) {
//            System.out.println("Booking ID: " + b.getBookingid());
//            System.out.println("User: " + b.getUser().getName());
//            System.out.println("Movie: " + b.getMovie().getMovieName());
//            System.out.println("Payment: " + b.getPaymentStatus());
//        }
//    }

    @Override
    public String toString() {
        if (bookings.isEmpty()) {
            return "No bookings found.";
        }

        StringBuilder sb = new StringBuilder();

        for (Booking b : bookings) {
            sb.append("Booking ID: ").append(b.getBookingid()).append("\n");
            sb.append("User: ").append(b.getUser().getName()).append("\n");
            sb.append("Movie: ").append(b.getMovie().getMovieName()).append("\n");
            sb.append("Payment: ").append(b.getPaymentStatus()).append("\n");
        }

        return sb.toString();
    }
}