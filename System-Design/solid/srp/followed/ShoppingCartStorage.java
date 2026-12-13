public class ShoppingCartStorage {
    public void saveToDatabase(ShoppingCart cart) {
        System.out.println("Saving shopping cart with " + cart.getProducts().size() + " items to database...");
    }
}
