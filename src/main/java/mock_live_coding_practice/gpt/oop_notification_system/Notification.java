package mock_live_coding_practice.gpt.oop_notification_system;

public abstract class Notification {
    private final String recipient;


    public Notification(String recipient){
        this.recipient = recipient;
    }

    abstract void sendNotification();

    public String getRecipient(){
        return recipient;
    }

}
