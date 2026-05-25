public class Product {
    private final int id;
    private String name;
    private double price;
    private int stock;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void updateDetails(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void addStock(int amount) {
        this.stock += amount;
    }

    public boolean reduceStock(int amount) {
        if (this.stock >= amount) {
            this.stock -= amount;
            return true;
        }
        return false;
    }

    public void printDetails() {
        System.out.printf("ID: %-4d | %-15s | Price: Rs. %-8.2f | Stock: %-4d\n", id, name, price, stock);
    }
}
