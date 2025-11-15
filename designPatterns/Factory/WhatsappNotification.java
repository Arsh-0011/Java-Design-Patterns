package designPatterns.Factory;

public class WhatsappNotification implements Notification{
    @Override 
    public void send(String message){
       System.out.println(NotificationType.WHATSAPP+":" +message );
    }
}