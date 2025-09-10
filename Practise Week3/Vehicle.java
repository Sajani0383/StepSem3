class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected double fuelLevel;
    public Vehicle(String make, String model, int year, double fuelLevel) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = fuelLevel;
    }
    public void startVehicle() {
        System.out.println(make + " " + model + " started.");
    }
    public void stopVehicle() {
        System.out.println(make + " " + model + " stopped.");
    }
    public void refuel(double amount) {
        fuelLevel += amount;
        System.out.println(make + " " + model + " refueled. Current fuel: " + fuelLevel);
    }
    public void displayVehicleInfo() {
        System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year + ", Fuel Level: " + fuelLevel);
    }
}
class Car extends Vehicle {
    public Car(String make, String model, int year, double fuelLevel) {
        super(make, model, year, fuelLevel);
    }
}
class Truck extends Vehicle {
    public Truck(String make, String model, int year, double fuelLevel) {
        super(make, model, year, fuelLevel);
    }
}
class Motorcycle extends Vehicle {
    public Motorcycle(String make, String model, int year, double fuelLevel) {
        super(make, model, year, fuelLevel);
    }
}
public class MainVehicle {
    public static void main(String[] args) {
        Vehicle v1 = new Car("Toyota", "Camry", 2021, 50);
        Vehicle v2 = new Truck("Ford", "F-150", 2019, 70);
        Vehicle v3 = new Motorcycle("Yamaha", "R15", 2022, 15);
        v1.startVehicle();
        v1.refuel(10);
        v1.displayVehicleInfo();
        v1.stopVehicle();
        v2.startVehicle();
        v2.refuel(20);
        v2.displayVehicleInfo();
        v2.stopVehicle();
        v3.startVehicle();
        v3.refuel(5);
        v3.displayVehicleInfo();
        v3.stopVehicle();
        Vehicle[] vehicles = {v1, v2, v3};
        System.out.println("\nPolymorphic behavior demonstration:");
        for (Vehicle v : vehicles) {
            v.displayVehicleInfo();
        }
        /*
         Reusability: The base class Vehicle provides shared code for Car, Truck, and Motorcycle.
         Extensibility: We can easily add new vehicle types (e.g., Bus, Bicycle) by extending Vehicle.
         Benefit: Avoids duplicate code across separate classes, making maintenance easier.
        */
    }
}
