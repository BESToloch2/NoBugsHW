package mock_live_coding_practice.gpt.oop_notification_system;

public class Main {
    /*
    * Requirements: send notifications to all receivers,
    * Restrictions: List<Notification> notifications;
    *
    * Entities: NotificationSystem, Notification(EmailN, SMSN, PushN)
    *
    * State and Behavior:
    * NotificationSystem: List<Notification> notifications;
    * addNotification(Notification notification); send();
    *
    * abstract Notification: String recipient; String text;
    * abstract void sendNotification();
    *
    * Email: @Override sendNotification();
    * SMS: int code; @Override sendNotification();
    * Push: @Override sendNotification();
    *
    * Relationships: NotificationSystem has a Notification,
    *  Notification IS-A Email/SMS/Push
    *
    * Design: List<Notification> notifications;
    * private final fields, constructors, getters
    * */
    public static void main(String[] args) {
        NotificationSystem ns = new NotificationSystem();
        ns.addNotification(new Email("alex@test.com"));
        ns.addNotification(new SMS("+123456789", 1234));
        ns.addNotification(new Push("device-777"));
        ns.send();
    }
}
