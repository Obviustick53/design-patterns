package src.exercise2.platform;

public class Mobile implements Platform {
    @Override
    public void show(String title, String message) {
        System.out.println("[Mobile] " + title + ": " + message);
    }
}
