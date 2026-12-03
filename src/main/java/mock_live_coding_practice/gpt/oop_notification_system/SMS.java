package mock_live_coding_practice.gpt.oop_notification_system;

public class SMS extends Notification{
    private final String text = "Verification code";
    private final int code;
    public SMS(String recipient, int code){
        super(recipient);
        this.code = code;
    }

    @Override
    void sendNotification() {
        System.out.println("SMS sent to " + getRecipient()
                + ": " + getText() + ": " + getCode());
    }

    public int getCode(){
        return code;
    }
    public String getText(){
        return text;
    }
}
