public class ShippedState implements OrderState {
    @Override
    public boolean placeOrder(Order order) {
        throw new IllegalStateException("Order is already placed and shipped.");
    }

    @Override
    public void cancelOrder(Order order) {
        throw new IllegalStateException("Cannot cancel an order that has been shipped.");
    }

    @Override
    public void shipOrder(Order order) {
        throw new IllegalStateException("Order is already shipped.");
    }

    @Override
    public void deliverOrder(Order order) {
        order.setState(new DeliveredState());
        order.getNotification().send(order.getCustomer().getEmail(), "Order " + order.getOrderId() + " has been delivered.");
    }

    @Override
    public String getStateName() {
        return "SHIPPED";
    }
}

