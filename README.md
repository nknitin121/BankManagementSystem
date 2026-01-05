# 🏦 Bank Management System

## Project Summary
**Bank Management System** is a **Java-based application** developed over **6 weeks** that simulates core banking operations using a **MySQL database**.  
The project follows **Object-Oriented Programming (OOP) principles** to ensure a modular, scalable, and maintainable codebase while efficiently managing customer accounts and transactions through a centralized database-driven system.

---

## Project Objective
The main objective of this project is to understand and implement real-world banking workflows such as account creation, deposits, withdrawals, balance inquiry, and transaction tracking using Java and MySQL.

---

## Features
- Create new bank accounts
- View customer and account details
- Deposit money into accounts
- Withdraw money from accounts
- Check account balance
- Store and retrieve transaction history
- Secure database operations using JDBC

---

##  Technologies Used
- **Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC (MySQL Connector/J)
- **IDE:** IntelliJ IDEA
- **Concepts:**
    - Object-Oriented Programming (OOP)
    - Exception Handling
    - CRUD Operations
    - Database Integration

---

##  Project Structure
Bank-Management-System
│
├── src/
│ ├── model/ # Entity classes (Account, Customer)
│ ├── dao/ # Database access logic
│ ├── service/ # Business logic
│ └── main/ # Application entry point
│
├── lib/ # MySQL Connector/J
├── README.md
└── database.sql # Database schema


---

## OOP Concepts Implemented
- **Encapsulation:** Data hiding using private variables and public getters/setters
- **Abstraction:** Separation of business logic and database access
- **Inheritance:** Code reusability across related classes
- **Polymorphism:** Method overriding where required

---

## Database Details
- MySQL database used for persistent storage
- Tables include:
    - Customers
    - Accounts
    - Transactions

Prepared Statements are used to prevent SQL injection and improve performance.

---

## How to Run the Project
1. Clone the repository:
```bash
git clone https://github.com/nknitin121/Bank_Management_System.git
