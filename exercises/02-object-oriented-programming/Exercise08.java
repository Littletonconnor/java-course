import java.util.ArrayList;
import java.util.List;

/**
 * Exercise 08: Composition - Library
 *
 * Build a Library that contains Books and has methods to search, add,
 * and remove books. This demonstrates composition ("has-a" relationship)
 * as opposed to inheritance ("is-a" relationship).
 *
 * Requirements:
 * 1. Book class (reuse or simplify from Exercise06):
 *    - Fields: title (String), author (String), isbn (String)
 *    - Constructor, getters, toString()
 *
 * 2. Library class:
 *    - Field: a list of Books (use ArrayList<Book>)
 *    - Field: name (String) for the library name
 *    - Methods:
 *      a. addBook(Book book) - adds a book to the library
 *      b. removeBook(String isbn) - removes a book by ISBN, return true/false
 *      c. findByTitle(String title) - returns a list of books matching the title
 *         (case-insensitive partial match)
 *      d. findByAuthor(String author) - returns a list of books by the author
 *         (case-insensitive partial match)
 *      e. listAllBooks() - prints all books in the library
 *      f. getBookCount() - returns the number of books
 *
 * Test in main() by creating a library, adding books, searching, and removing.
 */
public class Exercise08 {

    static class Book {
        // TODO: Fields: title, author, isbn
        // TODO: Constructor, getters, toString()
    }

    static class Library {
        // TODO: Fields: name (String), books (ArrayList<Book>)
        // TODO: Constructor that takes library name and initializes empty book list
        // TODO: addBook(Book book)
        // TODO: removeBook(String isbn) - returns boolean
        // TODO: findByTitle(String title) - returns List<Book>, case-insensitive
        // TODO: findByAuthor(String author) - returns List<Book>, case-insensitive
        // TODO: listAllBooks() - prints all books
        // TODO: getBookCount() - returns int
    }

    public static void main(String[] args) {
        // TODO: Create a Library named "City Library"
        // TODO: Add several books
        // TODO: List all books
        // TODO: Search by title
        // TODO: Search by author
        // TODO: Remove a book by ISBN
        // TODO: List all books again to confirm removal
        // TODO: Print the book count
    }
}
