-- Sample insert statements
USE banking_db;

-- INSERT CUSTOMERS
INSERT INTO customers (customer_id, name, phone) VALUES
(1, 'Arjun Kumar', '9876543210'),
(2, 'Ravi Sharma', '9876501234'),
(3, 'Neha Verma', '9123456789');

-- INSERT ACCOUNTS
INSERT INTO accounts (account_id, customer_id, account_type, balance) VALUES
(101, 1, 'SAVINGS', 50000.00),
(102, 1, 'CURRENT', 120000.00),
(201, 2, 'SAVINGS', 30000.00),
(301, 3, 'SAVINGS', 70000.00);

-- INSERT TRANSACTIONS (DEPOSIT / WITHDRAW)
INSERT INTO transactions (txn_id, account_id, amount, txn_type, txn_date) VALUES
(1001, 101, 10000.00, 'DEPOSIT', '2024-01-05'),
(1002, 101, 5000.00, 'WITHDRAW', '2024-01-10'),
(1003, 201, 15000.00, 'DEPOSIT', '2024-01-12'),
(1004, 301, 20000.00, 'DEPOSIT', '2024-01-15');

-- INSERT TRANSFER RECORD
INSERT INTO transfers (transfer_id, from_account, to_account, amount, transfer_date) VALUES
(5001, 101, 201, 8000.00, '2024-01-20');
