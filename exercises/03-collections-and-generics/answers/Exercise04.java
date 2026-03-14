import java.util.ArrayList;

/**
 * Exercise 04 - ANSWER: Generic Stack
 *
 * Demonstrates writing a generic class. Stack<T> works with any type T.
 * Internally it uses an ArrayList, treating the last element as the "top"
 * of the stack (most efficient for ArrayList -- O(1) add/remove at end).
 */
public class Exercise04 {

    static class Stack<T> {
        private ArrayList<T> elements;

        public Stack() {
            this.elements = new ArrayList<>();
        }

        /** Pushes an item onto the top of the stack */
        public void push(T item) {
            elements.add(item); // Add to the end (top of stack)
        }

        /**
         * Removes and returns the top item.
         * @throws IllegalStateException if the stack is empty
         */
        public T pop() {
            if (isEmpty()) {
                throw new IllegalStateException("Cannot pop from an empty stack");
            }
            // Remove and return the last element (top of stack)
            return elements.remove(elements.size() - 1);
        }

        /**
         * Returns the top item without removing it.
         * @throws IllegalStateException if the stack is empty
         */
        public T peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Cannot peek at an empty stack");
            }
            return elements.get(elements.size() - 1);
        }

        /** Returns true if the stack has no elements */
        public boolean isEmpty() {
            return elements.isEmpty();
        }

        /** Returns the number of elements in the stack */
        public int size() {
            return elements.size();
        }

        @Override
        public String toString() {
            return "Stack" + elements.toString() + " <- top";
        }
    }

    public static void main(String[] args) {
        // Test with Stack<Integer>
        System.out.println("=== Integer Stack ===");
        Stack<Integer> intStack = new Stack<>();

        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        System.out.println("After pushing 10, 20, 30: " + intStack);

        System.out.println("Peek: " + intStack.peek());       // 30
        System.out.println("Pop: " + intStack.pop());          // 30
        System.out.println("Pop: " + intStack.pop());          // 20
        System.out.println("Size: " + intStack.size());        // 1
        System.out.println("Stack: " + intStack);
        System.out.println("Pop: " + intStack.pop());          // 10
        System.out.println("isEmpty: " + intStack.isEmpty());  // true

        // Test with Stack<String>
        System.out.println("\n=== String Stack ===");
        Stack<String> strStack = new Stack<>();

        strStack.push("Hello");
        strStack.push("World");
        strStack.push("Java");
        System.out.println("Stack: " + strStack);

        // Pop all elements -- they come out in reverse order (LIFO)
        System.out.println("Popping all elements:");
        while (!strStack.isEmpty()) {
            System.out.println("  " + strStack.pop());
        }

        // Test empty stack exception
        System.out.println("\n=== Empty Stack Test ===");
        try {
            strStack.pop();
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            strStack.peek();
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
