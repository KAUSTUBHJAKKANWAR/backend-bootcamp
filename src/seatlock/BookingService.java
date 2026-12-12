package seatlock;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingService {
    private final Map<String, Seat> seats = new HashMap<>();

    public BookingService(List<String> seatIds) {
        if (seatIds == null || seatIds.isEmpty()) {
            throw new IllegalArgumentException("Seat ID list cannot be null or empty");
        }
        for (String seatId : seatIds) {
            seats.put(seatId, new Seat(seatId));
        }
    }

    public void bookSeat(String seatId, String user)  {
        Seat seat = getSeatOrThrow(seatId);
        if (user == null || user.isBlank()) {
            throw new IllegalArgumentException("User cannot be empty");
        }
        seat.book(user);
    }

    public void cancelBooking(String seatId) {
        Seat seat = getSeatOrThrow(seatId);
        seat.cancel();
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> available = new ArrayList<>();
        for (Seat seat : seats.values()) {
            if (!seat.isBooked()) {
                available.add(seat);
            }
        }
        return available;
    }

    // Single lookup helper to avoid duplicating null checks across methods
    private Seat getSeatOrThrow(String seatId) {
        Seat seat = seats.get(seatId);
        if (seat == null) {
            throw new SeatNotFoundException("Seat not found: " + seatId);
        }
        return seat;
    }
}