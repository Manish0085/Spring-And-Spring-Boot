package notification;

public class EmailService implements NotificationService{

    public void sendNotification() {
        System.out.println("Notification Sent via Email");
    }
}
