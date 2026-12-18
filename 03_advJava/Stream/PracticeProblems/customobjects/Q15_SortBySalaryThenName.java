package PracticeProblems.customobjects;

import java.util.Arrays;
import java.util.Comparator;

import PracticeProblems.model.Employee;

/**
 * Topic: Custom Objects (Employee)
 * Q15. Sort employees by salary and then by name.
 */
public class Q15_SortBySalaryThenName {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul", "IT", 60000, 25);
        Employee e2 = new Employee("Priya", "HR", 45000, 28);
        Employee e3 = new Employee("Amit", "Finance", 75000, 30);
        Employee e4 = new Employee("Sneha", "IT", 68000, 26);
        Employee e5 = new Employee("Vikram", "Marketing", 52000, 32);
        Employee e6 = new Employee("Arjun", "HR", 60000, 29); // same salary as Rahul -> tie broken by name

        Arrays.asList(e1, e2, e3, e4, e5, e6).stream().sorted(
                Comparator.comparingDouble(Employee::getSalary)
                        .thenComparing(Comparator.comparing(Employee::getName)))
                .forEach(System.out::println);
    }
}
