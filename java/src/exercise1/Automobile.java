package src.exercise1;

public class Automobile {

    private final String engine;
    private final String color;
    private final String wheels;
    private final String soundSystem;
    private final String interiors;
    private final boolean sunroof;
    private final boolean gps;

    private Automobile(Builder builder) {
        this.engine = builder.engine;
        this.color = builder.color;
        this.wheels = builder.wheels;
        this.soundSystem = builder.soundSystema;
        this.interiors = builder.interiors;
        this.sunroof = builder.sunroof;
        this.gps = builder.gps;
    }

    public static class Builder {
        private String engine;
        private String color;
        private String wheels;
        private String soundSystema;
        private String interiors;
        private boolean sunroof;
        private boolean gps;

        public Builder withEngine(String engine) {
            this.engine = engine;
            return this;
        }

        public Builder withColor(String color) {
            this.color = color;
            return this;
        }

        public Builder withWheels(String wheels) {
            this.wheels = wheels;
            return this;
        }

        public Builder withSoundSystem(String soundSystem) {
            this.soundSystema = soundSystem;
            return this;
        }

        public Builder withInteriors(String interiors) {
            this.interiors = interiors;
            return this;
        }

        public Builder withSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        public Builder withGps(boolean gps) {
            this.gps = gps;
            return this;
        }

        // Método final de construcción
        public Automobile build() {
            return new Automobile(this);
        }
    }

    @Override
    public String toString() {
        return "Automobile{" +
                "engine='" + engine + '\'' +
                ", color='" + color + '\'' +
                ", wheels='" + wheels + '\'' +
                ", soundSystem='" + soundSystem + '\'' +
                ", interiors='" + interiors + '\'' +
                ", sunroof=" + sunroof +
                ", gps=" + gps +
                '}';
    }
}
