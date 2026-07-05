package EmployeeManagementSystem;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class Employee {
        int id;
        String name;
        String department;
        double salary;
        int rating;
        int yearsOfService;

        Employee(int id, String name, String department, double salary, int rating, int yearsOfService) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.rating = rating;
            this.yearsOfService = yearsOfService;
        }

        @Override
        public String toString() {
            return String.format("Employee{id=%d, name='%s', department='%s', salary=%.2f, rating=%d, yearsOfService=%d}", id, name, department, salary, rating, yearsOfService);
        }
    }

    static class EmployeeService {
        private final List<Employee> employees;

        EmployeeService(List<Employee> employees) {
            this.employees = employees;
        }

        double averageSalary() {
            return employees.stream().mapToDouble(e -> e.salary).average().orElse(0);
        }

        Map<String, Double> salaryByDepartment() {
            return employees.stream()
                    .collect(Collectors.groupingBy(e -> e.department, LinkedHashMap::new,
                            Collectors.summingDouble(e -> e.salary)));
        }

        List<Employee> topPerformers() {
            return employees.stream()
                    .filter((Employee e) -> e.rating >= 4)
                    .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
                    .collect(Collectors.toList());
        }

        List<Employee> longServingEmployees(int minYears) {
            return employees.stream()
                    .filter((Employee e) -> e.yearsOfService >= minYears)
                    .sorted(Comparator.comparingInt((Employee e) -> e.yearsOfService).reversed())
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Arjun", "IT", 75000, 5, 6),
                new Employee(2, "Meera", "HR", 65000, 4, 4),
                new Employee(3, "Ravi", "IT", 90000, 4, 8),
                new Employee(4, "Nisha", "Finance", 80000, 5, 10),
                new Employee(5, "Kiran", "HR", 70000, 3, 2),
                new Employee(6, "Suma", "IT", 82000, 4, 7)
        );

        EmployeeService service = new EmployeeService(employees);

        System.out.println("All employees:");
        employees.forEach(System.out::println);
        System.out.println("\nAverage salary: " + service.averageSalary());
        System.out.println("\nSalary by department: " + service.salaryByDepartment());
        System.out.println("\nTop performers:");
        service.topPerformers().forEach(System.out::println);
        System.out.println("\nLong serving employees (>=5 years):");
        service.longServingEmployees(5).forEach(System.out::println);
    }
}
