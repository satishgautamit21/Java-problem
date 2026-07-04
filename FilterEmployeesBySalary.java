// This program demonstrates filtering employees by salary using streams and lambda expressions.
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FilterEmployeesBySalary {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        List<Employee> filtered = employees.stream()
                .filter(employee -> employee.getSalary() > 45000)
                .collect(Collectors.toList());

        System.out.println("Employees with salary > 45000:");
        filtered.forEach(System.out::println);
    }
}
