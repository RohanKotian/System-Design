package decorators;

import models.INotification;
import utils.TimeUtils;

public class TimeStampDecorator extends NotificationDecorator{
    public TimeStampDecorator(INotification notification){
        super(notification);
    }

    public String getContent(){
        return TimeUtils.getCurrentTime() + " " + notification.getContent();
    }
}
