package designPatterns.Factory;

public class EmailNotification implements Notification{
    @Override 
    public void send(String message){
       System.out.println(NotificationType.EMAIL+":" +message );
    }
}
