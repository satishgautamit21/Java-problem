import java.util.Optional;

public class AvoidNullPointerException {
    public static void main(String[] args) {
        String name = null;

        Optional<String> optionalName = Optional.ofNullable(name);
        String safeName = optionalName.orElse("Unknown");

        System.out.println("Name: " + safeName);

        Optional<String> greeting = optionalName.map(String::toUpperCase);
        System.out.println("Greeting: " + greeting.orElse("No name provided"));
    }
}
