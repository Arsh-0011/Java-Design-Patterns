package designPatterns.Factory;

public class SMSNotification implements Notification{
    @Override 
    public void send(String message){
        System.out.println(NotificationType.SMS+":" +message );
    }
}

