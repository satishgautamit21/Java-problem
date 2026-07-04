// Question 12: Find the second highest salary.
// This program finds the second highest salary from a list of employees.
import java.util.*;

public class SecondHighestSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("E101", "Alice", 25, 40000, "IT"),
                new Employee("E102", "Bob", 30, 50000, "HR"),
                new Employee("E103", "Carol", 28, 45000, "IT"),
                new Employee("E104", "Diana", 35, 60000, "Finance")
        );

        double highest = Double.NEGATIVE_INFINITY;
        double secondHighest = Double.NEGATIVE_INFINITY;

        for (Employee emp : employees) {
            double salary = emp.getSalary();
            if (salary > highest) {
                secondHighest = highest;
                highest = salary;
            } else if (salary > secondHighest && salary != highest) {
                secondHighest = salary;
            }
        }

        System.out.println("Second highest salary: " + secondHighest);
    }
}
