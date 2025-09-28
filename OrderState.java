public interface OrderState {
    boolean placeOrder(Order order);
    void cancelOrder(Order order);
    void shipOrder(Order order);
    void deliverOrder(Order order);
    String getStateName();
}

