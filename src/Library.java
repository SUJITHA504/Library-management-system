import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public boolean addBook(Book book) {
        if (findBookById(book.getBookId()) != null) {
            return false;
        }

        books.add(book);
        return true;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\nNo books are currently available in the library.");
            return;
        }

        System.out.println("\n==================== ALL BOOKS ====================");

        for (Book book : books) {
            System.out.println(book);
        }

        System.out.println("====================================================");
    }

    public Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    public ArrayList<Book> searchBooksByTitle(String title) {
        ArrayList<Book> matchingBooks = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                matchingBooks.add(book);
            }
        }

        return matchingBooks;
    }

    public boolean borrowBook(int bookId) {
        Book book = findBookById(bookId);

        if (book == null) {
            return false;
        }

        if (!book.isAvailable()) {
            return false;
        }

        book.setAvailable(false);
        return true;
    }

    public boolean returnBook(int bookId) {
        Book book = findBookById(bookId);

        if (book == null) {
            return false;
        }

        if (book.isAvailable()) {
            return false;
        }

        book.setAvailable(true);
        return true;
    }

    public boolean removeBook(int bookId) {
        Book book = findBookById(bookId);

        if (book == null) {
            return false;
        }

        if (!book.isAvailable()) {
            return false;
        }

        books.remove(book);
        return true;
    }

    public void displayBook(Book book) {
        if (book == null) {
            System.out.println("\nBook not found.");
            return;
        }

        System.out.println("\nBook found:");
        System.out.println(book);
    }

    public void displaySearchResults(ArrayList<Book> matchingBooks) {
        if (matchingBooks.isEmpty()) {
            System.out.println("\nNo books found matching your search.");
            return;
        }

        System.out.println("\n================ SEARCH RESULTS ================");

        for (Book book : matchingBooks) {
            System.out.println(book);
        }

        System.out.println("=================================================");
    }
}