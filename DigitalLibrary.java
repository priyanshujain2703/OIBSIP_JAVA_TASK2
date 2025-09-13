import java.util.ArrayList;
import java.util.Scanner;


public class DigitalLibrary {
    
    // Book class to store book details
    static class Book {
        int id;
        String title;
        boolean isIssued;

        Book(int id, String title) {
            this.id = id;
            this.title = title;
            this.isIssued = false;
        }
    }

    // Library ArrayList
    static ArrayList<Book> library = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add a book (Admin functionality)
    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        library.add(new Book(id, title));
        System.out.println("✅ Book added successfully!");
    }

    // View all books
    public static void viewBooks() {
        if (library.isEmpty()) {
            System.out.println("No books available in library.");
            return;
        }
        System.out.println("\nAvailable Books:");
        for (Book b : library) {
            System.out.println("ID: " + b.id + " | Title: " + b.title + " | Issued: " + (b.isIssued ? "Yes" : "No"));
        }
    }

    // Issue a book
    public static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();
        for (Book b : library) {
            if (b.id == id) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("✅ Book issued successfully!");
                } else {
                    System.out.println("❌ Book is already issued.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    // Return a book
    public static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        for (Book b : library) {
            if (b.id == id) {
                if (b.isIssued) {
                    b.isIssued = false;
                    System.out.println("✅ Book returned successfully!");
                } else {
                    System.out.println("❌ Book was not issued.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    // Main Menu
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Digital Library Menu =====");
            System.out.println("1. Add Book (Admin)");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book (User)");
            System.out.println("4. Return Book (User)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: issueBook(); break;
                case 4: returnBook(); break;
                case 5: System.out.println("👋 Exiting... Thank you!"); break;
                default: System.out.println("❌ Invalid choice, try again.");
            }
        } while (choice != 5);
    }
}
