// Question 11: Remove duplicate employees based on ID.
// This program removes duplicate employees while preserving the first occurrence of each ID.
import java.util.*;

public class RemoveDuplicateEmployees {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("E101", "Alice", 25, 40000, "IT"),
                new Employee("E101", "Alice", 25, 40000, "IT"),
                new Employee("E102", "Bob", 30, 50000, "HR"),
                new Employee("E103", "Carol", 28, 45000, "IT")
        );

        LinkedHashMap<String, Employee> uniqueById = new LinkedHashMap<>();
        for (Employee emp : employees) {
            uniqueById.putIfAbsent(emp.getEmployeeId(), emp);
        }

        System.out.println("Unique employees by ID:");
        uniqueById.values().forEach(System.out::println);
    }
}
