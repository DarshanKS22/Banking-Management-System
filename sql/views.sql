CREATE VIEW vw_customer_account_summary AS
SELECT c.customer_id, c.name, a.account_id, a.account_type, a.balance
FROM customers c
JOIN accounts a ON c.customer_id = a.customer_id;

CREATE VIEW vw_monthly_transactions AS
SELECT account_id, txn_id, txn_type, amount, txn_date
FROM transactions;
