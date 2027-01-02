package observers;

import java.util.ArrayList;
import java.util.List;

import models.INotification;

public class NotificationObservable implements IObservable{
    private List<IObserver> observers = new ArrayList<>();
    private INotification currentNotification;

    public void addObserver(IObserver observer){
        observers.add(observer);
    }

    public void removeObserver(IObserver observer){
        if(observers.contains(observer)){
            observers.remove(observer);
        }
    }

    public void notifyObservers(){
        for(IObserver observer : observers){
            observer.update();
        }
    }

    public void setNotifications(INotification notification){
        this.currentNotification = notification;
        notifyObservers();
    }

    public INotification getNotification(){
        return currentNotification;
    }

    public String getNotificationContent(){
        return currentNotification.getContent();
    }
}
