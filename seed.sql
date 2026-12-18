-- QUERIES FOR Verification & "Break-It-First" Checklist
-- 1. Valid user (gets id = 1)
INSERT INTO users (full_name, email)
VALUES ('Koustubh', 'koustubh@example.com');
-- 2. Valid venue (gets id = 1)
INSERT INTO venues (name, city, capacity)
VALUES ('VCA Stadium', 'Nagpur', 45000);
-- 3. Valid event (gets id = 1, references venue_id = 1)
INSERT INTO events (venue_id, title, event_time)
VALUES (1, 'Coldplay Live', '2026-12-25 19:00:00+05:30');
-- 4. Two valid seats: A1 (id = 1) and A2 (id = 2) for event_id = 1
INSERT INTO seats (event_id, seat_code, price)
VALUES (1, 'A1', 1500.00),
(1, 'A2', 1500.00);
-- 5. Valid booking (references user_id = 1 and seat_id = 1)
INSERT INTO bookings (user_id, seat_id, amount_paid)
VALUES (1, 1, 1500.00);
