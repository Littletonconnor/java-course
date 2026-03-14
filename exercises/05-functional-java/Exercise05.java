import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 05 - Collectors
 *
 * Group employees by department, count per department, and find the
 * highest salary per department. Practice advanced collector operations.
 *
 * Learning objectives:
 * - Collectors.groupingBy() with downstream collectors
 * - Collectors.counting()
 * - Collectors.maxBy(), Collectors.minBy()
 * - Collectors.mapping()
 * - Collectors.toMap()
 * - Collectors.partitioningBy()
 */
public class Exercise05 {

    static class Employee {
        private final String name;
        private final String department;
        private final double salary;
        private final int yearsOfService;

        public Employee(String name, String department, double salary, int yearsOfService) {
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.yearsOfService = yearsOfService;
        }

        public String getName() { return name; }
        public String getDepartment() { return department; }
        public double getSalary() { return salary; }
        public int getYearsOfService() { return yearsOfService; }

        @Override
        public String toString() {
            return String.format("%s (%s, $%.0f, %d yrs)",
                name, department, salary, yearsOfService);
        }
    }

    /**
     * Group employees by department.
     * Return Map<String, List<Employee>>
     */
    public static Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        // TODO: Use Collectors.groupingBy()
        return null;
    }

    /**
     * Count employees per department.
     * Return Map<String, Long>
     */
    public static Map<String, Long> countByDepartment(List<Employee> employees) {
        // TODO: Use Collectors.groupingBy() with Collectors.counting()
        return null;
    }

    /**
     * Find the highest salary in each department.
     * Return Map<String, Optional<Employee>>
     */
    public static Map<String, Optional<Employee>> highestSalaryByDepartment(List<Employee> employees) {
        // TODO: Use Collectors.groupingBy() with
        //       Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
        return null;
    }

    /**
     * Calculate the average salary per department.
     * Return Map<String, Double>
     */
    public static Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
        // TODO: Use Collectors.groupingBy() with Collectors.averagingDouble()
        return null;
    }

    /**
     * Get a list of employee names per department.
     * Return Map<String, List<String>> (department -> list of names)
     */
    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
        // TODO: Use Collectors.groupingBy() with
        //       Collectors.mapping(Employee::getName, Collectors.toList())
        return null;
    }

    /**
     * Partition employees into two groups: senior (5+ years) and junior (< 5 years).
     * Return Map<Boolean, List<Employee>> where true = senior, false = junior.
     */
    public static Map<Boolean, List<Employee>> partitionBySeniority(List<Employee> employees) {
        // TODO: Use Collectors.partitioningBy()
        return null;
    }

    /**
     * Create a map of employee name to salary.
     * Return Map<String, Double>
     */
    public static Map<String, Double> nameSalaryMap(List<Employee> employees) {
        // TODO: Use Collectors.toMap()
        return null;
    }

    /**
     * Find the department with the highest total salary bill.
     * Return the department name, or "N/A" if the list is empty.
     */
    public static String highestPayrollDepartment(List<Employee> employees) {
        // TODO: Group by department, sum salaries, find the max entry
        // Hint: You can chain groupingBy -> summingDouble, then find the max entry
        return null;
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee("Alice", "Engineering", 120000, 8),
            new Employee("Bob", "Engineering", 110000, 5),
            new Employee("Charlie", "Engineering", 95000, 2),
            new Employee("Diana", "Marketing", 90000, 6),
            new Employee("Eve", "Marketing", 85000, 3),
            new Employee("Frank", "Sales", 80000, 7),
            new Employee("Grace", "Sales", 75000, 1),
            new Employee("Henry", "Sales", 92000, 10),
            new Employee("Ivy", "HR", 88000, 4),
            new Employee("Jack", "HR", 82000, 2)
        );

        System.out.println("=== Employees ===");
        employees.forEach(e -> System.out.println("  " + e));

        System.out.println("\n=== Group by Department ===");
        var grouped = groupByDepartment(employees);
        if (grouped != null) grouped.forEach((dept, emps) -> {
            System.out.println("  " + dept + ":");
            emps.forEach(e -> System.out.println("    " + e));
        });
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Count by Department ===");
        var counts = countByDepartment(employees);
        if (counts != null) counts.forEach((dept, count) ->
            System.out.println("  " + dept + ": " + count));
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Highest Salary by Department ===");
        var highest = highestSalaryByDepartment(employees);
        if (highest != null) highest.forEach((dept, emp) ->
            System.out.println("  " + dept + ": " + emp.map(Employee::toString).orElse("none")));
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Average Salary by Department ===");
        var avgSalary = averageSalaryByDepartment(employees);
        if (avgSalary != null) avgSalary.forEach((dept, avg) ->
            System.out.println("  " + dept + ": $" + String.format("%.0f", avg)));
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Names by Department ===");
        var names = namesByDepartment(employees);
        if (names != null) names.forEach((dept, nameList) ->
            System.out.println("  " + dept + ": " + nameList));
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Senior vs Junior ===");
        var partitioned = partitionBySeniority(employees);
        if (partitioned != null) {
            System.out.println("  Senior (5+ yrs): " + partitioned.get(true));
            System.out.println("  Junior (< 5 yrs): " + partitioned.get(false));
        } else System.out.println("  Not yet implemented");

        System.out.println("\n=== Highest Payroll Department ===");
        String topDept = highestPayrollDepartment(employees);
        System.out.println(topDept != null ? "  " + topDept : "  Not yet implemented");
    }
}
