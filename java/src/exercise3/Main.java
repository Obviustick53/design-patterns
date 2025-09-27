package src.exercise3;

public class Main {
    public static void main(String[] args) {

        Chat chatRoom = new ChatRoom();

        User alice = new User("Alice", chatRoom);
        User bob = new User("Bob", chatRoom);
        User charlie = new User("Charlie", chatRoom);

        // Mensaje grupal
        alice.send("Hola a todos, hola mundo");

        // Mensaje privado
        bob.send(alice, "Hola Alice, como estás? Por aca todo bien");

        // Mensaje grupal
        charlie.send("Yo también quiero saludar, hola a todos");

        // Mensaje privado
        bob.send(charlie, "Hola Charlie, un gusto");
    }
}
