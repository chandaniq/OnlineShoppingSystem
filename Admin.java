import java.util.List;

public class Admin {
    private String adminId;
    private String name;
    private String email;
    private String password;
    private Catalog catalog;

    public Admin(String adminId, String name, String email, String password) {
        this.adminId = adminId;
        this.name = name;
        this.email = email;
        this.password = password;
        catalog = Catalog.getInstance();
    }
    public void addProduct(Product product) {
        // Implementation here
        catalog.addProduct(product);
    }

    public void removeProduct(Product product) {
        // Implementation here
        catalog.removeProduct(product);
    }
}
