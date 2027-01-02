package observers;

import services.NotificationService;

public class NotificationLogger implements IObserver{
    private NotificationObservable notificationObservable;

    public NotificationLogger(){
        this.notificationObservable = NotificationService.getInstance().getObservable();
    }

    public void update(){
        System.out.println("Logging new Notification: \n" + notificationObservable.getNotificationContent());
    }
}
