# Library Management System (File-Based)

## Project Overview

The Library Management System is a Java-based application developed using Object-Oriented Programming (OOP) concepts and File Handling. The system allows users to manage library records efficiently by adding, viewing, searching, deleting, issuing, and returning books.

Unlike a basic library system, this project supports multiple copies of the same book using a quantity-based inventory system. All records are stored in a text file (`books.txt`), eliminating the need for a database.

---

## Objectives

* Manage library books efficiently.
* Implement core OOP concepts in Java.
* Perform file handling operations using text files.
* Track available copies of books.
* Automate book issuing and returning processes.

---

## Features

### Book Management

* Add New Book
* View All Books in Table Format
* Search Book by ID or Title
* Delete Book

### Inventory Management

* Maintain Quantity of Each Book
* Prevent Duplicate Book Records
* Increase Quantity for Existing Books

### Library Operations

* Issue Book to Student
* Return Book from Student
* Automatic Availability Tracking

### Data Storage

* Store Data in `books.txt`
* Read and Update Records Automatically
* Persistent Storage Without Database

---

## Project Structure

```text
LibraryProject
│
├── model
│   ├── Book.java
│   ├── User.java
│   └── Student.java
│
├── service
│   └── Library.java
│
├── app
│   └── LibraryManagement.java
│
└── books.txt
```

---

## OOP Concepts Used

### Encapsulation

Book attributes such as Book ID, Title, Author, Issued Status, and Quantity are stored as private data members and accessed through getter and setter methods.

### Inheritance

The `Student` class inherits from the abstract `User` class.

### Abstraction

The `User` class is declared as an abstract class and defines abstract methods that must be implemented by subclasses.

### Polymorphism

The methods `issueBook()` and `returnBook()` are overridden in the `Student` class.

---

## Class Description

### Book Class

Attributes:

* Book ID
* Title
* Author
* Issued Status
* Quantity

Methods:

* Getter Methods
* Setter Methods
* displayBook()

---

### User Class

Attributes:

* User ID
* Name

Methods:

* issueBook()
* returnBook()

---

### Student Class

Derived from:

* User

Methods:

* issueBook()
* returnBook()

---

### Library Class

Main functions:

* loadBooks()
* saveBooks()
* addBook()
* viewBooks()
* searchBook()
* deleteBook()
* issueBook()
* returnBook()
* bookExists()
* increaseQuantity()

---

### LibraryManagement Class

Responsibilities:

* Display Menu
* Accept User Input
* Call Library Operations
* Control Program Flow

This is the main class containing the `main()` method and serves as the entry point of the application.

---

## Book Quantity Management

Each book record contains a quantity value.

### Example

If a book already exists:

Book ID: B101

When the user tries to add the same Book ID again, the system asks whether additional copies should be added.

Instead of creating duplicate records, the quantity of the existing book is increased.

This allows multiple students to issue the same book if copies are available.

---

## File Handling

### File Name

`books.txt`

### Storage Format

```text
BookID|Title|Author|Issued(0/1)|Quantity
```

Example:

```text
B101|Java Programming|Herbert Schildt|0|5
B102|Database Management System|Korth|1|2
```

### Operations Performed

* Read Records from File
* Write Records to File
* Update Records During Issue/Return
* Rewrite File After Deletion
* Maintain Quantity of Books

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* File Handling
* VS Code
* Java Collections Framework (ArrayList)

---

## How to Run

1. Open the project in VS Code.
2. Ensure all package folders are correctly created.
3. Place `books.txt` in the project root directory.
4. Compile the project.
5. Run `LibraryManagement.java`.
6. Select operations from the menu.

---

## Sample Menu

```text
===== LIBRARY MANAGEMENT =====

1. Add Book
2. View Books
3. Search Book
4. Delete Book
5. Issue Book
6. Return Book
7. Exit
```

---

## Expected Output

The application provides a menu-driven interface that allows users to:

* Manage book records
* Track available quantities
* Search books quickly
* Issue and return books
* Store records permanently in a file

All data updates are reflected automatically in `books.txt`.

---

## Conclusion

This project demonstrates the practical implementation of Java Object-Oriented Programming concepts and File Handling techniques through a Library Management System. The quantity-based inventory feature makes the system more realistic by supporting multiple copies of the same book while maintaining unique Book IDs. The project is suitable for academic learning and understanding real-world software development fundamentals.
