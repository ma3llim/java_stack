package PracticeProblems.collectors;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import PracticeProblems.model.Employee;

/**
 * Topic: Collectors
 * Q07. Find the highest salary in each department.
 */
public class Q07_HighestSalaryByDepartment {
    public static void main(String[] args) {
        Employee e1 = new Employee("Amit", "IT", 40000);
        Employee e2 = new Employee("Priya", "HR", 50000);
        Employee e3 = new Employee("Rahul", "IT", 45000);
        Employee e4 = new Employee("Sneha", "HR", 70000);
        Employee e5 = new Employee("Vikash", "Finance", 80000);

        List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5);

        // maxBy() returns Optional<Employee> per group
        Map<String, Optional<Employee>> topByDepartment = list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println(topByDepartment);

        // Only the highest salary value per department (no Optional)
        Map<String, Double> highestSalary = list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                emp -> emp.get().getSalary())));
        System.out.println(highestSalary); // {Finance=80000.0, HR=70000.0, IT=45000.0}
    }
}
