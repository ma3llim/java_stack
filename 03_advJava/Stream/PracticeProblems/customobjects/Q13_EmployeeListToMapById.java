package PracticeProblems.customobjects;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

import PracticeProblems.model.Employee;

/**
 * Topic: Custom Objects (Employee)
 * Q13. Convert employee List into a Map using employee ID.
 */
public class Q13_EmployeeListToMapById {
    public static void main(String[] args) {
        Employee e1 = new Employee("101", "Rahul", "IT", 60000, 25);
        Employee e2 = new Employee("102", "Priya", "HR", 45000, 28);
        Employee e3 = new Employee("103", "Amit", "Finance", 75000, 30);
        Employee e4 = new Employee("104", "Sneha", "IT", 68000, 26);
        Employee e5 = new Employee("105", "Vikram", "Marketing", 52000, 32);

        Map<String, Employee> empMap = Arrays.asList(e1, e2, e3, e4, e5).stream().collect(
                Collectors.toMap(Employee::getEmployeeId, e -> e));

        System.out.println(empMap);
    }
}
