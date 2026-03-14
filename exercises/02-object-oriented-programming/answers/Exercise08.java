import java.util.ArrayList;
import java.util.List;

/**
 * Exercise 08 - ANSWER: Composition - Library
 *
 * Demonstrates composition ("has-a" relationship): a Library HAS Books,
 * rather than IS-A Book. Composition is often preferred over inheritance
 * because it is more flexible and creates looser coupling.
 *
 * The Library class delegates to its internal list of Books, providing
 * higher-level operations like search and remove.
 */
public class Exercise08 {

    static class Book {
        private String title;
        private String author;
        private String isbn;

        public Book(String title, String author, String isbn) {
            this.title = title;
            this.author = author;
            this.isbn = isbn;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public String getIsbn() {
            return isbn;
        }

        @Override
        public String toString() {
            return "\"" + title + "\" by " + author + " (ISBN: " + isbn + ")";
        }
    }

    static class Library {
        private String name;
        private ArrayList<Book> books; // Composition: Library HAS Books

        public Library(String name) {
            this.name = name;
            this.books = new ArrayList<>();
        }

        /** Adds a book to the library */
        public void addBook(Book book) {
            books.add(book);
            System.out.println("Added: " + book);
        }

        /**
         * Removes a book by ISBN.
         * Returns true if the book was found and removed, false otherwise.
         */
        public boolean removeBook(String isbn) {
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getIsbn().equals(isbn)) {
                    Book removed = books.remove(i);
                    System.out.println("Removed: " + removed);
                    return true;
                }
            }
            System.out.println("No book found with ISBN: " + isbn);
            return false;
        }

        /**
         * Finds books whose title contains the search string (case-insensitive).
         * Returns a list of matching books.
         */
        public List<Book> findByTitle(String title) {
            List<Book> results = new ArrayList<>();
            String searchLower = title.toLowerCase();
            for (Book book : books) {
                if (book.getTitle().toLowerCase().contains(searchLower)) {
                    results.add(book);
                }
            }
            return results;
        }

        /**
         * Finds books whose author contains the search string (case-insensitive).
         * Returns a list of matching books.
         */
        public List<Book> findByAuthor(String author) {
            List<Book> results = new ArrayList<>();
            String searchLower = author.toLowerCase();
            for (Book book : books) {
                if (book.getAuthor().toLowerCase().contains(searchLower)) {
                    results.add(book);
                }
            }
            return results;
        }

        /** Prints all books in the library */
        public void listAllBooks() {
            System.out.println("=== " + name + " (" + books.size() + " books) ===");
            if (books.isEmpty()) {
                System.out.println("  (no books)");
            } else {
                for (int i = 0; i < books.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + books.get(i));
                }
            }
        }

        /** Returns the number of books in the library */
        public int getBookCount() {
            return books.size();
        }
    }

    public static void main(String[] args) {
        // Create a library
        Library library = new Library("City Library");

        // Add books
        System.out.println("--- Adding Books ---");
        library.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565"));
        library.addBook(new Book("1984", "George Orwell", "978-0451524935"));
        library.addBook(new Book("To Kill a Mockingbird", "Harper Lee", "978-0061120084"));
        library.addBook(new Book("The Catcher in the Rye", "J.D. Salinger", "978-0316769488"));
        library.addBook(new Book("Great Expectations", "Charles Dickens", "978-0141439563"));

        // List all books
        System.out.println();
        library.listAllBooks();

        // Search by title
        System.out.println("\n--- Search by Title: 'great' ---");
        List<Book> titleResults = library.findByTitle("great");
        for (Book book : titleResults) {
            System.out.println("  Found: " + book);
        }

        // Search by author
        System.out.println("\n--- Search by Author: 'orwell' ---");
        List<Book> authorResults = library.findByAuthor("orwell");
        for (Book book : authorResults) {
            System.out.println("  Found: " + book);
        }

        // Remove a book
        System.out.println("\n--- Removing 1984 ---");
        library.removeBook("978-0451524935");

        // List all books again to confirm removal
        System.out.println();
        library.listAllBooks();

        // Print book count
        System.out.println("\nTotal books: " + library.getBookCount());
    }
}
