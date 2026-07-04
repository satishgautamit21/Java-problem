// Question 18: Sort employees by salary, then name.
// This program sorts employees by salary and then by name.
import java.util.*;

public class SortEmployees {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("E101", "Alice", 25, 40000, "IT"),
                new Employee("E102", "Bob", 30, 50000, "HR"),
                new Employee("E103", "Carol", 28, 45000, "IT"),
                new Employee("E104", "Diana", 35, 60000, "Finance")
        );

        employees.sort(Comparator
                .comparingDouble(Employee::getSalary)
                .thenComparing(Employee::getName));

        System.out.println("Employees sorted by salary and name:");
        employees.forEach(System.out::println);
    }
}
