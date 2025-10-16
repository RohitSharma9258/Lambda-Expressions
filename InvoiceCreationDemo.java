import java.util.*;
import java.util.stream.*;

class Invoice {
    int transactionId;

    // Constructor
    public Invoice(int transactionId) {
        this.transactionId = transactionId;
    }

    @Override
    public String toString() {
        return "Invoice generated for Transaction ID: " + transactionId;
    }
}

public class InvoiceCreationDemo {
    public static void main(String[] args) {
        List<Integer> transactionIds = Arrays.asList(1001, 1002, 1003, 1004);

        System.out.println("Invoices Generated:");

        // ✅ Using constructor reference Invoice::new
        List<Invoice> invoices = transactionIds.stream()
                                               .map(Invoice::new) // Constructor reference
                                               .collect(Collectors.toList());

        // Print all generated invoices
        invoices.forEach(System.out::println);
    }
}
