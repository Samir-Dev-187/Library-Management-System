# Library Management System (File-Based)

## Project Overview

The Library Management System is a simple Java-based application developed using Object-Oriented Programming (OOP) concepts and File Handling. The system helps manage library books efficiently by allowing users to add, view, search, delete, issue, and return books.

All book records are stored in a text file (`books.txt`), making the project lightweight and easy to understand without using any database.

## Objectives

* To manage library books efficiently.
* To implement OOP concepts in a real-world application.
* To perform file handling operations in Java.
* To automate book issuing and returning processes.

## Features

* Add New Book
* View All Books
* Search Book by ID or Title
* Delete Book
* Issue Book
* Return Book
* Store and Update Data in File

## OOP Concepts Used

### Encapsulation

Book and User details are stored using class attributes and accessed through methods.

### Inheritance

The Student class inherits properties from the User class.

### Polymorphism

Methods can be extended or overridden to provide different behaviors.

### Abstraction

Classes and methods hide implementation details from the user.

## Class Structure

### Book Class

Attributes:

* Book ID
* Title
* Author
* Issued Status

Methods:

* Display Book Information

### User Class

Attributes:

* User ID
* Name

### Student Class (Derived from User)

Methods:

* Issue Book
* Return Book

### Library Class

Methods:

* addBook()
* viewBooks()
* searchBook()
* deleteBook()
* issueBook()
* returnBook()

## File Handling

File Name: `books.txt`

Format:
BookID | Title | Author | Issued(0/1)

Operations:

* Write → Add Book
* Read → View/Search Book
* Update → Issue/Return Book
* Delete → Rewrite File

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* File Handling
* VS Code

## How to Run

1. Open the project in VS Code.
2. Compile the Java file.
3. Run the program.
4. Select options from the menu.
5. Data will be stored automatically in `books.txt`.

## Expected Output

The application provides a menu-driven interface where users can perform library operations such as adding books, searching records, issuing books, returning books, and managing data stored in a text file.

## Conclusion

This project demonstrates the practical implementation of Java OOP concepts and File Handling techniques through a simple Library Management System. It is suitable for academic learning and understanding real-world software development fundamentals.
