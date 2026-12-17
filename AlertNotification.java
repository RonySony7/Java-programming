public class AlertNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("ALERT: " + message);
    }
}
