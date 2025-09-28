import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private final String orderId;
    private final Customer customer;
    private final List<Product> products;
    private final double totalAmount;
    private final Date orderDate;
    private OrderState state;
    private final String shippingAddress;
    private final Notification notification;

    public Order(List<Product> products, Customer customer, String shippingAddress, Notification notification) {
        this.orderId = generateOrderId();
        this.products = new ArrayList<>(products);
        this.customer = customer;
        this.orderDate = new Date();
        this.state = new PendingState();
        double sum = 0.0;
        for (Product p : products) {
            sum += p.getPrice();
        }
        this.totalAmount = sum;
        this.shippingAddress = shippingAddress;
        this.notification = notification;
    }

    private String generateOrderId() {
        return "ORD-" + System.currentTimeMillis();
    }

    public boolean placeOrder() {
        return state.placeOrder(this);
    }

    public void cancelOrder() {
        state.cancelOrder(this);
    }

    public void shipOrder() {
        state.shipOrder(this);
    }

    public void deliverOrder() {
        state.deliverOrder(this);
    }

    public String getOrderStatus() {
        return state.getStateName();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public OrderState getState() {
        return state;
    }

    public Notification getNotification() {
        return notification;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // ...other methods as needed...
}
