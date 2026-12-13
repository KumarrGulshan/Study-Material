public class FilePersistence implements Persistence {
    @Override
    public void save(Cart cart) {
        System.out.println("Saving cart to File via Persistence interface...");
    }
}
