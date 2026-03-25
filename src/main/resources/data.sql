-- Insert Customers
INSERT INTO customers (name, email) VALUES
                                        ('John Carter', 'john.carter@example.com'),
                                        ('Emily Watson', 'emily.watson@example.com'),
                                        ('Michael Brown', 'michael.brown@example.com');

---------------------------------------------------------
-- John Carter Transactions (Customer ID = 1)
---------------------------------------------------------

-- January transactions
INSERT INTO transactions (customer_id, amount, transaction_date, reward_points)
VALUES
    (1, 120.00, '2026-01-10', 90),
    (1, 75.00,  '2026-01-20', 25);

-- February transactions
INSERT INTO transactions (customer_id, amount, transaction_date, reward_points)
VALUES
    (1, 200.00, '2026-02-05', 250),
    (1, 99.00,  '2026-02-18', 49);

-- March transactions
INSERT INTO transactions (customer_id, amount, transaction_date, reward_points)
VALUES
    (1, 130.00, '2026-03-05', 110),
    (1, 45.00,  '2026-03-12', 0);


---------------------------------------------------------
-- Emily Watson Transactions (Customer ID = 2)
---------------------------------------------------------

INSERT INTO transactions (customer_id, amount, transaction_date, reward_points)
VALUES
    -- January
    (2, 60.00, '2026-01-15', 10),
    (2, 110.00, '2026-01-25', 70),

    -- February
    (2, 55.00, '2026-02-11', 5),
    (2, 140.00, '2026-02-28', 130),

    -- March
    (2, 95.00, '2026-03-10', 45);


---------------------------------------------------------
-- Michael Brown Transactions (Customer ID = 3)
---------------------------------------------------------

INSERT INTO transactions (customer_id, amount, transaction_date, reward_points)
VALUES
    -- January
    (3, 40.00, '2026-01-05', 0),
    (3, 51.00, '2026-01-18', 1),

    -- February
    (3, 102.00, '2026-02-10', 54),

    -- March
    (3, 155.00, '2026-03-03', 160),
    (3, 85.00, '2026-03-22', 35);