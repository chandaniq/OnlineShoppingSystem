import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private final List<Product> products;
    private static volatile Catalog catalog;

    private Catalog() {
        this.products = new ArrayList<>();
    }

    public static Catalog getInstance() {
        if (catalog == null) {
            synchronized (Catalog.class) {
                if (catalog == null) {
                    catalog = new Catalog();
                }
            }
        }
        return catalog;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public List<Product> searchProductsByName(String productName) {
        List<Product> results = new ArrayList<>();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(productName.toLowerCase())) {
                results.add(p);
            }
        }
        return results;
    }

    public Product viewProductById(String productId) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }
        return null;
    }
}
