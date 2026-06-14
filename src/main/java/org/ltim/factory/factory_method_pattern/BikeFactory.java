package org.ltim.factory.factory_method_pattern;

public class BikeFactory  implements VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Bike();
    }
}
