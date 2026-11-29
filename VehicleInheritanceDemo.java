class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    void carInfo() {
        System.out.println("This is a Car.");
    }
}

class Bike extends Vehicle {
    void bikeInfo() {
        System.out.println("This is a Bike.");
    }
}

class Truck extends Vehicle {
    void truckInfo() {
        System.out.println("This is a Truck.");
    }
}

public class VehicleInheritanceDemo {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.carInfo();

        Bike b = new Bike();
        b.start();
        b.bikeInfo();

        Truck t = new Truck();
        t.start();
        t.truckInfo();
    }
}