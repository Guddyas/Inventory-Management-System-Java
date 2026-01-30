import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        InventoryService service = new InventoryService();
        service.setInventory(FileUtil.loadFromFile());

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Inventory Management System =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Delete Product");
            System.out.println("4. Search Product");
            System.out.println("5. Display All Products");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    Product product = new Product(id, name, category, price, qty);
                    service.addProduct(product);
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();
                    service.updateQuantity(updateId, newQty);
                    break;

                case 3:
                    System.out.print("Enter Product ID to delete: ");
                    int deleteId = sc.nextInt();
                    service.deleteProduct(deleteId);
                    break;

                case 4:
                    System.out.print("Enter Product ID to search: ");
                    int searchId = sc.nextInt();
                    service.searchProduct(searchId);
                    break;

                case 5:
                    service.displayAllProducts();
                    break;

                case 6:
                    FileUtil.saveToFile(service.getInventory());
                    System.out.println("Data saved. Exiting application.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
