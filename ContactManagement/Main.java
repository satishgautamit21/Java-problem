package ContactManagement;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class Contact {
        String name;
        String phone;
        String email;
        String city;
        List<String> tags;

        Contact(String name, String phone, String email, String city, List<String> tags) {
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.city = city;
            this.tags = tags;
        }

        @Override
        public String toString() {
            return String.format("Contact{name='%s', phone='%s', email='%s', city='%s', tags=%s}", name, phone, email, city, tags);
        }
    }

    static class ContactService {
        private final List<Contact> contacts;

        ContactService(List<Contact> contacts) {
            this.contacts = contacts;
        }

        List<Contact> byCity(String city) {
            return contacts.stream()
                    .filter(c -> c.city.equalsIgnoreCase(city))
                    .collect(Collectors.toList());
        }

        Map<String, Long> contactsByCity() {
            return contacts.stream()
                    .collect(Collectors.groupingBy(c -> c.city, LinkedHashMap::new, Collectors.counting()));
        }

        Map<String, Long> contactsByInitial() {
            return contacts.stream()
                    .collect(Collectors.groupingBy(c -> c.name.substring(0, 1).toUpperCase(), Collectors.counting()));
        }

        List<Contact> byTag(String tag) {
            return contacts.stream()
                    .filter(c -> c.tags.contains(tag))
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        List<Contact> contacts = Arrays.asList(
                new Contact("Ankit", "99999", "ankit@example.com", "Pune", Arrays.asList("work", "family")),
                new Contact("Bharat", "88888", "bharat@example.com", "Mumbai", Arrays.asList("friend")),
                new Contact("Chetan", "77777", "chetan@example.com", "Pune", Arrays.asList("work")),
                new Contact("Deepa", "66666", "deepa@example.com", "Delhi", Arrays.asList("family", "vip"))
        );

        ContactService service = new ContactService(contacts);

        System.out.println("All contacts:");
        contacts.forEach(System.out::println);
        System.out.println("\nContacts in Pune:");
        service.byCity("Pune").forEach(System.out::println);
        System.out.println("\nContacts by city: " + service.contactsByCity());
        System.out.println("\nContacts by initial: " + service.contactsByInitial());
        System.out.println("\nContacts tagged as work:");
        service.byTag("work").forEach(System.out::println);
    }
}
