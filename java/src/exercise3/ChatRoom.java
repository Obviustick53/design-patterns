package src.exercise3;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements Chat {

    private final List<AbstractUser> users = new ArrayList<>();

    @Override
    public void sendMessage(AbstractUser user, AbstractUser receiver, String message) {
        if (receiver != null) {
            if (users.contains(receiver)) {
                receiver.receive(user, message);
            }
        } else {
            for (AbstractUser chatRoomUser : users) {
                if (chatRoomUser != user) {
                    chatRoomUser.receive(message);
                }
            }
        }
    }

    @Override
    public void registryUser(AbstractUser user) {
        users.add(user);
    }
}
