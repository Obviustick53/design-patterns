package src.exercise2.platform;

public class Web implements Platform {
    @Override
    public void show(String title, String message) {
        System.out.println("[Web] " + title + ": " + message);
    }
}
