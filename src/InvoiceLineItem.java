public class InvoiceLineItem {
    private final String productName;
    private final int quantity;
    private final double unitPricePurchased; // Price locked at the time of purchase

    public InvoiceLineItem(String productName, int quantity, double unitPricePurchased) {
        this.productName = productName;
        this.quantity = quantity;
        this.unitPricePurchased = unitPricePurchased;
    }

    public double getLineTotal() {
        return quantity * unitPricePurchased;
    }

    public void printLineItem() {
        System.out.printf("%-15s x %-3d @ Rs. %-8.2f = Rs. %-8.2f\n",
                productName, quantity, unitPricePurchased, getLineTotal());
    }
}
