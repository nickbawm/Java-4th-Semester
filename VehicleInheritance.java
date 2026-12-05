class Vehicle {
    void start() { System.out.println("Vehicle engine started."); }
}

class Car extends Vehicle {
    void drive() { System.out.println("Car is driving with 4 wheels."); }
}

class Bike extends Vehicle {
    void ride() { System.out.println("Bike is riding with 2 wheels."); }
}

class Truck extends Vehicle {
    void load() { System.out.println("Truck is carrying heavy cargo."); }
}

public class VehicleInheritance {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.drive();
        Bike b = new Bike();
        b.start();
        b.ride();
        Truck t = new Truck();
        t.start();
        t.load();
    }
}
