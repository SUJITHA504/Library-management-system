import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {

        addSampleBooks();

        boolean running = true;

        System.out.println("==============================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("Welcome to the Library Management System!");

        while (running) {
            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;

                case 2:
                    library.displayAllBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    borrowBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    removeBook();
                    break;

                case 7:
                    running = false;
                    System.out.println("\nThank you for using the Library Management System.");
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please select a number from 1 to 7.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--------------- MENU ---------------");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Borrow Book");
        System.out.println("5. Return Book");
        System.out.println("6. Remove Book");
        System.out.println("7. Exit");
        System.out.println("------------------------------------");
    }

    private static void addBook() {
        System.out.println("\n========== ADD BOOK ==========");

        int bookId = readInt("Enter Book ID: ");

        if (library.findBookById(bookId) != null) {
            System.out.println("A book with ID " + bookId + " already exists.");
            System.out.println("Book was not added.");
            return;
        }

        String title = readNonEmptyString("Enter Title: ");
        String author = readNonEmptyString("Enter Author: ");
        String category = readNonEmptyString("Enter Category: ");

        Book book = new Book(bookId, title, author, category);

        if (library.addBook(book)) {
            System.out.println("\nBook added successfully!");
        } else {
            System.out.println("\nUnable to add the book.");
        }
    }

    private static void searchBook() {
        System.out.println("\n========== SEARCH BOOK ==========");
        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by Title");

        int choice = readInt("Enter your choice: ");

        switch (choice) {
            case 1:
                int bookId = readInt("Enter Book ID: ");
                Book book = library.findBookById(bookId);
                library.displayBook(book);
                break;

            case 2:
                String title = readNonEmptyString("Enter title or part of title: ");
                ArrayList<Book> matchingBooks = library.searchBooksByTitle(title);
                library.displaySearchResults(matchingBooks);
                break;

            default:
                System.out.println("Invalid search option.");
        }
    }

    private static void borrowBook() {
        System.out.println("\n========== BORROW BOOK ==========");

        int bookId = readInt("Enter Book ID to borrow: ");

        Book book = library.findBookById(bookId);

        if (book == null) {
            System.out.println("Book with ID " + bookId + " was not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("The book \"" + book.getTitle() + "\" is already borrowed.");
            return;
        }

        if (library.borrowBook(bookId)) {
            System.out.println("Book borrowed successfully!");
            System.out.println("Title: " + book.getTitle());
        }
    }

    private static void returnBook() {
        System.out.println("\n========== RETURN BOOK ==========");

        int bookId = readInt("Enter Book ID to return: ");

        Book book = library.findBookById(bookId);

        if (book == null) {
            System.out.println("Book with ID " + bookId + " was not found.");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("The book \"" + book.getTitle() + "\" is already available.");
            return;
        }

        if (library.returnBook(bookId)) {
            System.out.println("Book returned successfully!");
            System.out.println("Title: " + book.getTitle());
        }
    }

    private static void removeBook() {
        System.out.println("\n========== REMOVE BOOK ==========");

        int bookId = readInt("Enter Book ID to remove: ");

        Book book = library.findBookById(bookId);

        if (book == null) {
            System.out.println("Book with ID " + bookId + " was not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("The book \"" + book.getTitle() + "\" is currently borrowed.");
            System.out.println("Borrowed books cannot be removed.");
            return;
        }

        if (library.removeBook(bookId)) {
            System.out.println("Book removed successfully!");
        }
    }

    private static void addSampleBooks() {
        library.addBook(new Book(
                101,
                "The Alchemist",
                "Paulo Coelho",
                "Fiction"
        ));

        library.addBook(new Book(
                102,
                "Clean Code",
                "Robert C. Martin",
                "Programming"
        ));

        library.addBook(new Book(
                103,
                "Atomic Habits",
                "James Clear",
                "Self-Help"
        ));
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}