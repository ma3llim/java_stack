package PracticeProblems.customobjects;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

import PracticeProblems.model.Employee;

/**
 * Topic: Custom Objects (Employee)
 * Q14. Find duplicate employee names.
 */
public class Q14_DuplicateEmployeeNames {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul", "IT", 60000, 25);
        Employee e2 = new Employee("Priya", "HR", 45000, 28);
        Employee e3 = new Employee("Amit", "Finance", 75000, 30);
        Employee e4 = new Employee("Sneha", "IT", 68000, 26);
        Employee e5 = new Employee("Priya", "Marketing", 52000, 32);

        Arrays.asList(e1, e2, e3, e4, e5).stream()
                .collect(Collectors.groupingBy(Employee::getName, Collectors.counting())).entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);
    }
}
