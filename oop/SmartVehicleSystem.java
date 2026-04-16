// Abstract class Vehicle
abstract class Vehicle {
    protected String brand;
    protected int speed;

    // Constructor
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Abstract method
    abstract void accelerate(int increment);

    // Concrete method
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Speed: " + speed);
    }
}

// Interface Electric
interface Electric {
    void chargeBattery();
}

// Interface FuelBased
interface FuelBased {
    void refuel();
}

// ElectricCar class
class ElectricCar extends Vehicle implements Electric {

    public ElectricCar(String brand, int speed) {
        super(brand, speed);
    }

    // Override accelerate
    void accelerate(int increment) {
        speed += increment;
        System.out.println("ElectricCar accelerated by " + increment);
    }

    // Implement interface method
    public void chargeBattery() {
        System.out.println("Charging battery of ElectricCar");
    }
}

// PetrolBike class
class PetrolBike extends Vehicle implements FuelBased {

    public PetrolBike(String brand, int speed) {
        super(brand, speed);
    }

    // Override accelerate
    void accelerate(int increment) {
        speed += increment;
        System.out.println("PetrolBike accelerated by " + increment);
    }

    // Implement interface method
    public void refuel() {
        System.out.println("Refueling PetrolBike");
    }
}

// Main class
public class SmartVehicleSystem {

    public static void main(String[] args) {

        // Run-time polymorphism (Vehicle reference)
        Vehicle v1 = new ElectricCar("Tesla", 60);
        Vehicle v2 = new PetrolBike("Yamaha", 40);

        // ElectricCar
        v1.displayInfo();
        v1.accelerate(20);
        v1.displayInfo();
        ((Electric) v1).chargeBattery();

        System.out.println();

        // PetrolBike
        v2.displayInfo();
        v2.accelerate(30);
        v2.displayInfo();
        ((FuelBased) v2).refuel();
    }
}