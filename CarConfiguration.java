package org.example.creational;

import org.example.creational.builder.Car;

public class CarConfiguration {

    public static void main(String[] args) {

        Car car1 = new Car.Builder()
                .setEngine("V8")
                .setTransmission("Automatic")
                .setInterior("Leather")
                .setColor("Black")
                .addSunroof()
                .addGPS()
                .addSafetyPackage()
                .build();

        System.out.println(car1);

        Car car2 = new Car.Builder()
                .setEngine("V6")
                .setTransmission("Manual")
                .build(); // uses defaults for optional features

        System.out.println(car2);
    }
}
