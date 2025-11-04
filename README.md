# Role Based Employee Management System (RBEMS) - JDBC

A simple role-based employee management system built using **Core Java, JDBC & MySQL**.  
This project demonstrates role-based authentication and CRUD operations based on user privilege levels (HR / Manager / Team Lead).

---

## 🧾 Features

| Role | Permissions |
|------|-------------|
| HR | Show Employee Data, Add Employee, Remove Employee, Update Employee |
| Manager | Show Employee Data, Add Employee, Remove Employee |
| TL (Team Lead) | Show Employee Data, Remove Employee |

---

## 🛠 Tech Stack Used

- Java (Core)
- JDBC (MySQL Connector)
- MySQL Database
- Eclipse IDE

---

## 📂 Database Structure

**Database Name:** `Company`

### Table: `user`
| Column | Type |
|--------|------|
| U_id | VARCHAR |
| pass | VARCHAR |
| role | VARCHAR |

### Table: `employee`
| Column | Type |
|--------|------|
| E_id | INT (PRIMARY KEY AUTO_INCREMENT) |
| E_name | VARCHAR |
| Salary | INT |
| role | VARCHAR |
| Experience_in_Years | INT |

---

## 🗄 SQL Setup

```sql
CREATE DATABASE Company;
USE Company;

CREATE TABLE user(
  U_id VARCHAR(30) PRIMARY KEY,
  pass VARCHAR(30),
  role VARCHAR(20)
);

CREATE TABLE employee(
  E_id INT PRIMARY KEY AUTO_INCREMENT,
  E_name VARCHAR(30),
  Salary INT,
  role VARCHAR(20),
  Experience_in_Years INT
);
```

# ▶️ How to Run

## Import project into Eclipse

## Add MySQL Connector JAR to Referenced Libraries

Update DB credentials inside Index.java:

```
String url="jdbc:mysql://localhost:3306/Company";
String user = "root";
String pass = "your_password";
```


Run Index.java

Choose Login / Register and perform actions based on assigned role

### 🚀 Future Enhancements

GUI Based Version (JavaFX / Swing)

Multi-user Session Logging

Export reports to Excel / PDF

Password Encryption (Hashing)

## 📌 Purpose of this Project

This project is useful for internships & Java backend interviews to demonstrate role based authentication + CRUD database interaction skills using JDBC.
