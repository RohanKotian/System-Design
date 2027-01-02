package services;

import java.util.ArrayList;
import java.util.List;

import models.INotification;
import observers.NotificationObservable;

// Single Design Pattern
public class NotificationService{
    private NotificationObservable observable;
    private static NotificationService instance;
    private List<INotification> notifications = new ArrayList<>();

    private NotificationService(){
        observable = new NotificationObservable();
    }
    
    public static NotificationService getInstance(){
        if(instance == null){
            instance = new NotificationService();            
        }
        return instance;
    }

    public NotificationObservable getObservable(){
        return observable;
    }

    public void sendNotification(INotification notification){
        notifications.add(notification);
        observable.setNotifications(notification);
    }
}