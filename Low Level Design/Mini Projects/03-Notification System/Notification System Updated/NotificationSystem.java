// Notification System using Decorator, Observer, Strategy and Singleton Patterns
// Updated the Observers to get the Observable instance from NotificationService

import services.NotificationService;
import models.*;
import observers.*;
import strategies.*;
import decorators.*;

public class NotificationSystem {
    public static void main(String[] args) {
        NotificationService notificationService = NotificationService.getInstance();

        NotificationObservable notificationObservable = notificationService.getObservable();

        NotificationLogger logger = new NotificationLogger();

        NotificationEngine notificationEngine = new NotificationEngine();

        notificationEngine.addNotificationStrategy(new EmailStrategy("rohan123@gmail.com"));
        notificationEngine.addNotificationStrategy(new SmsStrategy("9876543210"));
        notificationEngine.addNotificationStrategy(new PopupStrategy());        

        INotification notification = new SimpleNotification("Your order has been shipped!");
        notification = new TimeStampDecorator(notification);
        notification = new SignatureDecorator(notification, "Customer care");

        notificationObservable.addObserver(logger);
        notificationObservable.addObserver(notificationEngine);

        notificationService.sendNotification(notification);
    }    
}