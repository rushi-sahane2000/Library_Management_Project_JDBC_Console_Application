# Library Management System 📚

A simple **Java Console Application** built using **JDBC** that manages library operations such as adding books, updating records, issuing books, and returning books.

This project demonstrates **CRUD operations using Java and MySQL through JDBC**.

---

## 🚀 Features

- View all books in the library
- Insert new books
- Update book information
- Delete books from the library
- Issue books to students
- Return issued books
- Console-based interactive menu

---

## 🛠 Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL Database
- IntelliJ IDEA
- SQL

---

## 📂 Project Structure

```
JDBC-DEMO
│
├── src
│   └── demo
│       ├── LibraryManagementSystem.java
│       ├── Library_config.java
│       ├── Student.java
│       ├── Student_config.java
│       ├── Student_Data.java
│       └── Main.java
│
└── README.md
```

---

## 🗄 Database Setup

Create a database in MySQL:

```sql
CREATE DATABASE library_db;
```

Example table structure:

```sql
CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    book_name VARCHAR(100),
    author VARCHAR(100),
    quantity INT
);
```

---

## ⚙️ Prerequisites

Make sure you have installed:

- **Java JDK 8+**
- **MySQL Server**
- **MySQL JDBC Driver**
- **IntelliJ IDEA / Eclipse**

---

## 🔗 JDBC Configuration

Update your database credentials inside your configuration file:

```java
String url = "jdbc:mysql://localhost:3306/library_db";
String username = "root";
String password = "your_password";
```

---

## ▶️ How to Run the Project

1️⃣ Clone the repository

```bash
git clone https://github.com/your-username/library-management-system.git
```

2️⃣ Open the project in **IntelliJ IDEA**

3️⃣ Configure the **MySQL database connection**

4️⃣ Run the **Main.java** file

---

## 💻 Console Menu

```
Welcome To Library Management System

1. Show All Books
2. Insert New Book
3. Update Book Information
4. Remove Book From Library
5. Issue Book For Reading
6. Return The Issued Book
7. Exit
```

Users can select options from the menu to perform operations.

---

## 📷 Example Output

```
Welcome To Library Management System

1. Show All Books
2. Insert New Book
3. Update Book Information
4. Remove Book From Library
5. Issue Book For Reading
6. Return The Issue Book
7. Exit
Choose The Given Option:
```

---

## 👨‍💻 Author

**Rushikesh Sahane**  
BE Computer Science  
Sandip Institute of Technology & Research Center, Nashik

---

## 📚 Learning Purpose

This project was created to practice:

- JDBC database connectivity
- SQL operations in Java
- Console-based Java applications
- CRUD operations with MySQL
