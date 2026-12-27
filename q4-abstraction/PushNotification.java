// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 4 - Abstraction

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && !getRecipient().trim().isEmpty();
    }

    @Override
    public double getCost() {
        return 0.00;
    }
}
