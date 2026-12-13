public class MongoPersistence implements Persistence {
    @Override
    public void save(Cart cart) {
        System.out.println("Saving cart to MongoDB via Persistence interface...");
    }
}
