package OrderManagement;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class Order {
        int id;
        String customer;
        String status;
        double amount;
        String priority;

        Order(int id, String customer, String status, double amount, String priority) {
            this.id = id;
            this.customer = customer;
            this.status = status;
            this.amount = amount;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return String.format("Order{id=%d, customer='%s', status='%s', amount=%.2f, priority='%s'}", id, customer, status, amount, priority);
        }
    }

    static class OrderService {
        private final List<Order> orders;

        OrderService(List<Order> orders) {
            this.orders = orders;
        }

        double totalRevenue() {
            return orders.stream().mapToDouble(o -> o.amount).sum();
        }

        Map<String, Long> statusSummary() {
            return orders.stream()
                    .collect(Collectors.groupingBy(o -> o.status, LinkedHashMap::new, Collectors.counting()));
        }

        List<Order> highPriorityPendingOrders() {
            return orders.stream()
                    .filter((Order o) -> o.status.equals("Pending") && o.priority.equals("High"))
                    .sorted(Comparator.comparingDouble((Order o) -> o.amount).reversed())
                    .collect(Collectors.toList());
        }

        Map<String, Double> revenueByCustomer() {
            return orders.stream()
                    .collect(Collectors.groupingBy(o -> o.customer, LinkedHashMap::new,
                            Collectors.summingDouble(o -> o.amount)));
        }
    }

    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(101, "Asha", "Pending", 1200, "High"),
                new Order(102, "Rohan", "Delivered", 2200, "Medium"),
                new Order(103, "Asha", "Delivered", 1500, "High"),
                new Order(104, "Mina", "Pending", 900, "Low"),
                new Order(105, "Asha", "Pending", 1800, "High")
        );

        OrderService service = new OrderService(orders);

        System.out.println("Orders:");
        orders.forEach(System.out::println);
        System.out.println("\nTotal revenue: " + service.totalRevenue());
        System.out.println("\nStatus summary: " + service.statusSummary());
        System.out.println("\nRevenue by customer: " + service.revenueByCustomer());
        System.out.println("\nHigh priority pending orders:");
        service.highPriorityPendingOrders().forEach(System.out::println);
    }
}
