import paymentimpl.Payment;
import paymentimpl.UpiPayment;

import java.time.LocalDateTime;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User user = new User();
        Movie movie = new Movie();
        Booking booking = new Booking();
        Seat seat = new Seat(50);
        Payment payment = new UpiPayment();

        user.setId(12L);
        user.setName("user");
        movie.setMovieid(2L);
        movie.setMovieName("Dhoom");
        movie.setMoviePrice(500L);
        movie.setMovieStartTime(LocalDateTime.now());
        booking.setBookingid(1L);
        booking.setUser(user);
        booking.setMovie(movie);

        System.out.println("User: " + user.getName());
        System.out.println("Movie: " + movie.getMovieName());
        System.out.println("Price: " + movie.getMoviePrice());

        seat.display();
        seat.bookSeats(0,5);
        seat.display();
        payment = new UpiPayment();
        System.out.println(payment.pay(500L));

        user.setId(13L);
        user.setName("AMAN");
        movie.setMovieid(2L);
        movie.setMovieName("Dhoom");
        movie.setMoviePrice(500L);
        booking.setBookingid(2L);
        booking.setBookingid(2L);
        booking.setUser(user);
        booking.setMovie(movie);



//        String paymentStatus = payment.pay(movie.getMoviePrice());
//        booking.setPaymentStatus(paymentStatus);
        System.out.println("User: " + user.getName());
        System.out.println("Movie: " + movie.getMovieName());
        System.out.println("Price: " + movie.getMoviePrice());

        seat.display();
        seat.bookSeats(9);
        seat.display();
        payment = new UpiPayment();
        System.out.println(payment.pay(500L));

        BookingHistory history = new BookingHistory();
        Booking booking1 = new Booking();
        booking1.setBookingid(1L);
        booking1.setUser(user);
        booking1.setMovie(movie);
        booking1.setPaymentStatus("Paid via UPI");
        history.addBooking(booking1);

        Booking booking2 = new Booking();
        booking2.setBookingid(2L);
        booking2.setUser(user);
        booking2.setMovie(movie);
        booking2.setPaymentStatus("Paid via UPI");
        history.addBooking(booking2);

//        history.displayBookings();





//        System.out.println(history.toString());
    }
    }
