package org.ltim.factory.simple_factory_pattern;

public class Client {
    public static void main(String[] args) {
        Vehicle car = VehicleFactory.createVehicle("car");
        Vehicle bike = VehicleFactory.createVehicle("bike");

        car.drive();  // Output: Driving a car!
        bike.drive(); // Output: Riding a bike!
    }
}
