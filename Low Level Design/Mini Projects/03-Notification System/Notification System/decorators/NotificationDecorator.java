package decorators;

import models.INotification;

// Decorator Design Pattern
public abstract class NotificationDecorator implements INotification{
    protected INotification notification;

    public NotificationDecorator(INotification notification){
        this.notification = notification;
    }    
}
