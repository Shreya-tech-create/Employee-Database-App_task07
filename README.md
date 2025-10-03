# Java Database CRUD App

A simple **Java CRUD application** that connects to **MySQL/PostgreSQL** using JDBC.

## 🚀 Features
- Connects to MySQL/PostgreSQL
- Add User
- View Users
- Update User
- Delete User

## 🛠️ Tools
- Java
- MySQL/PostgreSQL
- JDBC Driver
- VS Code

## 📂 Setup
1. Clone or download this project.
2. Install MySQL/PostgreSQL and create database:
   ```sql
   CREATE DATABASE testdb;


3. Create users table:
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,   -- use SERIAL PRIMARY KEY for PostgreSQL
    name VARCHAR(50),
    email VARCHAR(100)
);

4. Download JDBC driver:

> MySQL Connector

> PostgreSQL JDBC

5. Put .jar file in lib/ folder.

6. Update DB credentials in Main.java:

static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";
static final String USER = "root";
static final String PASS = "your_password";

▶️ Run
javac -cp ".;lib/*" src/Main.java -d out
java -cp ".;lib/*;out" Main

✅ Example Output
Connected to Database!

=== MENU ===
1. Add User
2. View Users
3. Update User
4. Delete User
5. Exit

## Author
shreya dubey
[shreyadubey08032gmail.com]
