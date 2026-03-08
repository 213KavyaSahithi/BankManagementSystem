# BankManagementSystem

## Table of Contents
1. [Project Overview](#project-overview)  
2. [Features](#features)  
3. [Technologies Used](#technologies-used)  
4. [Installation & Setup](#installation--setup)  
5. [Usage](#usage)  
6. [Project Structure](#project-structure)  
7. [Database Schema](#database-schema)

---

## Project Overview
The **Bank Management System** is a console-based Java application that simulates basic banking operations. Users can **register, login, create accounts, debit/credit funds, transfer money, and check balances** securely using a **MySQL** database for persistent storage.  

The project demonstrates practical usage of **JDBC**, **PreparedStatement**, **transactions**, and **object-oriented programming concepts** in Java.  

---

## Features
- **User Registration & Login**  
  - Secure registration with email and password  
  - Login validation with email  

- **Account Management**  
  - Create a new bank account with unique account number  
  - Check if account already exists  

- **Transactions**  
  - Debit and credit funds with PIN verification  
  - Transfer money to other accounts with PIN verification  
  - Balance inquiry with security PIN  

- **Database Integration**  
  - MySQL database for storing users and account details  
  - Uses JDBC and prepared statements for secure SQL execution  
  - Transaction management with commit/rollback  

- **Console-based UI**  
  - Simple menu-driven interface for easy interaction  

---

## Technologies Used
- **Java** – Core language for application logic  
- **JDBC** – Database connectivity  
- **MySQL** – Database for storing user and account data  
- **Scanner** – For user input  
- **PreparedStatement** – Secure SQL execution with parameters  

---

## Installation & Setup
1. **Install MySQL** and create a database named `bank_db`.  
2. **Create tables** for users and accounts:

```sql
CREATE TABLE user_credentials (
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) PRIMARY KEY,
    password VARCHAR(235) NOT NULL
);

CREATE TABLE account_details (
    acc_num BIGINT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    balance DECIMAL(10,2) NOT NULL,
    pin CHAR(4) NOT NULL
);
```

3. **Clone the repository**

```bash
git clone https://github.com/213KavyaSahithi/BankManagementSystem.git
```

4. **Update Database Credentials**
Open BankApp.java and update the database connection details:

```Java
String userName = "<YOUR USERNAME>";
String password = "<YOUR PASSWORD>";
```

6. **Compile and Run the Application**
Navigate to the project folder and compile all Java files:

```bash
javac BankManagementSystem/*.java
```

Run the main program

```bash
java BankManagementSystem.BankApp
```

---

## Usage
When you run the program, the menu will display:

1. **Register** a new user by providing your full name, email, and password.  
2. **Login** using your email. After login, you can perform the following banking operations:
   **a) User already has an account:**  
   After login, you can perform the following banking operations:  
   - **Debit** – Withdraw money from your account  
   - **Credit** – Deposit money into your account  
   - **Transfer Money** – Send money to another account  
   - **Check Balance** – View your current balance  
   - **Logout** – Return to the main menu  

   **b) User does not have an account:**  
   After login, you will see the option to **create a new account**. Steps:  
   - Enter your full name  
   - Set an initial balance  
   - Set a security PIN  
   - After the account is created, you can use all banking operations as above 
3. **Logout** to return to the main menu.  
4. **Exit** to close the application.  

---

## Project Structure

```bash
BankManagementSystem/
│
├── BankApp.java # Main application entry point
├── User.java # User registration and validation
├── Account.java # Account creation and retrieval
├── AccountManager.java # Transaction operations (debit, credit, transfer, balance)
├── README.md # Project documentation
```

**Description of each file:**

- **BankApp.java** – Contains the main method and handles the application’s menu-driven interface.  
- **User.java** – Manages user registration, login, and validation.  
- **Account.java** – Handles account creation, retrieval, and checking if an account exists.  
- **AccountManager.java** – Performs transactions: debit, credit, transfer money, and check balance.  
- **README.md** – Documentation for project setup, usage, and structure.  

---

## Database Schema

### user_credentials
| Column      | Type                  |
|------------|----------------------|
| full_name  | VARCHAR               |
| email      | VARCHAR, PK     |
| password   | VARCHAR               |

### account_details
| Column     | Type       |
|-----------|------------|
| acc_num    | BIGINT, PK |
| full_name  | VARCHAR    |
| email      | VARCHAR    |
| balance    | DOUBLE     |
| pin        | VARCHAR    |
