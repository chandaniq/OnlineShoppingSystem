public class DeliveredState implements OrderState {
    @Override
    public boolean placeOrder(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void cancelOrder(Order order) {
        throw new IllegalStateException("Cannot cancel an order that is already delivered.");
    }

    @Override
    public void shipOrder(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void deliverOrder(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public String getStateName() {
        return "DELIVERED";
    }
}

