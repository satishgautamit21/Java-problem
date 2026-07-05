package CSVEmployeeAnalytics;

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
        String location;
        double performanceScore;

        Employee(int id, String name, String department, double salary, String location, double performanceScore) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.location = location;
            this.performanceScore = performanceScore;
        }

        @Override
        public String toString() {
            return String.format("Employee{id=%d, name='%s', department='%s', salary=%.2f, location='%s', performanceScore=%.2f}", id, name, department, salary, location, performanceScore);
        }
    }

    static class EmployeeAnalyticsService {
        private final List<Employee> employees;

        EmployeeAnalyticsService(List<Employee> employees) {
            this.employees = employees;
        }

        double totalSalary() {
            return employees.stream().mapToDouble(e -> e.salary).sum();
        }

        Map<String, Double> salaryByDepartment() {
            return employees.stream()
                    .collect(Collectors.groupingBy(e -> e.department, LinkedHashMap::new,
                            Collectors.summingDouble(e -> e.salary)));
        }

        List<Employee> topPerformers() {
            return employees.stream()
                    .filter((Employee e) -> e.performanceScore >= 4.5)
                    .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
                    .collect(Collectors.toList());
        }

        Map<String, Double> averageSalaryByLocation() {
            return employees.stream()
                    .collect(Collectors.groupingBy(e -> e.location, LinkedHashMap::new,
                            Collectors.averagingDouble(e -> e.salary)));
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "Asha", "IT", 70000, "Pune", 4.8),
                new Employee(102, "Ravi", "IT", 85000, "Bengaluru", 4.6),
                new Employee(103, "Nina", "HR", 62000, "Pune", 4.2),
                new Employee(104, "Mohan", "HR", 68000, "Mumbai", 4.7),
                new Employee(105, "Sara", "Finance", 76000, "Bengaluru", 4.9)
        );

        EmployeeAnalyticsService service = new EmployeeAnalyticsService(employees);

        System.out.println("Employees:");
        employees.forEach(System.out::println);
        System.out.println("\nTotal salary: " + service.totalSalary());
        System.out.println("\nSalary by department: " + service.salaryByDepartment());
        System.out.println("\nTop performers:");
        service.topPerformers().forEach(System.out::println);
        System.out.println("\nAverage salary by location: " + service.averageSalaryByLocation());
    }
}
