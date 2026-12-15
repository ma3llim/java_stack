package PracticeProblems.blocks;

public class Employee {
    private String employeId;
    private String name;
    private String department;
    private double salary;
    private int age;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public Employee(String name, String department, double salary, int age) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public Employee(String employeId, String name, String department, double salary, int age) {
        this.employeId = employeId;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public String getEmployeId() {
        return employeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    public void setEmployeId(String employeId) {
        this.employeId = employeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', department='" + department + "', salary=" + salary + ", age=" + age + "}";
    }
}
