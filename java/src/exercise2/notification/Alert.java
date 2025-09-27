package src.exercise2.notification;

import src.exercise2.platform.Platform;

public class Alert extends Notification {

    public Alert(Platform platform) {
        super(platform);
    }

    @Override
    public void send(String message) {
        platform.show("Alert", message);
    }
}
