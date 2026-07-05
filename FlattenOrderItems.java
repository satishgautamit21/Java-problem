import java.util.Arrays;
import java.util.List;

public class FlattenOrderItems {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order("O1", Arrays.asList(new Item("Laptop"), new Item("Mouse"))),
                new Order("O2", Arrays.asList(new Item("Keyboard"), new Item("Monitor")))
        );

        List<Item> allItems = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .toList();

        System.out.println("Flattened items:");
        allItems.forEach(item -> System.out.println("- " + item.getName()));
    }

    static class Order {
        private String orderId;
        private List<Item> items;

        public Order(String orderId, List<Item> items) {
            this.orderId = orderId;
            this.items = items;
        }

        public List<Item> getItems() {
            return items;
        }
    }

    static class Item {
        private String name;

        public Item(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
}
