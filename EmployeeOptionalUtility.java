import java.util.Optional;

public class EmployeeOptionalUtility {
    public static Optional<Employee> findEmployeeById(String employeeId) {
        if (employeeId == null || employeeId.isBlank()) {
            return Optional.empty();
        }

        Employee[] employees = {
                new Employee("E101", "John", 30, 50000, "IT"),
                new Employee("E102", "Jane", 28, 60000, "HR"),
                new Employee("E103", "Mike", 35, 70000, "Finance")
        };

        for (Employee employee : employees) {
            if (employee != null && employeeId.equals(employee.getEmployeeId())) {
                return Optional.of(employee);
            }
        }

        return Optional.empty();
    }

    public static void main(String[] args) {
        Optional<Employee> employee = findEmployeeById("E102");
        employee.ifPresentOrElse(
                e -> System.out.println("Found employee: " + e),
                () -> System.out.println("Employee not found")
        );
    }
}
