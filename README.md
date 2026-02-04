# Banking Management System (DBMS Project)

## 📌 Overview
This is a console-based banking management system built using **Java (JDBC)** and **MySQL**.  
The project focuses on implementing **core DBMS concepts** such as transactions, triggers, indexing, and concurrency control using a real-world banking use case.

---

## ✨ Features
- Add customers and create accounts
- Deposit, withdraw, and transfer money
- Automatic transaction history tracking
- Prevents negative balance using database triggers
- Safe concurrent transactions using row-level locking
- View transactions and transfer history (date range)
- View all customers and accounts

---

## 🧠 DBMS Concepts Used
- Normalization (up to BCNF)
- ACID properties (commit & rollback)
- Triggers for data consistency
- Lock-based concurrency control (`SELECT FOR UPDATE`)
- Composite indexing for performance
- Range queries using B+ Tree indexes

---

## 🛠 Tools & Technologies
- Java
- MySQL
- JDBC
- VS Code 
- MySQL Workbench
- Git & GitHub

---

## ▶️ How to Run
1. Run SQL files from `sql/` folder in MySQL:
   - `schema.sql`
   - `triggers.sql`
   - `indexes.sql`
   - `sample_data.sql`

2. Update DB credentials in `DBConnection.java`

3. Run: `Java Main File`
