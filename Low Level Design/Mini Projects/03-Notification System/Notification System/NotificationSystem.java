// Notification System using Decorator, Observer, Strategy and Singleton Patterns

import services.NotificationService;
import models.*;
import observers.*;
import strategies.*;
import decorators.*;

public class NotificationSystem {
    public static void main(String[] args) {
        NotificationService notificationService = NotificationService.getInstance();

        NotificationObservable notificationObservable = notificationService.getObservable();

        NotificationLogger logger = new NotificationLogger(notificationObservable);

        NotificationEngine notificationEngine = new NotificationEngine(notificationObservable);

        notificationEngine.addNotificationStrategy(new EmailStrategy("rohan123@gmail.com"));
        notificationEngine.addNotificationStrategy(new SmsStrategy("9876543210"));
        notificationEngine.addNotificationStrategy(new PopupStrategy());

        notificationObservable.addObserver(logger);
        notificationObservable.addObserver(notificationEngine);

        INotification notification = new SimpleNotification("Your order has been shipped!");
        notification = new TimeStampDecorator(notification);
        notification = new SignatureDecorator(notification, "Customer care");

        notificationService.sendNotification(notification);
    }    
}