package org.example.creational.builder;

public class Car {
    private String engine;
    private String transmission;
    private String interior;
    private String color;
    private boolean hasSunroof;
    private boolean hasGPS;
    private boolean hasSafetyPackage;

    // Private constructor — only Builder can create Car
    private Car(Builder builder) {
        this.engine = builder.engine;
        this.transmission = builder.transmission;
        this.interior = builder.interior;
        this.color = builder.color;
        this.hasSunroof = builder.hasSunroof;
        this.hasGPS = builder.hasGPS;
        this.hasSafetyPackage = builder.hasSafetyPackage;
    }

    @Override
    public String toString() {
        return "Car Configuration:\n" +
                "Engine: " + engine + "\n" +
                "Transmission: " + transmission + "\n" +
                "Interior: " + interior + "\n" +
                "Color: " + color + "\n" +
                "Sunroof: " + (hasSunroof ? "Yes" : "No") + "\n" +
                "GPS: " + (hasGPS ? "Yes" : "No") + "\n" +
                "Safety Package: " + (hasSafetyPackage ? "Yes" : "No");
    }

    // =======================
    // Builder Class
    // =======================
    public static class Builder {
        private String engine;
        private String transmission;
        private String interior = "Standard";  // default
        private String color = "White";        // default
        private boolean hasSunroof = false;
        private boolean hasGPS = false;
        private boolean hasSafetyPackage = false;

        public Builder setEngine(String engine) {
            this.engine = engine;
            return this;
        }

        public Builder setTransmission(String transmission) {
            this.transmission = transmission;
            return this;
        }

        public Builder setInterior(String interior) {
            this.interior = interior;
            return this;
        }

        public Builder setColor(String color) {
            this.color = color;
            return this;
        }

        public Builder addSunroof() {
            this.hasSunroof = true;
            return this;
        }

        public Builder addGPS() {
            this.hasGPS = true;
            return this;
        }

        public Builder addSafetyPackage() {
            this.hasSafetyPackage = true;
            return this;
        }

        public Car build() {
            // Validation: engine and transmission are required
            if (engine == null || transmission == null) {
                throw new IllegalStateException("Engine and transmission must be specified");
            }
            return new Car(this);
        }
    }
}
