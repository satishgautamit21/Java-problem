// Question 19: Find employees common in two lists.
// This program finds employees that appear in both employee lists.
import java.util.*;

public class FindCommonEmployees {
    public static void main(String[] args) {
        List<Employee> list1 = Arrays.asList(
                new Employee("E101", "Alice", 25, 40000, "IT"),
                new Employee("E102", "Bob", 30, 50000, "HR"),
                new Employee("E103", "Carol", 28, 45000, "IT")
        );

        List<Employee> list2 = Arrays.asList(
                new Employee("E102", "Bob", 30, 50000, "HR"),
                new Employee("E104", "Diana", 35, 60000, "Finance")
        );

        Set<String> idsInList2 = new HashSet<>();
        for (Employee emp : list2) {
            idsInList2.add(emp.getEmployeeId());
        }

        List<Employee> common = new ArrayList<>();
        for (Employee emp : list1) {
            if (idsInList2.contains(emp.getEmployeeId())) {
                common.add(emp);
            }
        }

        System.out.println("Common employees:");
        common.forEach(System.out::println);
    }
}
