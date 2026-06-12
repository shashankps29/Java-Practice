import java.util.ArrayList;
import java.util.List;

public class Seat {

    private List<Boolean> seats;

    public Seat(int totalSeats) {
        seats = new ArrayList<>();

        for (int i = 0; i < totalSeats; i++) {
            seats.add(false);
        }
    }
    public void display() {
        for (int i = 0; i < seats.size(); i++) {
            System.out.println(seats.get(i) ? "Booked" : "Available");
        }
        System.out.println();
    }

    public boolean isBooked(int i, int j) {

        for (int f = i; f <= j; f++) {
            if (seats.get(f)) {
                return true;
            }
        }
        return false;
    }

    public void bookSeats(int i) {

        boolean check1 = false;
            if (seats.get(i)) {
                System.out.println("Seat " + i + " is already booked");
                check1 = true;
            }

        if(check1) {
            System.out.println("Please select different seats.");
            return;
        }
        else
        {
            seats.set(i, true);
        }

        System.out.println("Seat booked successfully!");
    }

    public void bookSeats(int i, int j) {

        boolean check = false;

        for (int f = i; f <= j; f++) {
            if (seats.get(f)) {
                System.out.println("Seat " + f + " is already booked");
                check = true;
            }
        }

        if (check) {
            System.out.println("Please select different seats.");
            return;
        }

        for (int f = i; f <= j; f++) {
            seats.set(f, true);
        }

        System.out.println("Seat booked successfully!");
    }


}