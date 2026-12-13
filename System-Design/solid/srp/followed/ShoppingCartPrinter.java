public class ShoppingCartPrinter {
    public void printInvoice(ShoppingCart cart) {
        System.out.println("--- INVOICE ---");
        for (Product p : cart.getProducts()) {
            System.out.println(p.getName() + ": $" + p.getPrice());
        }
        System.out.println("Total: $" + cart.calculateTotal());
    }
}
