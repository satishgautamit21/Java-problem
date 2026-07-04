// This program demonstrates logging employees using a Consumer.
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerLogging {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        Consumer<Employee> logger = employee -> System.out.println("Logging employee: " + employee.getName());
        employees.stream().forEach(logger);
    }
}
