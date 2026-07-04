// This program demonstrates using a custom functional interface to evaluate employee salary conditions.
import java.util.ArrayList;
import java.util.List;

public class CustomFunctionalInterface {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E101", "Alice", 25, 40000, "IT"));
        employees.add(new Employee("E102", "Bob", 30, 50000, "HR"));
        employees.add(new Employee("E103", "Carol", 28, 45000, "IT"));
        employees.add(new Employee("E104", "Diana", 35, 60000, "Finance"));

        SalaryEvaluator evaluator = employee -> employee.getSalary() >= 50000;

        System.out.println("Employees with salary >= 50000:");
        employees.stream()
                .filter(evaluator::evaluate)
                .forEach(System.out::println);
    }

    @FunctionalInterface
    interface SalaryEvaluator {
        boolean evaluate(Employee employee);
    }
}
