class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}
class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a loud sound.");
    }
}
class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike engine starts and begins to run.");
    }
}
class Bus extends Vehicle {
    @Override
    void start() {
        System.out.println("Bus starts its journey on road.");
    }
}
public class Vehicleoverriding {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bike = new Bike();
        Vehicle bus = new Bus();
        car.start();
        bike.start();
        bus.start();
    }
}
