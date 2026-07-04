// This program demonstrates calculating the total salary of employees using streams.
import java.util.ArrayList;
import java.util.List;

public class CalculateTotalSalary {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        double totalSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        System.out.println("Total salary: " + totalSalary);
    }
}
