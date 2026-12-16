import java.util.Scanner;

public class StockManagement {

    ProductManagement pm;
    Scanner sc;

    public StockManagement(ProductManagement pm, Scanner sc) {
        this.pm = pm;
        this.sc = sc;
    }

    public void purchaseStock() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = pm.findProduct(id);

        if (p != null) {
            System.out.print("Enter Purchase Quantity: ");
            int qty = sc.nextInt();
          if (qty <= 0) {
        System.out.println("Purchase quantity must be greater than         zero!");
    return;
       }

            if (qty > 0) {
                p.quantity += qty;
                System.out.println("Purchase recorded successfully!");
            } else {
                System.out.println("Invalid quantity!");
            }

        } else {
            System.out.println("Product not found!");
        }
    }

    public void sellStock() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = pm.findProduct(id);

        if (p != null) {
            System.out.print("Enter Sales Quantity: ");
            int qty = sc.nextInt();

            if (qty > 0 && qty <= p.quantity) {
                p.quantity -= qty;
                System.out.println("Sale recorded successfully!");
            } else {
                System.out.println("Insufficient stock or invalid quantity!");
            }

        } else {
            System.out.println("Product not found!");
        }
    }
}