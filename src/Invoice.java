import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private static int invoiceCounter = 1000;
    private final int invoiceId;
    private final int customerId;
    private final List<InvoiceLineItem> items;
    private final double subTotal;
    private final double discountApplied;
    private final double grandTotal;

    public Invoice(int customerId, List<InvoiceLineItem> items, double discountApplied) {
        this.invoiceId = invoiceCounter++;
        this.customerId = customerId;
        this.items = new ArrayList<>(items); // Defensive copy

        double tempTotal = 0.0;
        for (InvoiceLineItem item : items) {
            tempTotal += item.getLineTotal();
        }
        this.subTotal = tempTotal;
        this.discountApplied = discountApplied;
        this.grandTotal = subTotal - discountApplied;
    }

    public void printInvoice() {
        System.out.println("\n=========================================");
        System.out.println("INVOICE ID: INV-" + invoiceId + " | Customer ID: " + customerId);
        System.out.println("-----------------------------------------");
        for (InvoiceLineItem item : items) {
            item.printLineItem();
        }
        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal : Rs. %.2f\n", subTotal);
        System.out.printf("Discount : Rs. %.2f\n", discountApplied);
        System.out.printf("Total Due: Rs. %.2f\n", grandTotal);
        System.out.println("=========================================\n");
    }
}
