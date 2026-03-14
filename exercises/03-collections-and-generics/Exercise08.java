import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;

/**
 * Exercise 08: Phone Book
 *
 * Build a phone book application using TreeMap that supports add, lookup,
 * delete, and list-all-sorted operations.
 *
 * Requirements:
 * 1. PhoneBook class using TreeMap<String, String> (name -> phone number):
 *    - addContact(String name, String phoneNumber) -- adds or updates a contact
 *    - lookupContact(String name) -- returns the phone number or null
 *    - deleteContact(String name) -- removes a contact, returns true/false
 *    - listAllContacts() -- prints all contacts sorted by name (TreeMap does this!)
 *    - getContactCount() -- returns number of contacts
 *    - searchByPrefix(String prefix) -- returns all contacts whose name starts
 *      with the given prefix (case-insensitive)
 *
 * 2. Test in main() by adding contacts, looking up, deleting, and listing.
 *
 * Bonus: TreeMap keeps entries sorted by key, so listAllContacts() is
 * automatically alphabetical!
 */
public class Exercise08 {

    static class PhoneBook {
        // TODO: Field: TreeMap<String, String> contacts

        // TODO: Constructor

        // TODO: addContact(String name, String phoneNumber)
        //       Print whether the contact was added or updated

        // TODO: lookupContact(String name) -- returns phone number or null

        // TODO: deleteContact(String name) -- returns boolean

        // TODO: listAllContacts() -- print all contacts in alphabetical order

        // TODO: getContactCount()

        // TODO: searchByPrefix(String prefix)
        //       Return a Map<String, String> of matching contacts
    }

    public static void main(String[] args) {
        // TODO: Create a PhoneBook
        // TODO: Add contacts:
        //   "Alice" -> "555-0101"
        //   "Bob" -> "555-0102"
        //   "Charlie" -> "555-0103"
        //   "Diana" -> "555-0104"
        //   "Alice" -> "555-9999" (update Alice's number)

        // TODO: List all contacts

        // TODO: Look up "Bob" and "Eve" (Eve should not be found)

        // TODO: Delete "Charlie"

        // TODO: List all contacts again

        // TODO: Search by prefix "A" and "D"

        // TODO: Print contact count
    }
}
