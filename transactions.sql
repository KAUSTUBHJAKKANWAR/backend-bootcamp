SELECT id, seat_code, price, status FROM seats WHERE status = 'AVAILABLE' LIMIT 5;

-- Atomic Seat Booking

BEGIN;

SELECT id, status FROM seats
WHERE id = 1504 FOR UPDATE;

UPDATE seats
SET status = 'BOOKED'
WHERE id = 1504 AND status = 'AVAILABLE';

INSERT INTO bookings (user_id, seat_id, amount_paid, status) VALUES(1, 1504, 100,'CONFIRMED');

COMMIT;

-- Atomic Booking Cancellation

BEGIN;
SELECT id,status FROM seats
WHERE id = 1504 FOR UPDATE;

UPDATE bookings 
SET status = 'CANCELLED'
WHERE seat_id = 1504 AND status = 'CONFIRMED';

UPDATE seats
SET status = 'AVAILABLE'
WHERE id = 1504;

COMMIT;

-- Deadlock-Safe Multi-Seat Lock

SELECT id, status FROM seats WHERE id IN (504, 1504) ORDER BY id ASC FOR UPDATE;