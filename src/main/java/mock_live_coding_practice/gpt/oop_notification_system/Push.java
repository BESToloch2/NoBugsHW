package mock_live_coding_practice.gpt.oop_notification_system;

public class Push extends Notification{
    private final String text = "You have a new message";
    public Push(String recipient){
        super(recipient);
    }

    @Override
    void sendNotification() {
        System.out.println("Push sent to " + getRecipient()
                + ": " + getText());
    }
    public String getText(){
        return text;
    }
}
