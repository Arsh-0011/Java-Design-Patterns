package designPatterns.Factory;

public class NotificationFactory {


    private NotificationFactory() {
    }

    public static Notification getNotifier(NotificationType type) {
        if(type==null){
            throw new NullPointerException("type is null");
        }
        Notification n;
        switch (type) {
            case  EMAIL:
                n= new EmailNotification();
                break;
            case SMS:
                n= new SMSNotification();
                break;
            case WHATSAPP:
                n= new WhatsappNotification();
                break;
            default:
                throw new IllegalArgumentException("Invalid Type selected");
        }
        return n;
    }
}
