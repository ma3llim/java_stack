package PracticeProblems.Collectors;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import PracticeProblems.blocks.Employee;

public class Findthehighestsalaryineachdepartment {
    public static void main(String[] args) {
        // List
        Employee e1 = new Employee("Amit", "IT", 400);
        Employee e2 = new Employee("Priya", "HR", 500);
        Employee e3 = new Employee("Rahul", "IT", 400);
        Employee e4 = new Employee("Sneha", "HR", 700);
        Employee e5 = new Employee("Vikash", "Finance", 800);

        List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5);

        System.out.println(list.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.maxBy(Comparator.comparingInt(Employee::getSalary)))));
    }

}
