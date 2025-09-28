public class Payment {
    private final Order order;
    private final PaymentStrategy paymentStrategy;

    public Payment(Order order, PaymentStrategy paymentStrategy) {
        this.order = order;
        this.paymentStrategy = paymentStrategy;
    }

    public boolean processPayment() {
        return paymentStrategy.pay(order.getTotalAmount());
    }
}
