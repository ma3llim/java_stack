package PracticeProblems.customobjects;

import java.util.Arrays;
import java.util.List;

import PracticeProblems.model.Employee;

/**
 * Topic: Custom Objects (Employee)
 * Q05. Find employees earning more than 50,000.
 */
public class Q05_EmployeesEarningAbove50000 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul", "IT", 60000, 25);
        Employee e2 = new Employee("Priya", "HR", 45000, 28);
        Employee e3 = new Employee("Amit", "Finance", 75000, 30);
        Employee e4 = new Employee("Sneha", "IT", 68000, 26);
        Employee e5 = new Employee("Vikram", "Marketing", 52000, 32);

        List<Employee> highEarners = Arrays.asList(e1, e2, e3, e4, e5).stream()
                .filter(e -> e.getSalary() > 50000)
                .toList();

        highEarners.forEach(System.out::println); // Rahul, Amit, Sneha, Vikram
    }
}
