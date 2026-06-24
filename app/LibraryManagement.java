package app;
import java.util.Scanner;

import model.Student;
import service.Library;

public class LibraryManagement 
{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");

            int choice =
                    Integer.parseInt(
                            sc.nextLine());

            switch (choice) {

                case 1:

                        System.out.print("Book ID : ");
                        String id = sc.nextLine();

                        if(library.bookExists(id)) {

                                System.out.println(
                                        "Book already exists!");

                                System.out.print(
                                        "Do you want to add more copies? (Y/N): ");

                                String choiceCopy = sc.nextLine();

                                if(choiceCopy.equalsIgnoreCase("Y")) {

                                library.increaseQuantity(id);

                                } else {

                                System.out.println(
                                        "Book not added.");
                                }
                        }

                        else {

                                System.out.print("Title : ");
                                String title = sc.nextLine();

                                System.out.print("Author : ");
                                String author = sc.nextLine();

                                library.addBook(
                                        id,
                                        title,
                                        author);
                        }

                        break;

                case 2:

                    library.viewBooks();

                    break;

                case 3:

                    System.out.print(
                            "Enter ID/Title : ");

                    String key =
                            sc.nextLine();

                    library.searchBook(key);

                    break;

                case 4:

                    System.out.print(
                            "Enter Book ID : ");

                    String deleteId =
                            sc.nextLine();

                    library.deleteBook(deleteId);

                    break;

                case 5:

                    System.out.print(
                            "Student Name : ");

                    String issueName =
                            sc.nextLine();

                    System.out.print(
                            "Book ID : ");

                    String issueId =
                            sc.nextLine();

                    Student s1 =
                            new Student(
                                    "S001",
                                    issueName);

                    s1.issueBook(
                            library,
                            issueId);

                    break;

                case 6:

                    System.out.print(
                            "Student Name : ");

                    String returnName =
                            sc.nextLine();

                    System.out.print(
                            "Book ID : ");

                    String returnId =
                            sc.nextLine();

                    Student s2 =
                            new Student(
                                    "S002",
                                    returnName);

                    s2.returnBook(
                            library,
                            returnId);

                    break;

                case 7:

                    System.out.println(
                            "Thank You");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}