public class CancelOrderCommand implements OrderCommand{
    @Override
    public void execute(Order order) {
        order.cancelOrder();
    }
}
