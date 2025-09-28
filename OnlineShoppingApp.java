import java.util.Arrays;

public class OnlineShoppingApp {
    public static void main(String[] args) {
        Admin admin = new Admin("A1", "Admin User", "admin@example.com", "adminpass");

        Product laptop = new Product("P1", "Laptop", "High performance laptop", 1200.00, "BrandA");
        Product smartphone = new Product("P2", "Smartphone", "Latest smartphone", 800.00, "BrandB");
        Product headphones = new Product("P3", "Headphones", "Noise cancelling headphones", 200.00, "BrandC");

        admin.addProduct(laptop);
        admin.addProduct(smartphone);
        admin.addProduct(headphones);

        Customer customer = new Customer("John Doe", "cu@gmail.com");

        // Customer searches for a product
        System.out.println("Searching for 'Laptop'...");
        customer.searchProduct("Laptop");
        // Customer browses products (simulate by viewing all products)
        System.out.println("Browsing products...");
        customer.viewProduct("P1");
        customer.viewProduct("P2");
        customer.viewProduct("P3");

        // Item found, view product and add to cart
        System.out.println("Adding Laptop to cart...");
        customer.addToCart(laptop);
        System.out.println("Adding Headphones to cart...");
        customer.addToCart(headphones);

        // View shopping cart
        System.out.println("Viewing shopping cart...");
        customer.viewCart();

        // Update shopping cart (remove headphones)
        System.out.println("Removing Headphones from cart...");
        customer.removeFromCart(headphones);

        // View updated cart
        System.out.println("Updated shopping cart:");
        customer.viewCart();

        // Done with shopping, proceed to checkout
        System.out.println("Proceeding to checkout...");
        String shippingAddress = "123 Main St, Springfield, USA";
        Notification notification = new Notification();
        notification.addChannel(new ConsoleNotificationChannel());
        Order order = customer.checkout(shippingAddress, notification);

        // Make payment
        // Use the new PaymentStrategy abstraction for payment
        System.out.println("Making payment with Credit Card...");
        PaymentStrategy ccStrategy = new CreditCardPaymentStrategy(
            "1234-5678-9012-3456", "John Doe", "12/28", "123"
        );
        boolean paymentSuccess = customer.makePayment(order, ccStrategy);
        System.out.println("Payment successful: " + paymentSuccess);

        OrderCommand placeCommand = new PlaceOrderCommand();
        OrderInvoker invoker = new OrderInvoker();

        if (paymentSuccess) {
            invoker.executeCommand(placeCommand, order);
        } else {
            System.out.println("Payment failed. Cannot place order.");
            return;
        }

        // Track order status
        System.out.println("Order status: " + order.getOrderStatus());
        // Shipping and delivery simulation
        System.out.println("Shipping order...");
        order.shipOrder();
        System.out.println("Order status: " + order.getOrderStatus());

        System.out.println("Delivering order...");
        order.deliverOrder();
        System.out.println("Order status: " + order.getOrderStatus());
    }
}
