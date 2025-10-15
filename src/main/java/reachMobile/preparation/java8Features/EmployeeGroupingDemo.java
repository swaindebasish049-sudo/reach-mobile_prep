package reachMobile.preparation.java8Features;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("%s (%s, $%.2f)", name, department, salary);
    }
}

public class EmployeeGroupingDemo {

    public static void main(String[] args) {
        // Create sample employee list
        List<Employee> employees = Arrays.asList(
                new Employee("Alice Johnson", "IT", 75000),
                new Employee("Bob Smith", "HR", 65000),
                new Employee("Charlie Brown", "IT", 80000),
                new Employee("Diana Prince", "Finance", 90000),
                new Employee("Eve Wilson", "HR", 62000),
                new Employee("Frank Miller", "IT", 78000),
                new Employee("Grace Lee", "Finance", 95000),
                new Employee("Henry Davis", "HR", 68000),
                new Employee("Ivy Chen", "Finance", 88000),
                new Employee("Jack Taylor", "IT", 82000)
        );

        System.out.println("=== Employee Grouping Demo ===\n");

        Map<String, Long> departmentCount = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()
                ));

        System.out.println("Employees by Department (Count):");
        departmentCount.forEach((dept, count) ->
                System.out.println(dept + ": " + count + " employees")
        );

        System.out.println("\n--- Detailed Grouping ---");
        Map<String, List<Employee>> employeesByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        employeesByDept.forEach((dept, empList) -> {
            System.out.println("\n" + dept + " Department:");
            empList.forEach(emp -> System.out.println("  - " + emp));
        });

        System.out.println("\n--- Average Salary by Department ---");
        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

        avgSalaryByDept.forEach((dept, avg) ->
                System.out.printf("%s: $%.2f\n", dept, avg)
        );

        System.out.println("\n--- Total Salary by Department ---");
        Map<String, Double> totalSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)
                ));

        totalSalaryByDept.forEach((dept, total) ->
                System.out.printf("%s: $%.2f\n", dept, total)
        );
    }
}
