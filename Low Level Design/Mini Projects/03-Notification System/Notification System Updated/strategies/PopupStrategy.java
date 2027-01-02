package strategies;

public class PopupStrategy implements INotificationStrategy{
    public void sendNotification(String content){
        System.out.println("Sending Pop-up Notification: \n" + content);
    }
}