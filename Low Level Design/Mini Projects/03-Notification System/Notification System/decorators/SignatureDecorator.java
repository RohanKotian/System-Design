package decorators;

import models.INotification;

public class SignatureDecorator extends NotificationDecorator{
    private String signature;
    public SignatureDecorator(INotification notification, String signature){
        super(notification);
        this.signature = signature;
    }

    public String getContent(){
        return notification.getContent() + "\n--" + signature + "\n\n";
    }
}
