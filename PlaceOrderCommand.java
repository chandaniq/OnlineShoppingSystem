public class PlaceOrderCommand  implements OrderCommand{
    @Override
    public void execute(Order order) {
        order.placeOrder();
    }
}
