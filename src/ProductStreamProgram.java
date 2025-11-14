import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductStreamProgram {

    // Inner Product class in the same file
    static class Product {
        private String name;
        private double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return name + " - ₱" + price;
        }
    }

    public static void main(String[] args) {

        // Create ArrayList of products
        List<Product> products = new ArrayList<>();
        products.add(new Product("Pencil", 10.00));
        products.add(new Product("Notebook", 55.00));
        products.add(new Product("Backpack", 120.00));
        products.add(new Product("Mouse", 45.00));
        products.add(new Product("Headphones", 75.00));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter price threshold (example: 50): ");
        double threshold = Double.parseDouble(scanner.nextLine().trim());

        System.out.println("\nProducts more expensive than ₱" + threshold + ":");

        // Stream + filter + count
        long count = products.stream()
                .filter(p -> p.getPrice() > threshold)
                .peek(p -> System.out.println(" - " + p))
                .count();

        System.out.println("\nTotal expensive products found: " + count);

        scanner.close();
    }
}