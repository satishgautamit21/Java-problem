import java.util.Arrays;
import java.util.List;

public class PaginationExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        int pageSize = 3;
        int skip = 3;

        List<Integer> paginated = numbers.stream()
                .skip(skip)
                .limit(pageSize)
                .toList();

        System.out.println("Page items: " + paginated);
    }
}
