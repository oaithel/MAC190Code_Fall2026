package com.mac190.finalreview;

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Corolla", 12.0, 30.0);
        Car car2 = new Car("Toyota", "Corolla", 8.0, 20.0);
        Car combinedCar = (Car) car1.add(car2); // (1) add car1 and car2
        System.out.println("Car 1 Range: " + car1.getRange());
        System.out.println("Combined Car: " + combinedCar);
        ElectricScooter e1 = null;
        try {
            e1 = new ElectricScooter("Xiaomi", "Pro", 1.5, 18.0);
            ElectricScooter e2 = new ElectricScooter("Segway", "Ninebot", 2.0, 22.0);
            ElectricScooter result = (ElectricScooter) e1.add(e2); // (2) add e1 and e2
            System.out.println("Scooter 1 Range: " + e1.getRange());
            System.out.println("Combined Scooter: " + result);
            ElectricScooter bad = new ElectricScooter("Error", "Zero", 0.0, 10.0);
            // (3) should cause exception
        } catch (BatteryException e) { // (4) catch the right exception
            System.out.println("Caught battery problem." + e.getMessage());
        }
        try {
            Addable mixed = car1.add(e1); // (5) try illegal add
        } catch (IllegalArgumentException e) {
            System.out.println("Caught illegal add operation." + e.getMessage());
        }
    }
}
