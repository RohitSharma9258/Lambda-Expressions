import java.util.*;

public class EmployeeNameUppercaseDemo {
    public static void main(String[] args) {
        List<String> employees = Arrays.asList("Amit", "Neha", "Rohan", "Priya", "Karan");

        System.out.println("Employee Names in Uppercase:");

        // ✅ Using method reference String::toUpperCase in a stream
        employees.stream()
                 .map(String::toUpperCase)   // converts each name to uppercase
                 .forEach(System.out::println); // prints each name
    }
}
