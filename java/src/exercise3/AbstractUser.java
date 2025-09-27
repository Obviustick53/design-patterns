package src.exercise3;

public abstract class AbstractUser {

    protected Chat chat;
    protected String name;

    public AbstractUser(String name, Chat chat) {
        this.name = name;
        this.chat = chat;
    }

    public String getName() {
        return name;
    }

    public abstract void send(String message);

    public abstract void send(AbstractUser receiver, String message);

    public abstract void receive(AbstractUser user, String message);

    public abstract void receive(String message);
}
