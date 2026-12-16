
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductManagement pm = new ProductManagement(sc);
        StockManagement sm = new StockManagement(pm, sc);
        ReportGeneration rg = new ReportGeneration(pm);

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Update Product");
            System.out.println("4. Purchase Stock");
            System.out.println("5. Sell Stock");
            System.out.println("6. Low Stock Report");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: pm.addProduct(); break;
                case 2: pm.displayProducts(); break;
                case 3: pm.updateProduct(); break;
                case 4: sm.purchaseStock(); break;
                case 5: sm.sellStock(); break;
                case 6: rg.lowStockReport(); break;
                case 7: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
