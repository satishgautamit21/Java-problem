// Question 14: Merge two employee lists.
// This program combines two employee lists into a single list.
import java.util.*;

public class MergeEmployeeLists {
    public static void main(String[] args) {
        List<Employee> list1 = Arrays.asList(
                new Employee("E101", "Alice", 25, 40000, "IT"),
                new Employee("E102", "Bob", 30, 50000, "HR")
        );

        List<Employee> list2 = Arrays.asList(
                new Employee("E103", "Carol", 28, 45000, "IT"),
                new Employee("E104", "Diana", 35, 60000, "Finance")
        );

        List<Employee> merged = new ArrayList<>();
        merged.addAll(list1);
        merged.addAll(list2);

        System.out.println("Merged employee list:");
        merged.forEach(System.out::println);
    }
}
