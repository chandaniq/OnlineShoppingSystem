import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Product> products;
    private double totalAmount;

    public ShoppingCart(){
        products = new ArrayList<>();
    }
    public void addProduct(Product product) {
        products.add(product);
        totalAmount+=product.getPrice();
        // Implementation here
    }
    public void removeProduct(Product product) {
        products.remove(product);
        totalAmount-=product.getPrice();
    }

    public List<Product> viewCart() {
        for (Product p : products) {
            System.out.println(p.getName()+ ": $" + p.getPrice());
        }
        return new ArrayList<>(products);
    }

    public double calculateTotal() {
        return totalAmount;
    }

    public void clearCart() {
        products.clear();
    }

    public List<Product> getAllProducts() {
        return products;
    }
}
