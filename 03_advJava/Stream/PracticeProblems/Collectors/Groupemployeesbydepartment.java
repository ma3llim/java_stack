package PracticeProblems.Collectors;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    String name;
    String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getDepartment() {
        return this.department;
    }

    @Override
    public String toString() {
        return this.name;
    }
}

public class Groupemployeesbydepartment {
    public static void main(String[] args) {
        // List
        Employee e1 = new Employee("Amit", "IT");
        Employee e2 = new Employee("Priya", "HR");
        Employee e3 = new Employee("Rahul", "IT");
        Employee e4 = new Employee("Sneha", "HR");
        Employee e5 = new Employee("Vikash", "Finance");

        List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5);

        Map<String, List<Employee>> departmentList = list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println(departmentList);
    }
}
