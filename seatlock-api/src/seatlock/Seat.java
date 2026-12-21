//Seat.java
package seatlock;

public class Seat {
    private final String seatId;
    private boolean booked;
    private String bookedBy;

    //Consctructor
    public Seat(String seatId) {
        // guarantees that every new seat available for booking
        this.seatId = seatId;
        this.booked = false; //default value of boolean
        this.bookedBy = null; // default value of reference variable
    }

    public synchronized  void  book(String user) {
        if (this.booked) {
            throw new SeatAlreadyBookedException("Seat " + seatId + " is already booked!");
        }
        this.booked = true;
        this.bookedBy = user;
    }

    public void cancel() {
        this.booked = false;
        this.bookedBy = null;
    }

    //Getter Method for seatId
    public String getSeatId() {
        return seatId;
    }

    //Getter Method for isBooked
    public boolean isBooked() {
        return booked;
    }

    //Getter Method for bookedBy
    public String getBookedBy() {
        return bookedBy;
    }

    @Override
    public String toString() {
        return "Seat{id='" + seatId + "', booked=" + booked + "}";
    }

}
