public class CancelledState implements OrderState {
    @Override
    public boolean placeOrder(Order order) {
        throw new IllegalStateException("Cannot place an order that is cancelled.");
    }

    @Override
    public void cancelOrder(Order order) {
        throw new IllegalStateException("Order is already cancelled.");
    }

    @Override
    public void shipOrder(Order order) {
        throw new IllegalStateException("Cannot ship a cancelled order.");
    }

    @Override
    public void deliverOrder(Order order) {
        throw new IllegalStateException("Cannot deliver a cancelled order.");
    }

    @Override
    public String getStateName() {
        return "CANCELLED";
    }
}

