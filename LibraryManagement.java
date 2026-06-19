import java.util.*;
import java.io.*;

// ─────────────────────────────────────────────
//  Book  –  represents one book in the library
// ─────────────────────────────────────────────
class Book {

    // Attributes (encapsulated with getters/setters)
    private String bookId;
    private String title;
    private String author;
    private boolean issued;   // false = available, true = issued

    // Constructor
    public Book(String bookId, String title, String author, boolean issued) {
        this.bookId = bookId;
        this.title  = title;
        this.author = author;
        this.issued = issued;
    }

    // Getters
    public String  getBookId() { return bookId; }
    public String  getTitle()  { return title;  }
    public String  getAuthor() { return author; }
    public boolean isIssued()  { return issued; }

    // Setter – only status changes at runtime
    public void setIssued(boolean issued) { this.issued = issued; }

    // Returns a file-ready line  →  ID|Title|Author|0or1
    public String toFileLine() {
        return bookId + "|" + title + "|" + author + "|" + (issued ? "1" : "0");
    }

    // Builds a Book object from one file line
    public static Book fromFileLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 4) return null;
        return new Book(parts[0].trim(), parts[1].trim(),
                        parts[2].trim(), parts[3].trim().equals("1"));
    }

    // Nice display format
    @Override
    public String toString() {
        String status = issued ? "Issued" : "Available";
        return String.format("  ID: %-6s | Title: %-25s | Author: %-20s | Status: %s",
                             bookId, title, author, status);
    }
}

// ─────────────────────────────────────────────
//  User  –  abstract base class (Abstraction)
// ─────────────────────────────────────────────
abstract class User {

    protected String userId;
    protected String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name   = name;
    }

    public String getUserId() { return userId; }
    public String getName()   { return name;   }

    // Abstract methods – subclasses must define them (Polymorphism)
    public abstract void issueBook(Library lib, String bookId);
    public abstract void returnBook(Library lib, String bookId);
}

// ─────────────────────────────────────────────
//  Student  –  extends User (Inheritance)
// ─────────────────────────────────────────────
class Student extends User {

    public Student(String userId, String name) {
        super(userId, name);
    }

    @Override
    public void issueBook(Library lib, String bookId) {
        lib.issueBook(bookId, name);
    }

    @Override
    public void returnBook(Library lib, String bookId) {
        lib.returnBook(bookId, name);
    }
}

// ─────────────────────────────────────────────
//  Library  –  core logic + file handling
// ─────────────────────────────────────────────
class Library {

    private static final String FILE = "books.txt";

    // ---------- helpers ----------

    // Read every line from file → list of Book objects
    private List<Book> loadBooks() {
        List<Book> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Book b = Book.fromFileLine(line);
                    if (b != null) list.add(b);
                }
            }
        } catch (IOException e) {
            System.out.println("  [Error] Could not read file: " + e.getMessage());
        }
        return list;
    }

    // Overwrite the file with the current list
    private void saveBooks(List<Book> books) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, false))) {
            for (Book b : books) {
                bw.write(b.toFileLine());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [Error] Could not save file: " + e.getMessage());
        }
    }

    // ---------- public operations ----------

    // 1. Add a new book
    public void addBook(String bookId, String title, String author) {
        List<Book> books = loadBooks();

        // Check duplicate ID
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(bookId)) {
                System.out.println("  [!] A book with ID '" + bookId + "' already exists.");
                return;
            }
        }

        books.add(new Book(bookId, title, author, false));
        saveBooks(books);
        System.out.println("  [✓] Book added successfully!");
    }

    // 2. Show all books
    public void viewBooks() {
        List<Book> books = loadBooks();
        if (books.isEmpty()) {
            System.out.println("  No books found in the library.");
            return;
        }
        System.out.println("  " + "-".repeat(78));
        for (Book b : books) System.out.println(b);
        System.out.println("  " + "-".repeat(78));
        System.out.println("  Total books: " + books.size());
    }

    // 3. Search by ID or title (case-insensitive)
    public void searchBook(String query) {
        List<Book> books = loadBooks();
        List<Book> found = new ArrayList<>();

        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(query) ||
                b.getTitle().toLowerCase().contains(query.toLowerCase())) {
                found.add(b);
            }
        }

        if (found.isEmpty()) {
            System.out.println("  No book found matching '" + query + "'.");
        } else {
            System.out.println("  Search results:");
            System.out.println("  " + "-".repeat(78));
            for (Book b : found) System.out.println(b);
            System.out.println("  " + "-".repeat(78));
        }
    }

    // 4. Delete a book by ID
    public void deleteBook(String bookId) {
        List<Book> books = loadBooks();
        boolean removed = books.removeIf(b -> b.getBookId().equalsIgnoreCase(bookId));

        if (removed) {
            saveBooks(books);
            System.out.println("  [✓] Book deleted successfully.");
        } else {
            System.out.println("  [!] Book ID '" + bookId + "' not found.");
        }
    }

    // 5. Issue a book
    public void issueBook(String bookId, String studentName) {
        List<Book> books = loadBooks();

        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(bookId)) {
                if (b.isIssued()) {
                    System.out.println("  [!] This book is already issued. Not available right now.");
                } else {
                    b.setIssued(true);
                    saveBooks(books);
                    System.out.println("  [✓] Book issued to " + studentName + " successfully.");
                }
                return;
            }
        }
        System.out.println("  [!] Book ID '" + bookId + "' not found.");
    }

    // 6. Return a book
    public void returnBook(String bookId, String studentName) {
        List<Book> books = loadBooks();

        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(bookId)) {
                if (!b.isIssued()) {
                    System.out.println("  [!] This book was not marked as issued.");
                } else {
                    b.setIssued(false);
                    saveBooks(books);
                    System.out.println("  [✓] Book returned by " + studentName + ". Thank you!");
                }
                return;
            }
        }
        System.out.println("  [!] Book ID '" + bookId + "' not found.");
    }
}

// ─────────────────────────────────────────────
//  Main class – menu + entry point
// ─────────────────────────────────────────────
public class LibraryManagement {

    static Scanner sc      = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {

        System.out.println("\n  ╔══════════════════════════════════════╗");
        System.out.println("  ║   Library Management System (File)   ║");
        System.out.println("  ╚══════════════════════════════════════╝");

        // Create a default student user for issue/return operations
        Student student = new Student("S001", "Student");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = getIntInput("  Enter your choice: ");

            switch (choice) {

                case 1: // Add Book
                    System.out.println("\n  -- Add New Book --");
                    System.out.print("  Enter Book ID   : ");
                    String id = sc.nextLine().trim();
                    System.out.print("  Enter Title     : ");
                    String title = sc.nextLine().trim();
                    System.out.print("  Enter Author    : ");
                    String author = sc.nextLine().trim();

                    if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
                        System.out.println("  [!] Fields cannot be empty.");
                    } else {
                        library.addBook(id, title, author);
                    }
                    break;

                case 2: // View Books
                    System.out.println("\n  -- All Books --");
                    library.viewBooks();
                    break;

                case 3: // Search Book
                    System.out.print("\n  Enter Book ID or Title to search: ");
                    String query = sc.nextLine().trim();
                    library.searchBook(query);
                    break;

                case 4: // Delete Book
                    System.out.print("\n  Enter Book ID to delete: ");
                    String delId = sc.nextLine().trim();
                    library.deleteBook(delId);
                    break;

                case 5: // Issue Book
                    System.out.print("\n  Enter your name   : ");
                    String issueName = sc.nextLine().trim();
                    System.out.print("  Enter Book ID     : ");
                    String issueId = sc.nextLine().trim();

                    // Use Student's issueBook (demonstrates Polymorphism)
                    Student issuer = new Student("S_TEMP", issueName);
                    issuer.issueBook(library, issueId);
                    break;

                case 6: // Return Book
                    System.out.print("\n  Enter your name   : ");
                    String retName = sc.nextLine().trim();
                    System.out.print("  Enter Book ID     : ");
                    String retId = sc.nextLine().trim();

                    Student returner = new Student("S_TEMP", retName);
                    returner.returnBook(library, retId);
                    break;

                case 7: // Exit
                    System.out.println("\n  Goodbye! Thank you for using the Library System.");
                    running = false;
                    break;

                default:
                    System.out.println("  [!] Invalid choice. Please enter 1-7.");
            }

            if (running) {
                System.out.print("\n  Press Enter to continue...");
                sc.nextLine();
            }
        }

        sc.close();
    }

    // Print the main menu
    static void printMenu() {
        System.out.println("\n  ┌──────────────────────────┐");
        System.out.println("  │         MAIN MENU        │");
        System.out.println("  ├──────────────────────────┤");
        System.out.println("  │  1. Add Book             │");
        System.out.println("  │  2. View Books           │");
        System.out.println("  │  3. Search Book          │");
        System.out.println("  │  4. Delete Book          │");
        System.out.println("  │  5. Issue Book           │");
        System.out.println("  │  6. Return Book          │");
        System.out.println("  │  7. Exit                 │");
        System.out.println("  └──────────────────────────┘");
    }

    // Read an integer safely (handles bad input)
    static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }
}