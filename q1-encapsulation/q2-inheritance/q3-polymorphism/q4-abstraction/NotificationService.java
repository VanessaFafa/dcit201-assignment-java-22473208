// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 4 - Abstraction

public class NotificationService {

    public static void sendNotification(Object notification) {
        try {
            notification.getClass().getMethod("send").invoke(notification);
        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException("Notification type does not support send(): "
                    + notification.getClass().getName(), e);
        }
    }

    public static void sendAll(Object[] notifications) {
        for (Object notification : notifications) {
            System.out.println();
            sendNotification(notification);
        }
    }
}
