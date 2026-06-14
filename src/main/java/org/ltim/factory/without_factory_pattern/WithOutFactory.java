package org.ltim.factory.without_factory_pattern;

public class WithOutFactory {
    public static void main(String[] args) {
        // Create a new instance of the Car class
        Car car = new Car();
        car.drive();

        // Create a new instance of the Bike class
        Bike bike = new Bike();
        bike.ride();
    }
}
