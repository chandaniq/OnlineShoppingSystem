public class PlacedState implements OrderState {
    @Override
    public boolean placeOrder(Order order) {
        throw new IllegalStateException("Order is already placed.");
    }

    @Override
    public void cancelOrder(Order order) {
        order.setState(new CancelledState());
        order.getNotification().send(order.getCustomer().getEmail(), "Order " + order.getOrderId() + " has been cancelled.");
    }

    @Override
    public void shipOrder(Order order) {
        order.setState(new ShippedState());
        order.getNotification().send(order.getCustomer().getEmail(), "Order " + order.getOrderId() + " has been shipped.");
    }

    @Override
    public void deliverOrder(Order order) {
        throw new IllegalStateException("Order must be shipped before delivery.");
    }

    @Override
    public String getStateName() {
        return "PLACED";
    }
}

