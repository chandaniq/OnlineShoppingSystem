import java.util.List;

public class Customer {
    private final String name;
    private final String email;
    private final ShoppingCart shoppingCart;
    private final Catalog catalog;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        shoppingCart = new ShoppingCart();
        catalog = Catalog.getInstance();
    }

    public List<Product> searchProduct(String productName) {
        return catalog.searchProductsByName(productName);
    }

    public Product viewProduct(String productId) {
        return catalog.viewProductById(productId);
    }
    public void addToCart(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (!product.isAvailable()) {
            throw new IllegalStateException("Product is not available.");
        }
        shoppingCart.addProduct(product);
    }

    public void removeFromCart(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        shoppingCart.removeProduct(product);
    }

    public void viewCart() {
        if (shoppingCart.getAllProducts().isEmpty()) {
            System.out.println("Shopping cart is empty.");
        } else {
            shoppingCart.viewCart();
        }
    }

    public Order checkout(String shippingAddress, Notification notification) {
        if (shoppingCart.getAllProducts().isEmpty()) {
            throw new IllegalStateException("Cannot checkout: Shopping cart is empty.");
        }
        for (Product p : shoppingCart.getAllProducts()) {
            if (!p.isAvailable()) {
                throw new IllegalStateException("Product '" + p.getName() + "' is not available for checkout.");
            }
        }
        return new Order(shoppingCart.getAllProducts(), this, shippingAddress, notification);
    }

    public boolean makePayment(Order order, PaymentStrategy paymentStrategy) {
        if (order == null) {
            System.out.println("No order to pay for.");
            throw new IllegalArgumentException("No order to pay for.");
        }
        if (order.getTotalAmount() <= 0) {
            System.out.println("Cannot pay for an order with zero amount.");
            throw new IllegalStateException("Cannot pay for an order with zero amount.");
        }
        if (!order.getOrderStatus().equals("PENDING")) {
            System.out.println("Payment can only be made for orders in PENDING status.");
            throw new IllegalStateException("Payment can only be made for orders in PENDING status.");
        }
        Payment payment = new Payment(order, paymentStrategy);
        return payment.processPayment();
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }
}
