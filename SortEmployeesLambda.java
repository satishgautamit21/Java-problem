// This program demonstrates sorting employees using a lambda expression.
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SortEmployeesLambda {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        List<Employee> sortedEmployees = employees.stream()
                .sorted((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()))
                .collect(Collectors.toList());

        System.out.println("Employees sorted by salary:");
        sortedEmployees.forEach(System.out::println);
    }
}
