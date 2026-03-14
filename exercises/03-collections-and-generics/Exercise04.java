import java.util.ArrayList;

/**
 * Exercise 04: Generic Stack
 *
 * Implement a generic Stack<T> class from scratch.
 *
 * A stack is a Last-In-First-Out (LIFO) data structure. Think of a stack of
 * plates: you add to the top and remove from the top.
 *
 * Requirements:
 * 1. Use an ArrayList<T> internally to store elements
 * 2. Methods:
 *    - push(T item) -- adds an item to the top of the stack
 *    - pop() -- removes and returns the top item (throw exception if empty)
 *    - peek() -- returns the top item without removing it (throw exception if empty)
 *    - isEmpty() -- returns true if the stack has no elements
 *    - size() -- returns the number of elements
 *    - toString() -- returns a string representation
 *
 * 3. Test with Stack<Integer> and Stack<String> in main()
 *
 * Hint: The "top" of the stack is the last element in the ArrayList.
 */
public class Exercise04 {

    static class Stack<T> {
        // TODO: Private field: ArrayList<T> elements

        // TODO: Constructor (initialize empty list)

        // TODO: push(T item)

        // TODO: pop() -- throw IllegalStateException if empty

        // TODO: peek() -- throw IllegalStateException if empty

        // TODO: isEmpty()

        // TODO: size()

        // TODO: toString()
    }

    public static void main(String[] args) {
        // TODO: Test with Stack<Integer>
        // Push 10, 20, 30
        // Peek (should be 30)
        // Pop (should return 30)
        // Pop (should return 20)
        // Size (should be 1)

        // TODO: Test with Stack<String>
        // Push "Hello", "World", "Java"
        // Pop all elements and print them (should be in reverse order)

        // TODO: Test empty stack behavior (should throw exception)
    }
}
