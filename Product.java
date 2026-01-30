import java.io.Serializable;

public class Product implements Serializable {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;

    public Product(int productId, String productName, String category, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }4
    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return productId + "\t" + productName + "\t" + category + "\t" + price + "\t" + quantity;
    }
}
