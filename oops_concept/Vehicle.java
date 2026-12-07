// Base class (Superclass)
class Vehicle {
    String brand;
    int speed;

    // Constructor to initialize common properties
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Method to display common vehicle details
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Top Speed: " + speed + " km/h");
    }
}

// Derived class 1 (Subclass)
class Car extends Vehicle {
    int numberOfDoors;

    public Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed); // Calls the Vehicle constructor
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Car Details ---");
        super.displayDetails(); // Reuses the base class display method
        System.out.println("Doors: " + numberOfDoors);
    }
}

// Derived class 2 (Subclass)
class Bike extends Vehicle {
    boolean hasCarrier;

    public Bike(String brand, int speed, boolean hasCarrier) {
        super(brand, speed); // Calls the Vehicle constructor
        this.hasCarrier = hasCarrier;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Bike Details ---");
        super.displayDetails(); // Reuses the base class display method
        System.out.println("Has Carrier: " + (hasCarrier ? "Yes" : "No"));
    }
}

// Main class to run the program
public class VehicleSystem {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", 180, 4);
        Bike myBike = new Bike("Yamaha", 120, true);

        myCar.displayDetails();
        System.out.println(); // Blank line for readability
        myBike.displayDetails();
    }
}
