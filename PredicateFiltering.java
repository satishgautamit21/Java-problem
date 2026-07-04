// This program demonstrates filtering employees using a Predicate.
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PredicateFiltering {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        Predicate<Employee> salaryPredicate = employee -> employee.getSalary() > 45000;

        System.out.println("Employees filtered using Predicate:");
        employees.stream()
                .filter(salaryPredicate)
                .forEach(System.out::println);
    }
}
