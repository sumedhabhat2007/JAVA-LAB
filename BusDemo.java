
class BusReservation {
    int seats = 1;

    // Without synchronization
    void bookSeat(String name) {
        if (seats > 0) {
            System.out.println(name + " is booking a seat");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " booked successfully");
        } else {
            System.out.println(name + " failed to book");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String name) {
        if (seats > 0) {
            System.out.println(name + " is booking a seat");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " booked successfully");
        } else {
            System.out.println(name + " failed to book");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        super(name);
        this.bus = bus;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            bus.bookSeatSync(getName());
        else
            bus.bookSeat(getName());
    }
}

public class BusDemo {
    public static void main(String[] args) throws InterruptedException {

        BusReservation bus = new BusReservation();

        System.out.println("Without Synchronization:");

        Customer c1 = new Customer(bus, "Customer 1", false);
        Customer c2 = new Customer(bus, "Customer 2", false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        bus.seats = 1;

        System.out.println("\nWith Synchronization:");

        Customer c3 = new Customer(bus, "Customer 3", true);
        Customer c4 = new Customer(bus, "Customer 4", true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();
    }
}
