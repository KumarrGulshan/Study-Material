public class SRPFollowed {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product("Apple", 1.0));
        cart.addProduct(new Product("Banana", 0.5));

        ShoppingCartPrinter printer = new ShoppingCartPrinter();
        printer.printInvoice(cart);

        ShoppingCartStorage storage = new ShoppingCartStorage();
        storage.saveToDatabase(cart);
    }
}
