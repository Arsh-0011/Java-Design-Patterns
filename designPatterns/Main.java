package designPatterns;

import designPatterns.Factory.NotificationFactory;
import designPatterns.Factory.NotificationType;

public class Main {

    public static void main(String args[]) {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        if (s1 == s2) {
            System.out.println("Both are same instances");
        }

        // Factory 
        NotificationFactory.getNotifier(NotificationType.EMAIL).send("Hello There");
        NotificationFactory.getNotifier(NotificationType.SMS).send("Hello There");
        NotificationFactory.getNotifier(NotificationType.WHATSAPP).send("Hello There");
    }
}