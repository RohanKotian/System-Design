package observers;

import java.util.ArrayList;
import java.util.List;

import strategies.INotificationStrategy;

public class NotificationEngine implements IObserver{
    private NotificationObservable notificationObservable;
    private List<INotificationStrategy> notificationStrategies = new ArrayList<>();

    public NotificationEngine(NotificationObservable notificationObservable){
        this.notificationObservable = notificationObservable;
    }

    public void addNotificationStrategy(INotificationStrategy strategy){
        notificationStrategies.add(strategy);
    }

    public void update(){
        String notificationContent = notificationObservable.getNotificationContent();
        for(INotificationStrategy strategy : notificationStrategies){
            strategy.sendNotification(notificationContent);
        }
    }
}