package mock_live_coding_practice.gpt.oop_notification_system;

import java.util.ArrayList;
import java.util.List;
//I fucked up (Need text field and getter)
public class NotificationSystem {
    private final List<Notification> notifications;
    public NotificationSystem(){
        notifications = new ArrayList<>();
    }

    public void addNotification(Notification notification){
        notifications.add(notification);
    }

    public void send(){
        for(Notification n : notifications){
            n.sendNotification();
        }
    }
}
