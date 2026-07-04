// This program demonstrates basic library operations such as adding, borrowing, and returning books.
public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new Book(1, "Effective Java", "Joshua Bloch"));
        library.addBook(new Book(2, "Clean Code", "Robert Martin"));
        library.addBook(new Book(3, "Clean Architecture", "Robert Martin"));

        System.out.println("All Books");
        library.displayBooks();

        System.out.println();

        library.borrowBook(2);

        System.out.println("After Borrowing");
        library.displayBooks();

        System.out.println();

        System.out.println("Books by Robert Martin");

        library.findBooksByAuthor("Robert Martin")
                .forEach(System.out::println);

        System.out.println();

        library.returnBook(2);

        System.out.println("After Returning");
        library.displayBooks();
    }
}
