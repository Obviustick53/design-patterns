package src.exercise2.notification;

import src.exercise2.platform.Platform;

public class Message extends Notification {

    public Message(Platform platform) {
        super(platform);
    }

    @Override
    public void send(String message) {
        platform.show("Message", message);
    }
}
