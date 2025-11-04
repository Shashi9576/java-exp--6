import java.util.*;
import java.util.stream.*;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("Product{name='%s', price=%.2f, category='%s'}", name, price, category);
    }

    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 80000, "Electronics"),
            new Product("Phone", 50000, "Electronics"),
            new Product("TV", 60000, "Electronics"),
            new Product("Chair", 3000, "Furniture"),
            new Product("Table", 7000, "Furniture"),
            new Product("Sofa", 15000, "Furniture")
        );

        System.out.println("Group by category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> System.out.println(cat + " => " + list));

        System.out.println("\nMost expensive product per category:");
        Map<String, Optional<Product>> expensive = products.stream()
                .collect(Collectors.groupingBy(p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))));
        expensive.forEach((cat, prod) -> System.out.println(cat + " => " + prod.get()));

        System.out.println("\nAverage price per category:");
        Map<String, Double> avgPrice = products.stream()
                .collect(Collectors.groupingBy(p -> p.category,
                        Collectors.averagingDouble(p -> p.price)));
        avgPrice.forEach((cat, avg) -> System.out.println(cat + " => " + avg));
    }
}
