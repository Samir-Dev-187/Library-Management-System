package model;
import service.Library;

public class Student extends User {

    public Student(String userId, String name) {
        super(userId, name);
    }

    @Override
    public void issueBook(
            Library library,
            String bookId) {

        library.issueBook(bookId, name);
    }

    @Override
    public void returnBook(
            Library library,
            String bookId) {

        library.returnBook(bookId, name);
    }
}