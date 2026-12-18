package PracticeProblems.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import PracticeProblems.model.Employee;

/**
 * Topic: Collectors
 * Q06. Find average employee salary by department.
 */
public class Q06_AverageSalaryByDepartment {
    public static void main(String[] args) {
        Employee e1 = new Employee("Amit", "IT", 40000);
        Employee e2 = new Employee("Priya", "HR", 50000);
        Employee e3 = new Employee("Rahul", "IT", 45000);
        Employee e4 = new Employee("Sneha", "HR", 70000);
        Employee e5 = new Employee("Vikash", "Finance", 80000);

        List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5);

        // salary is a double, so use averagingDouble (averagingInt needs an int getter)
        Map<String, Double> avgByDepartment = list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));

        System.out.println(avgByDepartment); // {Finance=80000.0, HR=60000.0, IT=42500.0}
    }
}
