public class PendingState implements OrderState {
    @Override
    public boolean placeOrder(Order order) {
        order.setState(new PlacedState());
        order.getNotification().send(order.getCustomer().getEmail(), "Order " + order.getOrderId() + " has been placed successfully.");
        return true;
    }

    @Override
    public void cancelOrder(Order order) {
        order.setState(new CancelledState());
        order.getNotification().send(order.getCustomer().getEmail(), "Order " + order.getOrderId() + " has been cancelled.");
    }

    @Override
    public void shipOrder(Order order) {
        throw new IllegalStateException("Cannot ship an order that is pending.");
    }

    @Override
    public void deliverOrder(Order order) {
        throw new IllegalStateException("Cannot deliver an order that is pending.");
    }

    @Override
    public String getStateName() {
        return "PENDING";
    }
}

