
import java.util.Scanner;

// Custom Exception
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[6];

    void reserveSeat(int seatNo)
            throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException(
                "Seat is already booked!");
        }

        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved successfully!");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter seat number (1-5): ");
            int seat = sc.nextInt();

            r.reserveSeat(seat);
        }

        catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
        }

        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}
