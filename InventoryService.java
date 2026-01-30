import java.util.HashMap;
import java.util.Map;

public class InventoryService {

    private Map<Integer, Product> inventory = new HashMap<>();

    public void addProduct(Product product) {
        if (inventory.containsKey(product.getProductId())) {
            System.out.println("Product ID already exists!");
        } else {
            inventory.put(product.getProductId(), product);
            System.out.println("Product added successfully.");
        }
    }

    public void updateQuantity(int productId, int quantity) {
        Product product = inventory.get(productId);
        if (product != null) {
            product.setQuantity(quantity);
            System.out.println("Quantity updated successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public void deleteProduct(int productId) {
        if (inventory.remove(productId) != null) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public void searchProduct(int productId) {
        Product product = inventory.get(productId);
        if (product != null) {
            System.out.println("ID\tName\tCategory\tPrice\tQty");
            System.out.println(product);
        } else {
            System.out.println("Product not found.");
        }
    }

    public void displayAllProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("ID\tName\tCategory\tPrice\tQty");
        for (Product product : inventory.values()) {
            System.out.println(product);
        }
    }

    public Map<Integer, Product> getInventory() {
        return inventory;
    }

    public void setInventory(Map<Integer, Product> inventory) {
        this.inventory = inventory;
    }
}
