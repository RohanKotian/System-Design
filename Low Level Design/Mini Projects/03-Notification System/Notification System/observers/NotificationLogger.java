package observers;

public class NotificationLogger implements IObserver{
    private NotificationObservable notificationObservable;

    public NotificationLogger(NotificationObservable observable){
        this.notificationObservable = observable;
    }

    public void update(){
        System.out.println("Logging new Notification: \n" + notificationObservable.getNotificationContent());
    }
}
