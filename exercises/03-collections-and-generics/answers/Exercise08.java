import java.util.Map;
import java.util.TreeMap;

/**
 * Exercise 08 - ANSWER: Phone Book
 *
 * Demonstrates TreeMap: a sorted map implementation. Because TreeMap keeps
 * its keys sorted, listing all contacts in alphabetical order is automatic.
 *
 * The searchByPrefix method shows how to iterate and filter map entries.
 */
public class Exercise08 {

    static class PhoneBook {
        private TreeMap<String, String> contacts;

        public PhoneBook() {
            this.contacts = new TreeMap<>();
        }

        /**
         * Adds or updates a contact.
         * If the name already exists, the number is updated.
         */
        public void addContact(String name, String phoneNumber) {
            if (contacts.containsKey(name)) {
                System.out.println("Updated: " + name + " -> " + phoneNumber);
            } else {
                System.out.println("Added: " + name + " -> " + phoneNumber);
            }
            contacts.put(name, phoneNumber);
        }

        /**
         * Looks up a contact by name.
         * @return the phone number, or null if not found
         */
        public String lookupContact(String name) {
            return contacts.get(name);
        }

        /**
         * Deletes a contact by name.
         * @return true if the contact was found and removed
         */
        public boolean deleteContact(String name) {
            if (contacts.containsKey(name)) {
                contacts.remove(name);
                System.out.println("Deleted: " + name);
                return true;
            }
            System.out.println("Not found: " + name);
            return false;
        }

        /**
         * Prints all contacts sorted by name.
         * TreeMap maintains sorted order automatically, so we just iterate.
         */
        public void listAllContacts() {
            System.out.println("=== Phone Book (" + contacts.size() + " contacts) ===");
            if (contacts.isEmpty()) {
                System.out.println("  (empty)");
            } else {
                for (Map.Entry<String, String> entry : contacts.entrySet()) {
                    System.out.printf("  %-15s %s%n", entry.getKey(), entry.getValue());
                }
            }
        }

        public int getContactCount() {
            return contacts.size();
        }

        /**
         * Returns all contacts whose name starts with the given prefix (case-insensitive).
         */
        public Map<String, String> searchByPrefix(String prefix) {
            TreeMap<String, String> results = new TreeMap<>();
            String lowerPrefix = prefix.toLowerCase();

            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                if (entry.getKey().toLowerCase().startsWith(lowerPrefix)) {
                    results.put(entry.getKey(), entry.getValue());
                }
            }

            return results;
        }
    }

    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        // Add contacts
        System.out.println("--- Adding Contacts ---");
        phoneBook.addContact("Alice", "555-0101");
        phoneBook.addContact("Bob", "555-0102");
        phoneBook.addContact("Charlie", "555-0103");
        phoneBook.addContact("Diana", "555-0104");
        phoneBook.addContact("Albert", "555-0105");

        // List all contacts (automatically sorted by TreeMap)
        System.out.println();
        phoneBook.listAllContacts();

        // Update a contact
        System.out.println("\n--- Updating Alice ---");
        phoneBook.addContact("Alice", "555-9999");

        // Look up contacts
        System.out.println("\n--- Lookups ---");
        String bobNumber = phoneBook.lookupContact("Bob");
        System.out.println("Bob's number: " + bobNumber);

        String eveNumber = phoneBook.lookupContact("Eve");
        System.out.println("Eve's number: " + (eveNumber != null ? eveNumber : "Not found"));

        // Delete a contact
        System.out.println("\n--- Deleting Charlie ---");
        phoneBook.deleteContact("Charlie");

        // List again
        System.out.println();
        phoneBook.listAllContacts();

        // Search by prefix
        System.out.println("\n--- Search by Prefix 'Al' ---");
        Map<String, String> alResults = phoneBook.searchByPrefix("Al");
        for (Map.Entry<String, String> entry : alResults.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\n--- Search by Prefix 'D' ---");
        Map<String, String> dResults = phoneBook.searchByPrefix("D");
        for (Map.Entry<String, String> entry : dResults.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        // Print count
        System.out.println("\nTotal contacts: " + phoneBook.getContactCount());
    }
}
