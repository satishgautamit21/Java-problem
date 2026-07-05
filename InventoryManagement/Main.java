package InventoryManagement;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class Item {
        String sku;
        String name;
        int stock;
        double price;
        String category;

        Item(String sku, String name, int stock, double price, String category) {
            this.sku = sku;
            this.name = name;
            this.stock = stock;
            this.price = price;
            this.category = category;
        }

        @Override
        public String toString() {
            return String.format("Item{sku='%s', name='%s', stock=%d, price=%.2f, category='%s'}", sku, name, stock, price, category);
        }
    }

    static class InventoryService {
        private final List<Item> inventory;

        InventoryService(List<Item> inventory) {
            this.inventory = inventory;
        }

        double totalInventoryValue() {
            return inventory.stream().mapToDouble(item -> item.stock * item.price).sum();
        }

        List<Item> lowStockItems() {
            return inventory.stream()
                    .filter((Item item) -> item.stock < 10)
                    .sorted(Comparator.comparingInt((Item item) -> item.stock))
                    .collect(Collectors.toList());
        }

        Map<String, Double> valueByCategory() {
            return inventory.stream()
                    .collect(Collectors.groupingBy(item -> item.category, LinkedHashMap::new,
                            Collectors.summingDouble(item -> item.stock * item.price)));
        }

        List<Item> reorderCandidates() {
            return inventory.stream()
                    .filter((Item item) -> item.stock <= 5)
                    .sorted(Comparator.comparingInt((Item item) -> item.stock))
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        List<Item> inventory = Arrays.asList(
                new Item("LAP-01", "Laptop", 5, 60000, "Electronics"),
                new Item("MOU-02", "Mouse", 20, 800, "Accessories"),
                new Item("KEY-03", "Keyboard", 8, 1500, "Accessories"),
                new Item("MON-04", "Monitor", 3, 12000, "Electronics"),
                new Item("CAM-05", "Webcam", 6, 2500, "Electronics")
        );

        InventoryService service = new InventoryService(inventory);

        System.out.println("Inventory:");
        inventory.forEach(System.out::println);
        System.out.println("\nTotal inventory value: " + service.totalInventoryValue());
        System.out.println("\nValue by category: " + service.valueByCategory());
        System.out.println("\nLow stock items:");
        service.lowStockItems().forEach(System.out::println);
        System.out.println("\nReorder candidates:");
        service.reorderCandidates().forEach(System.out::println);
    }
}
