
import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String name;
    String author;
    boolean issued;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.issued = false;
    }
}

public class LibraryManagement {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Adding sample books
        books.add(new Book(101, "Java Programming", "James"));
        books.add(new Book(102, "Python Basics", "Guido"));
        books.add(new Book(103, "C Programming", "Dennis"));

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("    LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    deleteBook();
                    break;

                case 7:
                    System.out.println("Thank you for using Library System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }

    // Read integer safely
    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.nextLine();
        }

        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    // 1. Add Book
    static void addBook() {

        System.out.print("Enter Book ID: ");
        int id = readInt();

        for (Book b : books) {
            if (b.id == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, name, author));

        System.out.println("Book Added Successfully!");
    }

    // 2. View All Books
    static void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        System.out.println("\n------- BOOK DETAILS -------");

        for (Book b : books) {

            System.out.println("Book ID: " + b.id);
            System.out.println("Book Name: " + b.name);
            System.out.println("Author: " + b.author);

            if (b.issued) {
                System.out.println("Status: Issued");
            } else {
                System.out.println("Status: Available");
            }

            System.out.println("----------------------------");
        }
    }

    // 3. Search Book
    static void searchBook() {

        System.out.print("Enter Book ID to Search: ");
        int id = readInt();

        for (Book b : books) {

            if (b.id == id) {

                System.out.println("\nBook Found!");
                System.out.println("Book ID: " + b.id);
                System.out.println("Book Name: " + b.name);
                System.out.println("Author: " + b.author);
                System.out.println("Status: " +
                        (b.issued ? "Issued" : "Available"));

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 4. Issue Book
    static void issueBook() {

        System.out.print("Enter Book ID to Issue: ");
        int id = readInt();

        for (Book b : books) {

            if (b.id == id) {

                if (!b.issued) {
                    b.issued = true;
                    System.out.println("Book Issued Successfully!");
                } else {
                    System.out.println("Book Already Issued!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 5. Return Book
    static void returnBook() {

        System.out.print("Enter Book ID to Return: ");
        int id = readInt();

        for (Book b : books) {

            if (b.id == id) {

                if (b.issued) {
                    b.issued = false;
                    System.out.println("Book Returned Successfully!");
                } else {
                    System.out.println("This Book Was Not Issued!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // 6. Delete Book
    static void deleteBook() {

        System.out.print("Enter Book ID to Delete: ");
        int id = readInt();

        for (Book b : books) {

            if (b.id == id) {

                if (b.issued) {
                    System.out.println(
                        "Cannot delete! This book is currently issued."
                    );
                    return;
                }

                books.remove(b);
                System.out.println("Book Deleted Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found!");
    }
}
