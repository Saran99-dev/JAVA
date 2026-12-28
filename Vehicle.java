abstract class Vehicle {
    String brand;
    void start(){
        System.out.println("Vehicle started");
    }
    abstract void fueltype();
}
class Car extends Vehicle{
    @Override
    void fueltype(){
        System.out.println("Petrol");
    }
}
class Bike extends Vehicle{
    @Override
    void fueltype(){
        System.out.println("Diesel");
    }
}
class vehicle{
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
        v.fueltype();
    }
}
