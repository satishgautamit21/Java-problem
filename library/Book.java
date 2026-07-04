/*
  Design a Library system (Book + Library classes).
*/

public class Book {

    private final int id;
    private final String title;
    private final String author;
    private boolean available;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrow() {
        if (!available) {
            throw new IllegalStateException("Book already borrowed");
        }
        available = false;
    }

    public void returnBook() {
        available = true;
    }

    @Override
    public String toString() {
        return String.format(
                "Book{id=%d, title='%s', author='%s', available=%s}",
                id, title, author, available);
    }
}