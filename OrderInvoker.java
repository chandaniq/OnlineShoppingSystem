import java.util.ArrayList;
import java.util.List;

public class OrderInvoker {
    private final List<OrderCommand> history = new ArrayList<>();

    public void executeCommand(OrderCommand command, Order order) {
        command.execute(order);
        history.add(command);
    }

    public List<OrderCommand> getHistory() {
        return history;
    }
}
