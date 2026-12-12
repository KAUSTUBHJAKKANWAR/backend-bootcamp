package seatlock;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        BookingService service = new BookingService(List.of("A1", "A2", "A3", "A5"));
        //for Successful booking
        service.bookSeat("A1", "Alice");
        System.out.println("Booked A1 for Alice");
        // for already booked seat
        try {
            service.bookSeat("A1", "Bob");
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Error : " + e.getMessage());
        }
        // Cancel And Verify Availabilityl
        service.cancelBooking("A1");
        System.out.println("Cancel A1.\n Available Seats: ");
        for (Seat avlSeats : service.getAvailableSeats()) {
            System.out.println(" " + avlSeats);
        }

    }
}

