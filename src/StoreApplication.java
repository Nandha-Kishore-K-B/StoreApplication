import java.util.Scanner;

public class StoreApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryService inventory = new InventoryService();
        ECommerceEngine store = new ECommerceEngine(inventory);

        inventory.addProduct("Laptop", 50000.0, 10);
        inventory.addProduct("Mouse", 500.0, 50);

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Admin Portal");
            System.out.println("2. Customer Portal");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            String mainChoice = sc.nextLine();

            switch (mainChoice) {
                case "1":
                    adminMenu(sc, inventory);
                    break;
                case "2":
                    customerMenu(sc, store, inventory);
                    break;
                case "3":
                    System.out.println("Exiting application...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private static void adminMenu(Scanner sc, InventoryService inventory) {
        while (true) {
            System.out.println("\n-- ADMIN --\n1. Add Product\n2. Update Price\n3. View Catalog\n4. Back");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print("Stock: ");
                    int stock = Integer.parseInt(sc.nextLine());
                    inventory.addProduct(name, price, stock);
                    break;
                }
                case "2": {
                    System.out.print("Product ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("New Name: ");
                    String name = sc.nextLine();
                    System.out.print("New Price: ");
                    double price = Double.parseDouble(sc.nextLine());
                    inventory.updateProduct(id, name, price);
                    break;
                }
                case "3":
                    inventory.displayCatalog();
                    break;
                case "4":
                    System.out.println("Exiting");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private static void customerMenu(Scanner sc, ECommerceEngine store, InventoryService inventory) {
        System.out.print("Enter your Customer ID (e.g., 101): ");
        int customerId = Integer.parseInt(sc.nextLine());

        while (true) {
            System.out.println("\n-- CUSTOMER " + customerId + " --");
            System.out.println("1. View Products\n2. Add to Cart\n3. Checkout\n4. View Past Invoices\n5. Back");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    inventory.displayCatalog();
                    break;
                case "2":
                    System.out.print("Product ID: ");
                    int pId = Integer.parseInt(sc.nextLine());
                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());
                    store.addToCart(customerId, pId, qty);
                    break;
                case "3":
                    System.out.println("Select Discount Rule: \n1. NONE \n2. 10% FESTIVAL OFF \n3. FLAT RS.500 OFF (Min 2000)");
                    System.out.print("Choice: ");
                    String ruleChoice = sc.nextLine();

                    DiscountRule rule;
                    switch (ruleChoice) {
                        case "2":
                            rule = DiscountRule.FESTIVAL_10_PERCENT;
                            break;
                        case "3":
                            rule = DiscountRule.FLAT_500_OFF;
                            break;
                        case "1":
                        default:
                            rule = DiscountRule.NONE;
                            break;
                    }

                    store.checkout(customerId, rule);
                    break;
                case "4":
                    store.viewInvoices(customerId);
                    break;
                case "5":
                    return; // Exits the customerMenu method, returning to main
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}