package service;

import model.Book;
import java.io.*;
import java.util.*;

public class Library {

    private final String FILE_NAME = "books.txt";

    private ArrayList<Book> loadBooks() {

        ArrayList<Book> books = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return books;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 5) {

                    books.add(
                        new Book(
                            data[0],
                            data[1],
                            data[2],
                            data[3].equals("1"),
                            Integer.parseInt(data[4])
                        )
                    );
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("File Read Error");
        }

        return books;
    }

    private void saveBooks(ArrayList<Book> books) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(FILE_NAME));

            for (Book b : books) {

                bw.write(
                        b.getBookId() + "|" +
                        b.getTitle() + "|" +
                        b.getAuthor() + "|" +
                        (b.isIssued() ? "1" : "0") + "|" +
                        b.getQuantity()
                );

                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {
            System.out.println("File Write Error");
        }
    }

    public void addBook(
            String id,
            String title,
            String author) 
    {

        ArrayList<Book> books = loadBooks();

        for (Book b : books) {

            if (b.getBookId().equalsIgnoreCase(id)) {

                b.setQuantity(
                        b.getQuantity() + 1);

                saveBooks(books);

                System.out.println(
                        "Book already exists.");
                System.out.println(
                        "Quantity increased to "
                        + b.getQuantity());

                return;
            }
        }

        books.add(
                new Book(
                        id,
                        title,
                        author,
                        false,
                        1));

        saveBooks(books);

        System.out.println(
                "Book Added Successfully");
    }

    public void viewBooks() {

        ArrayList<Book> books = loadBooks();

        if (books.isEmpty()) {
            System.out.println("No Books Found");
            return;
        }

        System.out.println("Book ID\t\t" + "Title\t" + "Author\t" + "Status\t\t" + "Qty");
        for (Book b : books) 
        {
            b.displayBook();
        }
    }   
    
    public void searchBook(String key) {

        ArrayList<Book> books = loadBooks();
        boolean found = false;

        for (Book b : books) {

            if (b.getBookId()
                    .equalsIgnoreCase(key)
                    ||
                    b.getTitle()
                            .toLowerCase()
                            .contains(
                                    key.toLowerCase())) {

                b.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book Not Found");
        }
}

    public void deleteBook(String id) {

        ArrayList<Book> books = loadBooks();

        Iterator<Book> iterator =
                books.iterator();

        boolean found = false;

        while (iterator.hasNext()) {

            Book b = iterator.next();

            if (b.getBookId()
                    .equalsIgnoreCase(id)) {

                iterator.remove();
                found = true;
            }
        }

        saveBooks(books);

        if (found)
            System.out.println("Book Deleted");
        else
            System.out.println("Book Not Found");
    }

    public void issueBook(String id, String studentName) {

        ArrayList<Book> books = loadBooks();

        for (Book b : books) {

            if (b.getBookId().equalsIgnoreCase(id)) {
                if (b.getQuantity() > 0) {
                    b.setQuantity(
                            b.getQuantity() - 1);

                    if (b.getQuantity() == 0) {
                        b.setIssued(true);
                    }

                    saveBooks(books);

                    System.out.println(
                            "Book Issued To "
                            + studentName);

                } else {
                    System.out.println( "No Copies Available");
                }
                return;
            }
        }
    }

    public void returnBook(
            String id,
            String studentName) {

        ArrayList<Book> books = loadBooks();

        for (Book b : books) {

            if (b.getBookId()
                    .equalsIgnoreCase(id)) {

                if (!b.isIssued()) {

                    System.out.println(
                            "Book Was Not Issued");

                } else {

                    b.setQuantity(
                    b.getQuantity() + 1);

                    b.setIssued(false);

                    saveBooks(books);

                    System.out.println("Book Returned By "+ studentName);
                }
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    public boolean bookExists(String id) {

        ArrayList<Book> books = loadBooks();

        for(Book b : books) {

            if(b.getBookId().equalsIgnoreCase(id)) {
                return true;
            }
        }

        return false;
    }

    public void increaseQuantity(String id) {

        ArrayList<Book> books = loadBooks();

        for(Book b : books) {

            if(b.getBookId().equalsIgnoreCase(id)) {

                b.setQuantity(
                        b.getQuantity() + 1);

                saveBooks(books);

                System.out.println(
                        "One more copy added.");

                return;
            }
        }
    }
}