// Question 15: Convert List<Employee> to Map<EmployeeId, Employee>.
// This program demonstrates how to build a map of employees using their employee ID as the key.
import java.util.*;

public class EmployeeListToMap {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("E101", "Alice", 25, 40000, "IT"),
                new Employee("E102", "Bob", 30, 50000, "HR"),
                new Employee("E103", "Carol", 28, 45000, "IT")
        );

        Map<String, Employee> employeeMap = new HashMap<>();
        for (Employee emp : employees) {
            employeeMap.put(emp.getEmployeeId(), emp);
        }

        System.out.println("Employee map:");
        employeeMap.forEach((id, emp) -> System.out.println(id + " -> " + emp.getName()));
    }
}
