// This program demonstrates generating random employee objects using a Supplier.
import java.util.Random;
import java.util.function.Supplier;

public class SupplierRandomEmployees {
    public static void main(String[] args) {
        Random random = new Random();
        Supplier<Employee> randomEmployeeSupplier = () -> new Employee(
                "E" + (100 + random.nextInt(900)),
                "Random" + random.nextInt(1000),
                20 + random.nextInt(40),
                30000 + random.nextInt(50000),
                random.nextBoolean() ? "IT" : "HR"
        );

        Employee generatedEmployee = randomEmployeeSupplier.get();
        System.out.println(generatedEmployee);
    }
}
