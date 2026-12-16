
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    ArrayList<Product> products = new ArrayList<>();
    Scanner sc;

    public ProductManagement(Scanner sc) {
        this.sc = sc;
    }

    // Add Product
    public void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Validate Product ID
        if (id <= 0) {
            System.out.println("Product ID must be positive!");
            return;
        }

        // Check duplicate Product ID
        if (findProduct(id) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        // Bug Fix: Prevent empty product name
        if (name.trim().isEmpty()) {
            System.out.println("Product name cannot be empty!");
            return;
        }

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        // Validate price and quantity
        if (price < 0 || quantity < 0) {
            System.out.println("Invalid price or quantity!");
            return;
        }

        products.add(new Product(id, name, price, quantity));

        System.out.println("Product added successfully!");
    }

    // Display Products
    public void displayProducts() {

        System.out.println("ID\tName\tPrice\tQuantity");

        for (Product p : products) {
            p.display();
        }
    }

    // Find Product
    public Product findProduct(int id) {

        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }

        return null;
    }

    // Update Product
    public void updateProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Product p = findProduct(id);

        if (p != null) {

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Product name cannot be empty!");
                return;
            }

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            if (price >= 0) {
                p.name = name;
                p.price = price;
                System.out.println("Product updated!");
            } else {
                System.out.println("Invalid price!");
            }

        } else {
            System.out.println("Product not found!");
        }
    }
}
