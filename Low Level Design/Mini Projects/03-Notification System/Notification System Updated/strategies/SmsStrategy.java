package strategies;

public class SmsStrategy implements INotificationStrategy{
    private String phoneNumber;
    
    public SmsStrategy(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void sendNotification(String content){
        System.out.println("Sending SMS Notification to: " + phoneNumber + "\n" + content);
    }
}