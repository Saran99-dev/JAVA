import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String name;
    String author;
    boolean issued;
    String studentName;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.issued = false;
        this.studentName = "";
    }

    void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
            (issued ? "Issued to " + studentName : "Available"));
        System.out.println("-------------------------");
    }
}

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findBook(id) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, name, author));

        System.out.println("Book added successfully!");
    }

    static Book findBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                return b;
            }
        }
        return null;
    }

    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }

    static void searchBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        Book b = findBook(id);

        if (b != null) {
            b.display();
        } else {
            System.out.println("Book not found!");
        }
    }

    static void issueBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Book b = findBook(id);

        if (b == null) {
            System.out.println("Book not found!");
        } else if (b.issued) {
            System.out.println("Book is already issued!");
        } else {
            System.out.print("Enter Student Name: ");
            String student = sc.nextLine();

            b.issued = true;
            b.studentName = student;

            System.out.println("Book issued successfully!");
        }
    }

    static void returnBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        Book b = findBook(id);

        if (b == null) {
            System.out.println("Book not found!");
        } else if (!b.issued) {
            System.out.println("This book was not issued.");
        } else {
            b.issued = false;
            b.studentName = "";

            System.out.println("Book returned successfully!");
        }
    }

    static void issuedBooks() {
        boolean found = false;

        for (Book b : books) {
            if (b.issued) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books are currently issued.");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Display Issued Books");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> displayBooks();
                case 3 -> searchBook();
                case 4 -> issueBook();
                case 5 -> returnBook();
                case 6 -> issuedBooks();
                case 7 -> System.out.println("Thank you for using Library System!");
                default -> System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
