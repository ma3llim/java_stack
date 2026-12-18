package PracticeProblems.customobjects;

import java.util.Arrays;
import java.util.Comparator;

import PracticeProblems.model.Employee;

/**
 * Topic: Custom Objects (Employee)
 * Q03. Sort employees by salary.
 */
public class Q03_SortEmployeesBySalary {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul", "IT", 60000, 25);
        Employee e2 = new Employee("Priya", "HR", 45000, 28);
        Employee e3 = new Employee("Amit", "Finance", 75000, 30);
        Employee e4 = new Employee("Sneha", "IT", 68000, 26);
        Employee e5 = new Employee("Vikram", "Marketing", 52000, 32);

        System.out.println("Ascending by salary:");
        Arrays.asList(e1, e2, e3, e4, e5).stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(System.out::println);

        System.out.println("Descending by salary:");
        Arrays.asList(e1, e2, e3, e4, e5).stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .forEach(System.out::println);
    }
}
