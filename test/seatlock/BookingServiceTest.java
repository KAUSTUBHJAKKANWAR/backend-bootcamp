package seatlock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookingServiceTest {
    private BookingService service;

    @BeforeEach
    void setUp() {
        service = new BookingService(List.of("A1", "A2", "A3", "A4", "A5"));
    }

    @Test
    void bookSeat_availableSeat_reducesAvailableCount() {
        service.bookSeat("A1", "Alice");
        List<Seat> available = service.getAvailableSeats();
        assertEquals(4, available.size());
    }

    @Test
    void bookSeat_alreadyBooked_throwsSeatAlreadyBookedException() {
        service.bookSeat("A1", "Alice");

        assertThrows(SeatAlreadyBookedException.class, () -> {
            service.bookSeat("A1", "Bob");
        });
    }

    @Test
    void bookSeat_nonExistentSeat_throwsSeatNotFoundException() {
        assertThrows(SeatNotFoundException.class, () -> {
            service.bookSeat("Z99", "Ali");
        });
    }

    @Test
    void bookSeat_blankUser_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.bookSeat("A2", " ");
        });
    }

    @Test
    void cancelBooking_bookedSeat_makesSeatAvailableAgain() {
        service.bookSeat("A1", "Alice");
        service.cancelBooking("A1");
        List<Seat> available = service.getAvailableSeats();
        assertEquals(5, available.size());
    }

    @Test
    void constructor_emptySeatList_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new BookingService(List.of());
        });
    }
}