public class SQLPersistence implements Persistence {
    @Override
    public void save(Cart cart) {
        System.out.println("Saving cart to SQL Database via Persistence interface...");
    }
}
