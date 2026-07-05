import java.util.Optional;

public class OptionalMap {
    public static void main(String[] args) {
        Employee employee = new Employee("E101", "John", 30, 50000, "IT");

        Optional<Employee> optionalEmployee = Optional.ofNullable(employee);
        String department = optionalEmployee
                .map(Employee::getDepartment)
                .map(String::toUpperCase)
                .orElse("No department");

        System.out.println("Department: " + department);

        Optional<Employee> emptyEmployee = Optional.ofNullable(null);
        String fallbackDepartment = emptyEmployee
                .map(Employee::getDepartment)
                .map(String::toUpperCase)
                .orElse("No department");

        System.out.println("Fallback Department: " + fallbackDepartment);
    }
}
