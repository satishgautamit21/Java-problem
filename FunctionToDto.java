// This program demonstrates converting employees into DTO objects using a Function.
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FunctionToDto {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        Function<Employee, EmployeeDTO> toDto = employee -> new EmployeeDTO(
                employee.getEmployeeId(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary()
        );

        employees.stream()
                .map(toDto)
                .forEach(System.out::println);
    }

    static class EmployeeDTO {
        private final String employeeId;
        private final String name;
        private final String department;
        private final double salary;

        public EmployeeDTO(String employeeId, String name, String department, double salary) {
            this.employeeId = employeeId;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "EmployeeDTO{" +
                    "employeeId='" + employeeId + '\'' +
                    ", name='" + name + '\'' +
                    ", department='" + department + '\'' +
                    ", salary=" + salary +
                    '}';
        }
    }
}
