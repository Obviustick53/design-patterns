package src.exercise2.notification;

import src.exercise2.platform.Platform;

public abstract class Notification {

    protected Platform platform;

    public Notification(Platform platform) {
        this.platform = platform;
    }

    public abstract void send(String message);
}
