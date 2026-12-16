
public class ReportGeneration {

    ProductManagement pm;

    public ReportGeneration(ProductManagement pm) {
        this.pm = pm;
    }

    public void lowStockReport() {
        System.out.println("\nLOW STOCK REPORT");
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
    }
}
