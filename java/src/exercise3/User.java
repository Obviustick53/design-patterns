package src.exercise3;

public class User extends AbstractUser {

    public User(String name, Chat chat) {
        super(name, chat);
        chat.registryUser(this);
    }

    @Override
    public void send(AbstractUser receiver, String message) {
        System.out.println("[" + name + "] envía a [" + receiver.getName() + "]: " + message + "");
        chat.sendMessage(this, receiver, message);
    }

    @Override
    public void send(String message) {
        System.out.println("[" + name + "] envía al chat grupal: " + message + "");
        chat.sendMessage(this, null, message);
    }

    @Override
    public void receive(AbstractUser user, String message) {
        System.out.println("[" + name + "] recibe de [" + user.getName() + "]: " + message + "");
    }

    @Override
    public void receive(String message) {
        System.out.println("[" + name + "] recibe en el chat grupal: \"" + message + "\"");
    }
}
