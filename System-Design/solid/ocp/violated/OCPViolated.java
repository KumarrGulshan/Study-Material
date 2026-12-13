import java.util.ArrayList;
import java.util.List;

class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return products;
    }
}

class StorageManager {
    public void saveToSQL(Cart cart) {
        System.out.println("Saving cart to SQL Database...");
    }

    public void saveToMongo(Cart cart) {
        System.out.println("Saving cart to MongoDB...");
    }

    public void saveToFile(Cart cart) {
        System.out.println("Saving cart to File...");
    }
}

public class OCPViolated {
    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.addProduct(new Product("Laptop", 1200.0));

        StorageManager storage = new StorageManager();
        storage.saveToSQL(cart);
        storage.saveToMongo(cart);
        storage.saveToFile(cart);
    }
}
