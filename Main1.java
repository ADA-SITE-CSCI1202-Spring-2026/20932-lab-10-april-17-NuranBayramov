import java.util.*;
import java.util.function.Predicate;
public class Main1 {
    public static void main(String[] args) {

        // create list
        List<Product> products = new ArrayList<>();

        // add items
        products.add(new Product("Laptop", 900, true));
        products.add(new Product("Mouse", 20, true));
        products.add(new Product("Keyboard", 45, false));
        products.add(new Product("Headphones", 35, true));
        products.add(new Product("Monitor", 120, true));

        // predicate: affordable and in stock
        Predicate<Product> isAffordable = p -> p.price < 50 && p.inStock;

        // remove items that are NOT affordable or NOT in stock
        products.removeIf(p -> !isAffordable.test(p));

        // print result
        for (Product p : products) {
            System.out.println(p);
        }
    }
}