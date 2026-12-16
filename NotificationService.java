class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void display() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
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

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void display() {
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    void display() {
        super.display();

        if (message.length() > characterLimit) {
            message = message.substring(0, characterLimit);
        }

        System.out.println("Phone: " + phoneNumber);
        System.out.println("SMS: " + message);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        this.deviceId = p.deviceId;
        this.priority = p.priority;
    }

    void display() {
        super.display();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        EmailNotification email = new EmailNotification(
            "Arun", "Your order is confirmed",
            "Order Update", true
        );

        SMSNotification sms = new SMSNotification(
            "Arun", "Your order is confirmed",
            "9876543210", 15
        );

        PushNotification push = new PushNotification(
            "Arun", "Your order is confirmed",
            "DEV101", "High"
        );

        // Creating copies of previous notifications
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        System.out.println("EMAIL NOTIFICATION");
        emailCopy.display();

        System.out.println("\nSMS NOTIFICATION");
        smsCopy.display();

        System.out.println("\nPUSH NOTIFICATION");
        pushCopy.display();
    }
}