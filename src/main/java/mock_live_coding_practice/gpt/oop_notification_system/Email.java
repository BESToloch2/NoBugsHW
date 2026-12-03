package mock_live_coding_practice.gpt.oop_notification_system;

public class Email extends Notification {
    private final String text = "Your order is ready";
    public Email(String recipient){
        super(recipient);
    }

    @Override
    void sendNotification() {
        System.out.println("Email sent to "
                + getRecipient() + ": " + getText());
    }
    public String getText(){
        return text;
    }
}
