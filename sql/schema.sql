-- Table creation scripts
-- Create Database
CREATE DATABASE IF NOT EXISTS banking_db;
USE banking_db;

-- CUSTOMER TABLE
CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE
);

-- ACCOUNT TABLE
CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    customer_id INT NOT NULL,
    account_type VARCHAR(20),
    balance DECIMAL(12,2) CHECK (balance >= 0),
    FOREIGN KEY (customer_id)
        REFERENCES customers(customer_id)
        ON DELETE CASCADE
);

-- TRANSACTION TABLE
CREATE TABLE transactions (
    txn_id INT PRIMARY KEY,
    account_id INT NOT NULL,
    amount DECIMAL(12,2),
    txn_type VARCHAR(20),
    txn_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id)
        REFERENCES accounts(account_id)
        ON DELETE CASCADE
);

-- TRANSFER TABLE
CREATE TABLE transfers (
    transfer_id INT PRIMARY KEY,
    from_account INT,
    to_account INT,
    amount DECIMAL(12,2),
    transfer_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (from_account)
        REFERENCES accounts(account_id),
    FOREIGN KEY (to_account)
        REFERENCES accounts(account_id)
);
