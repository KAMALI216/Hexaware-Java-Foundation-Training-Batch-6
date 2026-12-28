
import java.util.*;

public class RetailInventoryManager {

    // Common interface for bounded generics
    interface Identifiable {
        String getId();
    }

    // Product class
    static class Product implements Identifiable, Comparable<Product> {

        private final String sku;
        private String name;
        private String category;
        private int stock;

        public Product(String sku, String name,
                       String category, int stock) {
            this.sku = sku;
            this.name = name;
            this.category = category;
            this.stock = stock;
        }

        @Override
        public String getId() {
            return sku;
        }

        public String getName() {
            return name;
        }

        public String getCategory() {
            return category;
        }

        public int getStock() {
            return stock;
        }

        public void setStock(int stock) {
            this.stock = stock;
        }

        // Task 2: Natural ordering using Comparable
        @Override
        public int compareTo(Product other) {

            int result = category.compareTo(other.category);

            if (result != 0) {
                return result;
            }

            // Stock descending
            result = Integer.compare(other.stock, this.stock);

            if (result != 0) {
                return result;
            }

            // Name ascending
            return name.compareTo(other.name);
        }

        @Override
        public String toString() {
            return sku + " | " + name + " | "
                    + category + " | Stock: " + stock;
        }
    }

    // Supplier class
    static class Supplier implements Identifiable {

        private final String supplierId;
        private String name;

        public Supplier(String supplierId, String name) {
            this.supplierId = supplierId;
            this.name = name;
        }

        @Override
        public String getId() {
            return supplierId;
        }

        @Override
        public String toString() {
            return supplierId + " | " + name;
        }
    }

    // Task 4: Generic Repository with bounded type parameter
    static class Repository<T extends Identifiable> {

        private final Map<String, T> data = new HashMap<>();

        public boolean add(T item) {

            if (data.containsKey(item.getId())) {
                return false;
            }

            data.put(item.getId(), item);
            return true;
        }

        public T getById(String id) {
            return data.get(id);
        }

        public boolean update(T item) {

            if (!data.containsKey(item.getId())) {
                return false;
            }

            data.put(item.getId(), item);
            return true;
        }

        public T remove(String id) {
            return data.remove(id);
        }

        public List<T> getAll() {
            return new ArrayList<>(data.values());
        }
    }

    // Inventory Service
    static class InventoryService {

        private final Repository<Product> inventory =
                new Repository<>();

        // Task 3: Recent activity log
        private final ArrayDeque<String> activityLog =
                new ArrayDeque<>();

        private static final int MAX_LOG_SIZE = 10;
        private static final int LOW_STOCK_LIMIT = 10;

        // Maintain only the last 10 activities
        private void addLog(String message) {

            if (activityLog.size() == MAX_LOG_SIZE) {
                activityLog.removeFirst();
            }

            activityLog.addLast(message);
        }

        // Task 1: Add product
        public void addProduct(Product product) {

            if (product.getStock() < 0) {
                System.out.println("Invalid stock quantity");
                return;
            }

            if (inventory.add(product)) {

                addLog("Added: " + product.getName()
                        + " | Stock: " + product.getStock());

                System.out.println("Product added: "
                        + product.getName());

            } else {
                System.out.println("Duplicate SKU");
            }
        }

        // Task 1: Update stock
        public void updateStock(String sku, int newStock) {

            Product product = inventory.getById(sku);

            if (product == null) {
                System.out.println("Product not found");
                return;
            }

            if (newStock < 0) {
                System.out.println("Invalid stock quantity");
                return;
            }

            int oldStock = product.getStock();

            product.setStock(newStock);
            inventory.update(product);

            addLog("Updated: " + product.getName()
                    + " | " + oldStock + " -> " + newStock);

            System.out.println("Stock updated: "
                    + product.getName());
        }

        // Task 1: Remove product
        public void removeProduct(String sku) {

            Product product = inventory.remove(sku);

            if (product != null) {

                addLog("Removed: " + product.getName()
                        + " | Stock: " + product.getStock());

                System.out.println("Product removed: "
                        + product.getName());

            } else {
                System.out.println("Product not found");
            }
        }

        // Search product by SKU
        public void searchProduct(String sku) {

            Product product = inventory.getById(sku);

            if (product != null) {
                System.out.println(product);
            } else {
                System.out.println("Product not found");
            }
        }

        // Task 1: Low-stock listing
        public void displayLowStock() {

            System.out.println("\n--- Low Stock Alert ---");

            for (Product product : inventory.getAll()) {

                if (product.getStock() < LOW_STOCK_LIMIT) {
                    System.out.println(product);
                }
            }
        }

        // Task 2: Sorting using Comparable
        public void displaySortedProducts() {

            List<Product> products = inventory.getAll();

            Collections.sort(products);

            System.out.println("\n--- Natural Ordering ---");

            for (Product product : products) {
                System.out.println(product);
            }
        }

        // Task 2: Alternative ordering using Comparator
        public void sortByName() {

            List<Product> products = inventory.getAll();

            products.sort(
                    Comparator.comparing(Product::getName)
            );

            System.out.println("\n--- Sorted By Name ---");

            products.forEach(System.out::println);
        }

        public void sortByStock() {

            List<Product> products = inventory.getAll();

            products.sort(
                    Comparator.comparingInt(Product::getStock)
                            .reversed()
                            .thenComparing(Product::getName)
            );

            System.out.println("\n--- Sorted By Stock ---");

            products.forEach(System.out::println);
        }

        // Task 3: Display recent activities
        public void displayActivityLog() {

            System.out.println("\n--- Recent Activity Log ---");

            for (String activity : activityLog) {
                System.out.println(activity);
            }
        }
    }

    // Task 5: Autoboxing and Integer cache
    static void demonstrateIntegerCache() {

        System.out.println("\n--- Integer Cache Demo ---");

        // Autoboxing
        Integer a = 100;
        Integer b = 100;

        Integer x = 200;
        Integer y = 200;

        System.out.println("a == b: " + (a == b));
        System.out.println("a.equals(b): " + a.equals(b));

        System.out.println("x == y: " + (x == y));
        System.out.println("x.equals(y): " + x.equals(y));

        // Unboxing
        int number = a;

        System.out.println("Unboxed value: " + number);
    }

    // Main method
    public static void main(String[] args) {

        InventoryService service = new InventoryService();

        System.out.println("=== RETAIL INVENTORY MANAGER ===");

        // Task 1: Add products
        service.addProduct(
                new Product("SKU101", "Laptop", "Electronics", 25)
        );

        service.addProduct(
                new Product("SKU102", "Mouse", "Electronics", 5)
        );

        service.addProduct(
                new Product("SKU103", "Keyboard", "Electronics", 15)
        );

        service.addProduct(
                new Product("SKU104", "Rice", "Grocery", 50)
        );

        service.addProduct(
                new Product("SKU105", "Sugar", "Grocery", 8)
        );

        service.addProduct(
                new Product("SKU106", "Milk", "Grocery", 20)
        );

        // Update stock
        service.updateStock("SKU101", 30);
        service.updateStock("SKU103", 4);

        // Remove product
        service.removeProduct("SKU106");

        // Search product
        System.out.println("\n--- Search Product ---");
        service.searchProduct("SKU101");

        // Low-stock listing
        service.displayLowStock();

        // Task 2: Sorting
        service.displaySortedProducts();
        service.sortByName();
        service.sortByStock();

        // Task 3: Recent activity log
        service.displayActivityLog();

        // Task 4: Generic repository for Supplier
        Repository<Supplier> supplierRepository =
                new Repository<>();

        supplierRepository.add(
                new Supplier("SUP101", "ABC Electronics")
        );

        supplierRepository.add(
                new Supplier("SUP102", "Fresh Grocery Supplies")
        );

        System.out.println("\n--- Supplier Repository ---");

        supplierRepository.getAll()
                .forEach(System.out::println);

        System.out.println("\n--- Search Supplier ---");
        System.out.println(
                supplierRepository.getById("SUP101")
        );

        // Task 5: Integer cache demonstration
        demonstrateIntegerCache();
    }
}
