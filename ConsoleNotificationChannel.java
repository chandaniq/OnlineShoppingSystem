public class ConsoleNotificationChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[Console Notification] To: " + recipient + " | Message: " + message);
    }
}

