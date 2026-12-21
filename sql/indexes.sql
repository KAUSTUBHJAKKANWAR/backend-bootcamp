-- 1  
CREATE INDEX idx_bookings_user_id ON bookings (user_id);

-- 2
CREATE INDEX idx_seats_available_event_price ON seats(event_id,price)
WHERE status = 'AVAILABLE';

-- 3
CREATE INDEX idx_bookings_seat_id ON bookings (seat_id);

-- 4
CREATE INDEX idx_bookings_one_confirmed_per_seat ON bookings(seat_id)
WHERE status = 'CANCELLED';