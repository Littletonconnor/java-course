import java.util.Arrays;

/**
 * Exercise 03 - ANSWER: Interface Practice - Sortable
 *
 * Demonstrates interfaces: both Student and Employee implement the Sortable
 * interface, so they can both be sorted by the same sortBySortValue() method.
 * This is the power of coding to an interface -- the sort method does not need
 * to know anything about Students or Employees, only that they are Sortable.
 */
public class Exercise03 {

    /** Interface defining a single method for getting a sort-comparable value */
    interface Sortable {
        double getSortValue();
    }

    /** Student is sorted by GPA */
    static class Student implements Sortable {
        private String name;
        private double gpa;

        public Student(String name, double gpa) {
            this.name = name;
            this.gpa = gpa;
        }

        @Override
        public double getSortValue() {
            return gpa; // Sort students by GPA
        }

        @Override
        public String toString() {
            return "Student{name='" + name + "', gpa=" + gpa + "}";
        }
    }

    /** Employee is sorted by salary */
    static class Employee implements Sortable {
        private String name;
        private double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public double getSortValue() {
            return salary; // Sort employees by salary
        }

        @Override
        public String toString() {
            return "Employee{name='" + name + "', salary=$" + salary + "}";
        }
    }

    /**
     * Sorts an array of Sortable objects by their sort value (ascending).
     * Uses bubble sort for simplicity.
     *
     * Bubble sort repeatedly steps through the list, compares adjacent elements,
     * and swaps them if they are in the wrong order. This continues until no
     * swaps are needed (the list is sorted).
     */
    public static void sortBySortValue(Sortable[] items) {
        for (int i = 0; i < items.length - 1; i++) {
            for (int j = 0; j < items.length - 1 - i; j++) {
                // Compare adjacent elements by their sort value
                if (items[j].getSortValue() > items[j + 1].getSortValue()) {
                    // Swap them
                    Sortable temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        // Create and sort students by GPA
        Student[] students = {
            new Student("Alice", 3.8),
            new Student("Bob", 3.2),
            new Student("Charlie", 3.9),
            new Student("Diana", 3.5)
        };

        System.out.println("=== Students (Before Sorting) ===");
        for (Student s : students) {
            System.out.println("  " + s);
        }

        // The sortBySortValue method works on any Sortable[], including Student[]
        sortBySortValue(students);

        System.out.println("\n=== Students (After Sorting by GPA) ===");
        for (Student s : students) {
            System.out.println("  " + s);
        }

        // Create and sort employees by salary
        Employee[] employees = {
            new Employee("Eve", 75000),
            new Employee("Frank", 62000),
            new Employee("Grace", 95000),
            new Employee("Hank", 58000)
        };

        System.out.println("\n=== Employees (Before Sorting) ===");
        for (Employee e : employees) {
            System.out.println("  " + e);
        }

        // Same method works for Employee[] because Employee implements Sortable
        sortBySortValue(employees);

        System.out.println("\n=== Employees (After Sorting by Salary) ===");
        for (Employee e : employees) {
            System.out.println("  " + e);
        }
    }
}
