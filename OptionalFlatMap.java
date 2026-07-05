import java.util.Optional;

public class OptionalFlatMap {
    public static void main(String[] args) {
        Employee employee = new Employee("E102", "Jane", 28, 60000, "HR");

        Optional<Employee> optionalEmployee = Optional.ofNullable(employee);
        Optional<String> department = optionalEmployee.flatMap(OptionalFlatMap::findDepartment);

        System.out.println("Department: " + department.orElse("No department"));
    }

    private static Optional<String> findDepartment(Employee employee) {
        if (employee == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(employee.getDepartment());
    }
}
