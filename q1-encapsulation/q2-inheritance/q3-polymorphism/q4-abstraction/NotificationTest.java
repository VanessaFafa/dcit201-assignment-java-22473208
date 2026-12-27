// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        Notification[] notifications = {
            new SmsNotification("0241234567", "Your MoMo transaction was successful."),
            new EmailNotification("ama@gmail.com", "Welcome to our notification service."),
            new PushNotification("USER001", "You have a new message."),
            new SmsNotification("12345", "This is an invalid phone number."),
            new EmailNotification("invalid-email", "This is an invalid email address."),
            new SmsNotification("0201234567",
                    "This is a very long SMS message designed to exceed one hundred and sixty characters so that we can test the SMS charging system properly.")
        };

        System.out.println("===== NOTIFICATION SYSTEM TEST =====");

        NotificationService.sendAll(notifications);

        System.out.println("\n===== SCHEDULING TEST =====");

        Schedulable sms = new SmsNotification(
                "0241234567", "Your appointment is confirmed.");

        Schedulable email = new EmailNotification(
                "ama@gmail.com", "Your meeting is scheduled.");

        sms.schedule("28-12-2026 10:00 AM");
        email.schedule("29-12-2026 02:00 PM");

        System.out.println("\n===== END OF TEST =====");
    }
}