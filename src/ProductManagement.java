
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    ArrayList<Product> products = new ArrayList<>();
    Scanner sc;

    public ProductManagement(Scanner sc) {
        this.sc = sc;
    }

    public void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findProduct(id) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (price < 0 || quantity < 0) {
            System.out.println("Invalid price or quantity!");
            return;
        }

        products.add(new Product(id, name, price, quantity));
        System.out.println("Product added successfully!");
    }

    public void displayProducts() {
        System.out.println("ID\tName\tPrice\tQuantity");
        for (Product p : products) {
            p.display();
        }
    }

    public Product findProduct(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }

    public void updateProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
      if (id <= 0) {
        System.out.println("Product ID must be positive!");
        return;
        }

        Product p = findProduct(id);

        if (p != null) {
            System.out.print("Enter New Name: ");
            p.name = sc.nextLine();

            System.out.print("Enter New Price: ");
            p.price = sc.nextDouble();

            if (p.price >= 0) {
                System.out.println("Product updated!");
            } else {
                System.out.println("Invalid price!");
            }
        } else {
            System.out.println("Product not found!");
        }
    }
}
