package src.exercise3;

public interface Chat {
    void sendMessage(AbstractUser user, AbstractUser receiver, String message);

    void registryUser(AbstractUser user);
}
