package src.exercise2.platform;

public class Desktop implements Platform {

    @Override
    public void show(String title, String message) {
        System.out.println("[Desktop] " + title + ": " + message);
    }
}
