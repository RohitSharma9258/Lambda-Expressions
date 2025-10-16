import java.util.*;

class Product {
    String name;
    double price;
    double rating;
    double discount;

    public Product(String name, double price, double rating, double discount) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.discount = discount;
    }

    @Override
    public String toString() {
        return name + " | Price: " + price + " | Rating: " + rating + " | Discount: " + discount + "%";
    }
}

public class CustomSortingDemo {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Shoes", 2500, 4.3, 15),
            new Product("Watch", 3500, 4.8, 10),
            new Product("Bag", 1800, 4.1, 25),
            new Product("Headphones", 1500, 4.6, 30)
        );

        Scanner sc = new Scanner(System.in);
        System.out.println("Sort by: 1) Price  2) Rating  3) Discount");
        int choice = sc.nextInt();

        // ✅ Using Lambda with Comparator
        switch (choice) {
            case 1:
                products.sort(Comparator.comparing(p -> p.price));
                System.out.println("\nSorted by Price (Low to High):");
                break;
            case 2:
                products.sort((p1, p2) -> Double.compare(p2.rating, p1.rating));
                System.out.println("\nSorted by Rating (High to Low):");
                break;
            case 3:
                products.sort((p1, p2) -> Double.compare(p2.discount, p1.discount));
                System.out.println("\nSorted by Discount (High to Low):");
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        // Display sorted products
        products.forEach(System.out::println);
        sc.close();
    }
}
