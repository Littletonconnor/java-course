import java.util.Arrays;

/**
 * Exercise 03: Interface Practice - Sortable
 *
 * Define a Sortable interface and implement it on Student and Employee classes.
 *
 * Requirements:
 * 1. Define a Sortable interface with:
 *    - double getSortValue() -- returns the value to sort by
 *
 * 2. Student class implements Sortable:
 *    - Fields: name (String), gpa (double)
 *    - getSortValue() returns gpa
 *    - toString() returns "Student{name, gpa}"
 *
 * 3. Employee class implements Sortable:
 *    - Fields: name (String), salary (double)
 *    - getSortValue() returns salary
 *    - toString() returns "Employee{name, salary}"
 *
 * 4. Write a static method sortBySortValue(Sortable[] items) that sorts
 *    the array by getSortValue() using a simple bubble sort.
 *
 * 5. Test in main() by sorting arrays of Students and Employees.
 */
public class Exercise03 {

    // TODO: Define the Sortable interface
    interface Sortable {
        // TODO: Declare getSortValue() method
    }

    // TODO: Define Student class implementing Sortable
    static class Student implements Sortable {
        // TODO: Fields, constructor, getSortValue(), toString()
    }

    // TODO: Define Employee class implementing Sortable
    static class Employee implements Sortable {
        // TODO: Fields, constructor, getSortValue(), toString()
    }

    /**
     * Sorts an array of Sortable objects by their sort value (ascending).
     * Use a simple bubble sort algorithm.
     */
    public static void sortBySortValue(Sortable[] items) {
        // TODO: Implement bubble sort using getSortValue() for comparisons
        // Bubble sort: repeatedly swap adjacent elements if they are in the wrong order
    }

    public static void main(String[] args) {
        // TODO: Create an array of Students with various GPAs
        // TODO: Print before sorting
        // TODO: Sort and print after sorting

        // TODO: Create an array of Employees with various salaries
        // TODO: Print before sorting
        // TODO: Sort and print after sorting
    }
}
