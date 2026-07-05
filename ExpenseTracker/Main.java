package ExpenseTracker;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class Expense {
        String category;
        String description;
        double amount;
        String paymentMethod;

        Expense(String category, String description, double amount, String paymentMethod) {
            this.category = category;
            this.description = description;
            this.amount = amount;
            this.paymentMethod = paymentMethod;
        }

        @Override
        public String toString() {
            return String.format("Expense{category='%s', description='%s', amount=%.2f, paymentMethod='%s'}", category, description, amount, paymentMethod);
        }
    }

    static class ExpenseService {
        private final List<Expense> expenses;

        ExpenseService(List<Expense> expenses) {
            this.expenses = expenses;
        }

        double total() {
            return expenses.stream().mapToDouble(e -> e.amount).sum();
        }

        Map<String, Double> totalsByCategory() {
            return expenses.stream()
                    .collect(Collectors.groupingBy(e -> e.category, LinkedHashMap::new, Collectors.summingDouble(e -> e.amount)));
        }

        List<Expense> topExpenses() {
            return expenses.stream()
                    .sorted(Comparator.comparingDouble((Expense e) -> e.amount).reversed())
                    .limit(3)
                    .collect(Collectors.toList());
        }

        Map<String, Long> paymentMethodSummary() {
            return expenses.stream()
                    .collect(Collectors.groupingBy(e -> e.paymentMethod, Collectors.counting()));
        }
    }

    public static void main(String[] args) {
        List<Expense> expenses = Arrays.asList(
                new Expense("Food", "Lunch", 250, "Card"),
                new Expense("Travel", "Metro", 80, "Cash"),
                new Expense("Food", "Dinner", 320, "UPI"),
                new Expense("Shopping", "Groceries", 500, "Card"),
                new Expense("Travel", "Taxi", 180, "UPI"),
                new Expense("Utilities", "Electricity", 650, "Card")
        );

        ExpenseService service = new ExpenseService(expenses);

        System.out.println("Expenses:");
        expenses.forEach(System.out::println);
        System.out.println("\nTotal expense: " + service.total());
        System.out.println("\nTotals by category: " + service.totalsByCategory());
        System.out.println("\nTop expenses:");
        service.topExpenses().forEach(System.out::println);
        System.out.println("\nPayment method summary: " + service.paymentMethodSummary());
    }
}
