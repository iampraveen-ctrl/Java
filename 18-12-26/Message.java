class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    public void sendNotification(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotification extends Notification {

    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}

class PushNotification extends Notification {

    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Message {

    static void send(Notification n) {
        n.sendNotification("Hello User");
    }

    public static void main(String[] args) {

        send(new EmailNotification());
        send(new SMSNotification());
        send(new PushNotification());
    }
}