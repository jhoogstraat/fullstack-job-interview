INSERT INTO bookings (booking_code, passenger_name, origin, destination, status, created_at)
VALUES
    ('LH1234', 'Max Mustermann', 'FRA', 'JFK', 'CONFIRMED', NOW()),
    ('UA5678', 'Erika Mustermann', 'MUC', 'ORD', 'CHECKED_IN', NOW());
