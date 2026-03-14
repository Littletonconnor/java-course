/**
 * Exercise 06: toString() and equals() - Book Class
 *
 * Create a Book class and override toString() and equals() from Object.
 *
 * Requirements:
 * 1. Book class with fields: title (String), author (String)
 * 2. Constructor that takes title and author
 * 3. Getters for both fields
 * 4. Override toString() to return: "Book{title='...', author='...'}"
 * 5. Override equals() so two Books are equal if they have the same title AND author
 * 6. Override hashCode() to be consistent with equals()
 *
 * Test in main():
 * - Create several books, some with the same title/author
 * - Print them (uses toString())
 * - Compare them with equals() and ==
 * - Show the difference between equals() and ==
 */
public class Exercise06 {

    static class Book {
        // TODO: Private fields: title, author

        // TODO: Constructor

        // TODO: Getters

        // TODO: Override toString()
        //       Return: Book{title='The Great Gatsby', author='F. Scott Fitzgerald'}

        // TODO: Override equals(Object obj)
        //       Two books are equal if title AND author are equal
        //       Remember to handle: same reference, null, different class

        // TODO: Override hashCode()
        //       Objects that are equal MUST have the same hashCode
    }

    public static void main(String[] args) {
        // TODO: Create book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald")
        // TODO: Create book2 = new Book("The Great Gatsby", "F. Scott Fitzgerald")
        // TODO: Create book3 = new Book("1984", "George Orwell")

        // TODO: Print each book (automatically calls toString())

        // TODO: Compare book1 and book2 with == (should be false -- different objects)
        // TODO: Compare book1 and book2 with equals() (should be true -- same data)
        // TODO: Compare book1 and book3 with equals() (should be false -- different data)

        // Expected output:
        // Book{title='The Great Gatsby', author='F. Scott Fitzgerald'}
        // Book{title='The Great Gatsby', author='F. Scott Fitzgerald'}
        // Book{title='1984', author='George Orwell'}
        // book1 == book2: false
        // book1.equals(book2): true
        // book1.equals(book3): false
    }
}
