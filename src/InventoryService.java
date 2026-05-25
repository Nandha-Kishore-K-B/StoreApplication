import java.util.HashMap;
import java.util.Map;

public class InventoryService {
    private final Map<Integer, Product> catalog = new HashMap<>();
    private int nextProductId = 1;

    public Product getProduct(int id) { return catalog.get(id); }

    public void addProduct(String name, double price, int stock) {
        Product p = new Product(nextProductId++, name, price, stock);
        catalog.put(p.getId(), p);
        System.out.println("Product added successfully.");
    }

    public void updateProduct(int id, String name, double price) {
        Product p = catalog.get(id);
        if (p != null) {
            p.updateDetails(name, price);
            System.out.println("Product updated.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public void addStock(int id, int amount) {
        Product p = catalog.get(id);
        if (p != null) {
            p.addStock(amount);
            System.out.println("Stock added.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public void displayCatalog() {
        System.out.println("\n--- Product Catalog ---");
        for (Product p : catalog.values()) {
            p.printDetails();
        }
        System.out.println("-----------------------");
    }
}
