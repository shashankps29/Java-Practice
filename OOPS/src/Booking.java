public class Booking {

    private Long bookingid;
    private Movie movie;
    private User user;
    private String paymentStatus;

    public void setBookingid(Long bookingid) {
        this.bookingid = bookingid;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public Long getBookingid() {
        return bookingid;
    }

    public Movie getMovie() {
        return movie;
    }

    public User getUser() {
        return user;
    }
}