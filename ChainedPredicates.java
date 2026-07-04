// This program demonstrates combining multiple predicates to filter employees.
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ChainedPredicates {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        Predicate<Employee> salaryPredicate = employee -> employee.getSalary() > 45000;
        Predicate<Employee> departmentPredicate = employee -> employee.getDepartment().equals("IT");
        Predicate<Employee> combinedPredicate = salaryPredicate.and(departmentPredicate);

        System.out.println("Employees filtered using chained Predicates:");
        employees.stream()
                .filter(combinedPredicate)
                .forEach(System.out::println);
    }
}
