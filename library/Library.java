// This program demonstrates a simple library management system using books and a library collection.
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

public class Library {

    private final Map<Integer, Book> books = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getId(), book);
    }

    public void removeBook(int id) {
        books.remove(id);
    }

    public Optional<Book> findBookById(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public List<Book> findBooksByAuthor(String author) {
        return books.values()
                .stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public void borrowBook(int id) {
        Book book = books.get(id);

        if (book == null) {
            throw new NoSuchElementException("Book not found");
        }

        book.borrow();
    }

    public void returnBook(int id) {
        Book book = books.get(id);

        if (book == null) {
            throw new NoSuchElementException("Book not found");
        }

        book.returnBook();
    }

    public void displayBooks() {
        books.values().forEach(System.out::println);
    }
}
