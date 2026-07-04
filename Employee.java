/*
    Create an immutable Employee class.
*/
public class Employee {
    private final String employeeId;
    private final String name;
    private final int age;
    private final double salary;
    private final String department;

    public Employee(String name, int age, double salary) {
        this("EMP-000", name, age, salary, "Unknown");
    }

    public Employee(String employeeId, String name, int age, double salary, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.department = department;
    }

    public String getEmployeeId() {
        return this.employeeId;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public double getSalary() {
        return this.salary;
    }

    public String getDepartment() {
        return this.department;
    }

    @Override
    public String toString() {
        return employeeId + " | " + name + " | Age: " + age + " | Salary: " + salary + " | Dept: " + department;
    }

    public static void main(String[] args) {
        Employee employee1 = new Employee("E101", "John", 30, 50000, "IT");
        Employee employee2 = new Employee("E102", "Jane", 28, 60000, "HR");

        System.out.println("Employee 1: " + employee1);
        System.out.println("Employee 2: " + employee2);
    }
}