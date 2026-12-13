import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return products;
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    // Job 2: Printing invoice
    public void printInvoice() {
        System.out.println("--- INVOICE ---");
        for (Product p : products) {
            System.out.println(p.getName() + ": $" + p.getPrice());
        }
        System.out.println("Total: $" + calculateTotal());
    }

    // Job 3: Saving to database
    public void saveToDatabase() {
        System.out.println("Saving shopping cart with " + products.size() + " items to database...");
    }
}
