-- Index creation scripts
CREATE INDEX idx_account_date
ON transactions(account_id, txn_date);
