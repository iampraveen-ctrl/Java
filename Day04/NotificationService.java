class Notification {

    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    Notification(Notification n) {
        this(n.recipient, n.message);
    }
}

class EmailNotification extends Notification {

    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {

        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("Email: " + message);
    }
}

class SMSNotification extends Notification {

    String phone;
    int limit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {

        super(recipient, message);
        this.phone = phone;
        this.limit = limit;
    }

    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message, s.phone, s.limit);
    }

    void send() {
        String msg = message;

        if (msg.length() > limit) {
            msg = msg.substring(0, limit);
        }

        System.out.println("SMS: " + msg);
    }
}

class PushNotification extends Notification {

    String device;
    String priority;

    PushNotification(String recipient, String message,
                     String device, String priority) {

        super(recipient, message);
        this.device = device;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.device, p.priority);
    }

    void send() {
        System.out.println("Push: " + message);
    }
}

class NotificationService {

    public static void main(String[] args) {

        EmailNotification e = new EmailNotification(
            "Arun", "Hello", "Welcome", true
        );

        SMSNotification s = new SMSNotification(
            "Bala", "Welcome to Java Programming", "9876543210", 10
        );

        PushNotification p = new PushNotification(
            "Ravi", "New Notification", "Device101", "High"
        );

        EmailNotification e2 = new EmailNotification(e);
        SMSNotification s2 = new SMSNotification(s);
        PushNotification p2 = new PushNotification(p);

        e2.send();
        s2.send();
        p2.send();
    }
}