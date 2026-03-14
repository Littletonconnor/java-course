/**
 * Exercise 06 - ANSWER: toString() and equals() - Book Class
 *
 * Demonstrates overriding the three key Object methods:
 * - toString(): for human-readable string representation
 * - equals(): for value-based equality comparison
 * - hashCode(): must be consistent with equals() (equal objects must have same hash)
 *
 * The equals/hashCode contract: if a.equals(b) is true, then
 * a.hashCode() == b.hashCode() must also be true. The reverse is not
 * required (different objects can have the same hash code).
 */
public class Exercise06 {

    static class Book {
        private String title;
        private String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        /**
         * Returns a human-readable representation of this Book.
         * Called automatically by System.out.println() and string concatenation.
         */
        @Override
        public String toString() {
            return "Book{title='" + title + "', author='" + author + "'}";
        }

        /**
         * Two Books are equal if they have the same title AND author.
         *
         * The standard pattern for equals():
         * 1. Check if same reference (fast path)
         * 2. Check for null and class mismatch
         * 3. Cast and compare fields
         */
        @Override
        public boolean equals(Object obj) {
            // Same reference? Definitely equal.
            if (this == obj) return true;

            // Null or different class? Not equal.
            if (obj == null || getClass() != obj.getClass()) return false;

            // Safe to cast now -- we know it is a Book
            Book other = (Book) obj;

            // Compare fields -- use .equals() for objects, not ==
            return title.equals(other.title) && author.equals(other.author);
        }

        /**
         * Must be consistent with equals(): equal objects must produce the same hash code.
         * We use the standard pattern: multiply by a prime (31) and combine field hashes.
         */
        @Override
        public int hashCode() {
            int result = title.hashCode();
            result = 31 * result + author.hashCode();
            return result;
        }
    }

    public static void main(String[] args) {
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald");
        Book book2 = new Book("The Great Gatsby", "F. Scott Fitzgerald");
        Book book3 = new Book("1984", "George Orwell");

        // Print each book (automatically calls toString())
        System.out.println("=== Books ===");
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);

        // Demonstrate == vs equals()
        System.out.println("\n=== Equality Tests ===");

        // == compares references (memory addresses)
        // book1 and book2 are different objects even though they have the same data
        System.out.println("book1 == book2: " + (book1 == book2));           // false

        // .equals() compares values (because we overrode it)
        System.out.println("book1.equals(book2): " + book1.equals(book2));   // true

        // Different data = not equal
        System.out.println("book1.equals(book3): " + book1.equals(book3));   // false

        // Demonstrate hashCode consistency
        System.out.println("\n=== Hash Codes ===");
        System.out.println("book1 hashCode: " + book1.hashCode());
        System.out.println("book2 hashCode: " + book2.hashCode());
        System.out.println("book3 hashCode: " + book3.hashCode());
        System.out.println("book1 and book2 have same hash: " +
                (book1.hashCode() == book2.hashCode())); // true -- required by contract
    }
}
