package org.ltim.factory_method_pattern;

public class CarFactory  implements VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Car();
    }
}
