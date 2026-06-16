package org.ltim.prototype;

public class Client {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Red");
        System.out.println("Car 1: Model = " + car1.getModel() + ", Color = " + car1.getColor());

        Car car2 = (Car) car1.clone();
        System.out.println("Car 2: Model = " + car2.getModel() + ", Color = " + car2.getColor());

        // Change the color of car2
        car2.setColor("Blue");
        System.out.println("After changing color of Car 2:");
        System.out.println("Car 1: Model = " + car1.getModel() + ", Color = " + car1.getColor());
        System.out.println("Car 2: Model = " + car2.getModel() + ", Color = " + car2.getColor());
    }
}
