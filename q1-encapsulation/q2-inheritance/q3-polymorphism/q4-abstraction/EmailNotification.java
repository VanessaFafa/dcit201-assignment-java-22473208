// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 4 - Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    @Override
    public double getCost() {
        return 0.00;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("Email scheduled for: " + dateTime);
    }
}
