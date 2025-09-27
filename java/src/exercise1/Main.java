package src.exercise1;

public class Main {
    public static void main(String[] args) {
        Automobile car = new Automobile.Builder()
                .withEngine("V8 turbo")
                .withColor("Red")
                .withInteriors("Black leather")
                .withWheels("Pirelli")
                .withSoundSystem("Bose premium")
                .withSunroof(true)
                .withGps(true)
                .build();

        System.out.println(car.toString());
    }
}
