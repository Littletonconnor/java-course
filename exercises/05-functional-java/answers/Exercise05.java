import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 05 - Collectors (ANSWER)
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

    public static Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {
        return employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment));
    }

    public static Map<String, Long> countByDepartment(List<Employee> employees) {
        return employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
    }

    public static Map<String, Optional<Employee>> highestSalaryByDepartment(List<Employee> employees) {
        return employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
            ));
    }

    public static Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
        return employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));
    }

    public static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
        return employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.mapping(Employee::getName, Collectors.toList())
            ));
    }

    public static Map<Boolean, List<Employee>> partitionBySeniority(List<Employee> employees) {
        return employees.stream()
            .collect(Collectors.partitioningBy(e -> e.getYearsOfService() >= 5));
    }

    public static Map<String, Double> nameSalaryMap(List<Employee> employees) {
        return employees.stream()
            .collect(Collectors.toMap(Employee::getName, Employee::getSalary));
    }

    public static String highestPayrollDepartment(List<Employee> employees) {
        if (employees.isEmpty()) return "N/A";

        return employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.summingDouble(Employee::getSalary)
            ))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("N/A");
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
        groupByDepartment(employees).forEach((dept, emps) -> {
            System.out.println("  " + dept + ":");
            emps.forEach(e -> System.out.println("    " + e));
        });

        System.out.println("\n=== Count by Department ===");
        countByDepartment(employees).forEach((dept, count) ->
            System.out.println("  " + dept + ": " + count));

        System.out.println("\n=== Highest Salary by Department ===");
        highestSalaryByDepartment(employees).forEach((dept, emp) ->
            System.out.println("  " + dept + ": " + emp.map(Employee::toString).orElse("none")));

        System.out.println("\n=== Average Salary by Department ===");
        averageSalaryByDepartment(employees).forEach((dept, avg) ->
            System.out.println("  " + dept + ": $" + String.format("%.0f", avg)));

        System.out.println("\n=== Names by Department ===");
        namesByDepartment(employees).forEach((dept, nameList) ->
            System.out.println("  " + dept + ": " + nameList));

        System.out.println("\n=== Senior vs Junior ===");
        var partitioned = partitionBySeniority(employees);
        System.out.println("  Senior (5+ yrs): " + partitioned.get(true));
        System.out.println("  Junior (< 5 yrs): " + partitioned.get(false));

        System.out.println("\n=== Highest Payroll Department ===");
        System.out.println("  " + highestPayrollDepartment(employees));
    }
}
