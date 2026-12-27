// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 4 - Abstraction

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final void send() {

        if (!isValidRecipient()) {
            System.out.println("Failed: Invalid recipient.");
            return;
        }

        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;

        System.out.println("Channel: " + getChannel());
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + preview);
        System.out.printf("Cost: GHS %.2f%n", getCost());
        System.out.println("Status: Sent successfully.");
    }
}
