package src.exercise2.notification;

import src.exercise2.platform.Platform;

public class Warning extends Notification {

    public Warning(Platform platform) {
        super(platform);
    }

    @Override
    public void send(String message) {
        platform.show("Warning", message);
    }
}
