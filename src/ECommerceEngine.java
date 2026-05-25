import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ECommerceEngine {
    private final InventoryService inventory;
    private final Map<Integer, Map<Integer, Integer>> customerCarts = new HashMap<>();
    private final Map<Integer, List<Invoice>> customerInvoices = new HashMap<>();

    public ECommerceEngine(InventoryService inventory) {
        this.inventory = inventory;
    }

    public void addToCart(int customerId, int productId, int quantity) {
        Product p = inventory.getProduct(productId);
        if (p == null) {
            System.out.println("Invalid Product ID.");
            return;
        }

        Map<Integer, Integer> cart = customerCarts.computeIfAbsent(customerId, k -> new HashMap<>());
        int currentQty = cart.getOrDefault(productId, 0);

        if (p.getStock() < currentQty + quantity) {
            System.out.println("Insufficient stock! Available: " + p.getStock());
            return;
        }

        cart.put(productId, currentQty + quantity);
        System.out.println("Added to cart.");
    }

    public void checkout(int customerId, DiscountRule discountRule) {
        Map<Integer, Integer> cart = customerCarts.get(customerId);
        if (cart == null || cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        List<InvoiceLineItem> invoiceItems = new ArrayList<>();
        double subtotal = 0.0;

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product p = inventory.getProduct(entry.getKey());
            int requestedQty = entry.getValue();

            if (!p.reduceStock(requestedQty)) {
                System.out.println("Checkout Failed: '" + p.getName() + "' does not have enough stock anymore.");
                return;
            }

            invoiceItems.add(new InvoiceLineItem(p.getName(), requestedQty, p.getPrice()));
            subtotal += (requestedQty * p.getPrice());
        }

        double discountAmount = discountRule.calculateDiscount(subtotal);

        Invoice invoice = new Invoice(customerId, invoiceItems, discountAmount);

        customerInvoices.computeIfAbsent(customerId, k -> new ArrayList<>()).add(invoice);

        cart.clear();

        System.out.println("\nCheckout Successful!");
        invoice.printInvoice();
    }

    public void viewInvoices(int customerId) {
        List<Invoice> history = customerInvoices.get(customerId);
        if (history == null || history.isEmpty()) {
            System.out.println("No past invoices found for Customer " + customerId);
            return;
        }
        for (Invoice inv : history) {
            inv.printInvoice();
        }
    }
}
