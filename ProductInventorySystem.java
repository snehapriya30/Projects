
import java.util.*;

class Product {
    int productId;
    String productName;
    String category;
    double price;

    Product(int productId, String productName,
            String category, double price) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
    }
}

public class ProductInventorySystem {

    // Required collections
    static HashSet<String> categories = new HashSet<>();
    static TreeSet<String> sortedCategories = new TreeSet<>();
    static LinkedHashSet<String> recentProducts =
            new LinkedHashSet<>();
    static HashMap<Integer, Integer> inventory =
            new HashMap<>();

    // Additional collections for product details
    static HashMap<Integer, Product> products =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // 1. Add Product
    static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (products.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Available Quantity: ");
        int quantity = sc.nextInt();

        if (price < 0 || quantity < 0) {
            System.out.println("Price and quantity cannot be negative!");
            return;
        }

        Product p = new Product(id, name, category, price);

        products.put(id, p);
        inventory.put(id, quantity);

        categories.add(category);
        recentProducts.add(name);

        System.out.println("\nProduct Added Successfully!");
    }

    // 2. Display All Products
    static void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        System.out.println("\n---------- PRODUCT INVENTORY ----------");

        System.out.printf("%-8s %-15s %-15s %-12s %-10s%n",
                "ID", "Product", "Category", "Price", "Quantity");

        for (Integer id : products.keySet()) {

            Product p = products.get(id);
            int quantity = inventory.get(id);

            System.out.printf("%-8d %-15s %-15s %-12.2f %-10d%n",
                    p.productId, p.productName,
                    p.category, p.price, quantity);
        }

        System.out.println("---------------------------------------");
        System.out.println("Total Products: " + products.size());
    }

    // 3. Search Product
    static void searchProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (products.containsKey(id)) {

            Product p = products.get(id);

            System.out.println("\nProduct Found!");
            System.out.println("Product ID: " + p.productId);
            System.out.println("Product Name: " + p.productName);
            System.out.println("Category: " + p.category);
            System.out.println("Price: " + p.price);
            System.out.println("Available Quantity: "
                    + inventory.get(id));

        } else {
            System.out.println("Product Not Found!");
        }
    }

    // 4. Update Product Quantity
    static void updateQuantity() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        System.out.print("Enter Quantity to Add: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Enter a positive quantity!");
            return;
        }

        int current = inventory.get(id);

        inventory.put(id, current + quantity);

        System.out.println("Stock Updated Successfully!");
        System.out.println("Available Quantity: "
                + inventory.get(id));
    }

    // 5. Sell Product
    static void sellProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        System.out.print("Enter Quantity Sold: ");
        int quantity = sc.nextInt();

        int available = inventory.get(id);

        if (quantity <= 0) {
            System.out.println("Enter a positive quantity!");
        }
        else if (quantity > available) {
            System.out.println("Insufficient Stock!");
        }
        else {

            inventory.put(id, available - quantity);

            System.out.println("\nSale Completed Successfully!");
            System.out.println("Product ID: " + id);
            System.out.println("Remaining Quantity: "
                    + inventory.get(id));
        }
    }

    // 6. Remove Product
    static void removeProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!products.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        Product removed = products.remove(id);

        inventory.remove(id);

        // Remove product name only if no other product uses it
        boolean nameExists = false;

        for (Product p : products.values()) {
            if (p.productName.equals(removed.productName)) {
                nameExists = true;
                break;
            }
        }

        if (!nameExists) {
            recentProducts.remove(removed.productName);
        }

        // Remove category only if no remaining product uses it
        boolean categoryExists = false;

        for (Product p : products.values()) {
            if (p.category.equals(removed.category)) {
                categoryExists = true;
                break;
            }
        }

        if (!categoryExists) {
            categories.remove(removed.category);
        }

        System.out.println("Product Removed Successfully!");
    }

    // 7. Add Product Category
    static void addCategory() {

        sc.nextLine();

        System.out.print("Enter Category Name: ");
        String category = sc.nextLine();

        if (categories.add(category)) {
            System.out.println("Category Added Successfully!");
        } else {
            System.out.println("Category Already Exists!");
        }
    }

    // 8. Display Unique Categories
    static void displayCategories() {

        System.out.println("\n--------- PRODUCT CATEGORIES ---------");

        if (categories.isEmpty()) {
            System.out.println("No categories available!");
        } else {
            for (String category : categories) {
                System.out.println(category);
            }
        }

        System.out.println("Total Unique Categories: "
                + categories.size());
    }

    // 9. Display Sorted Categories
    static void displaySortedCategories() {

        sortedCategories.clear();
        sortedCategories.addAll(categories);

        System.out.println("\n--------- SORTED CATEGORIES ---------");

        if (sortedCategories.isEmpty()) {
            System.out.println("No categories available!");
            return;
        }

        System.out.println("Alphabetical Order:");

        for (String category : sortedCategories) {
            System.out.println(category);
        }

        System.out.println("First Category: "
                + sortedCategories.first());

        System.out.println("Last Category: "
                + sortedCategories.last());

        System.out.println("Descending Order:");

        for (String category : sortedCategories.descendingSet()) {
            System.out.println(category);
        }
    }

    // 10. Display Recently Added Products
    static void displayRecentProducts() {

        System.out.println("\n------ RECENTLY ADDED PRODUCTS ------");

        if (recentProducts.isEmpty()) {
            System.out.println("No products available!");
        } else {
            for (String name : recentProducts) {
                System.out.println(name);
            }
        }

        System.out.println("Total Products: "
                + recentProducts.size());
    }

    // 11. Generate Inventory Report
    static void generateReport() {

        System.out.println("\n========== INVENTORY REPORT ==========");

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        int totalUnits = 0;
        int maxQuantity = -1;
        Product highestProduct = null;

        System.out.println("\nProducts with Low Stock (Below 5):");

        for (Integer id : products.keySet()) {

            Product p = products.get(id);
            int quantity = inventory.get(id);

            totalUnits += quantity;

            if (quantity < 5) {
                System.out.println(p.productName
                        + " - Quantity: " + quantity);
            }

            if (quantity > maxQuantity) {
                maxQuantity = quantity;
                highestProduct = p;
            }
        }

        System.out.println("\nTotal Product Units: " + totalUnits);

        if (highestProduct != null) {
            System.out.println("Highest Stock Product: "
                    + highestProduct.productName);

            System.out.println("Available Quantity: "
                    + maxQuantity);
        }

        System.out.println("\nUnique Categories:");

        for (String category : categories) {
            System.out.println(category);
        }

        System.out.println("Total Unique Categories: "
                + categories.size());

        System.out.println("=======================================");
    }

    // Main Menu
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("       PRODUCT INVENTORY SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Add Product Category");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Display Recently Added Products");
            System.out.println("11. Generate Inventory Report");
            System.out.println("12. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateQuantity();
                    break;

                case 5:
                    sellProduct();
                    break;

                case 6:
                    removeProduct();
                    break;

                case 7:
                    addCategory();
                    break;

                case 8:
                    displayCategories();
                    break;

                case 9:
                    displaySortedCategories();
                    break;

                case 10:
                    displayRecentProducts();
                    break;

                case 11:
                    generateReport();
                    break;

                case 12:
                    System.out.println("Thank You! Application Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 12);

        sc.close();
    }
}
