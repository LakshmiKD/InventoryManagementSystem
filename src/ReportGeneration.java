

public class ReportGeneration {

    ProductManagement pm;

    public ReportGeneration(ProductManagement pm) {
        this.pm = pm;
    }

    public void lowStockReport() {

        int totalProducts = 0;
        int totalQuantity = 0;
        int lowStockCount = 0;

        System.out.println("\n========== INVENTORY REPORT ==========");

        for (Product p : pm.products) {

            totalProducts++;
            totalQuantity += p.quantity;

            if (p.quantity < 5) {
                lowStockCount++;
            }
        }

        System.out.println("Total Products: " + totalProducts);
        System.out.println("Total Stock Quantity: " + totalQuantity);
        System.out.println("Low Stock Products: " + lowStockCount);

        System.out.println("\n---------- LOW STOCK DETAILS ----------");
        System.out.println("ID\tName\tPrice\tQuantity");

        boolean found = false;

        for (Product p : pm.products) {
            if (p.quantity < 5) {
                p.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products!");
        }

        System.out.println("=======================================");
    }
}

