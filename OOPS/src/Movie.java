import java.time.LocalDateTime;

public class Movie {

    Long MoviePrice;
    Long movieId;
    LocalDateTime MovieStartTime;

    public void setMovieid(Long movieId) {
        this.movieId = movieId;
    }
    public Long getMovieid(){

        return movieId;
    }
    String movieName;

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getMovieName() {
        return movieName;
    }


    public void setMoviePrice(Long moviePrice) {
        MoviePrice = moviePrice;
    }

    public Long getMoviePrice() {
        return MoviePrice;
    }

    public void setMovieStartTime(LocalDateTime movieStartTime) {
        MovieStartTime = movieStartTime;
    }

    public LocalDateTime getMovieStartTime() {
        return MovieStartTime;
    }
}
