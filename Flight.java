public class Flight {

    private final int MAX_SEATS;
    private String flightNumber;
    private Passenger[] seats;

    public Flight(String flightNumber, int maxSeats) {
        this.flightNumber = flightNumber;
        this.MAX_SEATS = maxSeats;
        this.seats = new Passenger[MAX_SEATS];
        System.out.println("Flight " + flightNumber + " created with " + MAX_SEATS + " seats.");
    }

    public boolean bookSeat(Passenger p) {
        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] != null && seats[i].getId().equals(p.getId())) {
                System.out.println("Booking failed! Passenger " + p.getName()
                        + " is already booked (Seat " + (i + 1) + ").");
                return false;
            }
        }

        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] == null) {
                seats[i] = p;
                System.out.println("Passenger " + p.getName() + " booked successfully at Seat " + (i + 1) + ".");
                return true;
            }
        }

        System.out.println("Flight Full! Booking failed for Passenger: " + p.getName());
        return false;
    }

    public void displaySeatStatus() {
        System.out.println("\n--- Seat Status for Flight " + flightNumber + " ---");
        for (int i = 0; i < MAX_SEATS; i++) {
            if (seats[i] != null) {
                System.out.println("Seat " + (i + 1) + ": " + seats[i]);
            } else {
                System.out.println("Seat " + (i + 1) + ": Empty");
            }
        }
        System.out.println("--------------------------------------");
    }

    public int getBookedCount() {
        int count = 0;
        for (Passenger seat : seats) {
            if (seat != null) count++;
        }
        return count;
    }

    public int getAvailableSeats() {
        return MAX_SEATS - getBookedCount();
    }

    public String getFlightNumber() {
        return flightNumber;
    }
}