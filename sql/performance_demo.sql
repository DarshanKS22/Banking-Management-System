EXPLAIN
SELECT *
FROM transactions
WHERE account_id = 101
AND txn_date BETWEEN '2024-01-01' AND '2024-01-31';
