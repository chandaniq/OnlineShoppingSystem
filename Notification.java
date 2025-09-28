import java.util.List;
import java.util.ArrayList;

public class Notification {
    private final List<NotificationChannel> channels;

    public Notification() {
        channels  = new ArrayList<>();
    }

    public void addChannel(NotificationChannel channel) {
        channels.add(channel);
    }

    public void removeChannel(NotificationChannel channel) {
        channels.remove(channel);
    }

    public void send(String recipient, String message) {
        for (NotificationChannel channel : channels) {
            channel.send(recipient, message);
        }
    }
}
