package LibraryManagement;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class Book {
        String isbn;
        String title;
        String author;
        String genre;
        boolean available;
        int borrowCount;

        Book(String isbn, String title, String author, String genre, boolean available, int borrowCount) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.available = available;
            this.borrowCount = borrowCount;
        }

        @Override
        public String toString() {
            return String.format("Book{isbn='%s', title='%s', author='%s', genre='%s', available=%s, borrowCount=%d}", isbn, title, author, genre, available, borrowCount);
        }
    }

    static class LibraryService {
        private final List<Book> books;

        LibraryService(List<Book> books) {
            this.books = books;
        }

        List<Book> availableBooks() {
            return books.stream()
                    .filter(book -> book.available)
                    .sorted(Comparator.comparing(book -> book.title))
                    .collect(Collectors.toList());
        }

        List<Book> popularBooks(int minBorrows) {
            return books.stream()
                    .filter((Book book) -> book.borrowCount >= minBorrows)
                    .sorted(Comparator.comparingInt((Book book) -> book.borrowCount).reversed())
                    .collect(Collectors.toList());
        }

        Map<String, Long> booksByGenre() {
            return books.stream()
                    .collect(Collectors.groupingBy(book -> book.genre, LinkedHashMap::new, Collectors.counting()));
        }

        Map<String, Long> availableBooksByGenre() {
            return books.stream()
                    .filter(book -> book.available)
                    .collect(Collectors.groupingBy(book -> book.genre, LinkedHashMap::new, Collectors.counting()));
        }
    }

    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
                new Book("B001", "Java Basics", "Alice", "Programming", true, 12),
                new Book("B002", "Streams", "Bob", "Programming", false, 8),
                new Book("B003", "Design Patterns", "Alice", "Architecture", true, 15),
                new Book("B004", "Algorithms", "Charlie", "Programming", true, 10),
                new Book("B005", "History of Computing", "Dina", "History", true, 5)
        );

        LibraryService service = new LibraryService(books);

        System.out.println("Books:");
        books.forEach(System.out::println);
        System.out.println("\nAvailable books:");
        service.availableBooks().forEach(System.out::println);
        System.out.println("\nPopular books (>=10 borrows):");
        service.popularBooks(10).forEach(System.out::println);
        System.out.println("\nBooks by genre: " + service.booksByGenre());
        System.out.println("\nAvailable books by genre: " + service.availableBooksByGenre());
    }
}
