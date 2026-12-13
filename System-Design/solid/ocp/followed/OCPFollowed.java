public class OCPFollowed {
    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.addProduct(new Product("Laptop", 1200.0));

        Persistence sql = new SQLPersistence();
        sql.save(cart);

        Persistence mongo = new MongoPersistence();
        mongo.save(cart);

        Persistence file = new FilePersistence();
        file.save(cart);
    }
}
