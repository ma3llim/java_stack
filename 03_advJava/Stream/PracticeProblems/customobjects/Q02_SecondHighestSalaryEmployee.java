package PracticeProblems.customobjects;

import java.util.Arrays;
import java.util.Comparator;

import PracticeProblems.model.Employee;

/**
 * Topic: Custom Objects (Employee)
 * Q02. Find the employee with the second-highest salary.
 */
public class Q02_SecondHighestSalaryEmployee {
    public static void main(String[] args) {
        Employee e1 = new Employee("Rahul", "IT", 60000, 25);
        Employee e2 = new Employee("Priya", "HR", 45000, 28);
        Employee e3 = new Employee("Amit", "Finance", 75000, 30);
        Employee e4 = new Employee("Sneha", "IT", 68000, 26);
        Employee e5 = new Employee("Vikram", "Marketing", 52000, 32);

        // System.out.println(
        System.out.println(
                Arrays.asList(e1, e2, e3, e4, e5).stream()
                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(1).findFirst());
    }
}
