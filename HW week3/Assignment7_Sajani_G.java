/**
 * Assignment 7: Vehicle Fleet Management System
 * Demonstrates Inheritance, Driver Assignment, and Fleet Reports
 */
import java.util.*;
class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private int year;
    private double mileage;
    private String fuelType;
    private String currentStatus;
    private double fuelConsumed;
    private double maintenanceCost;
    private double value;
    private static int totalVehicles = 0;
    private static double fleetValue = 0.0;
    private static String companyName = "Global Transport Ltd.";
    private static double totalFuelConsumption = 0.0;
    public Vehicle(String vehicleId, String brand, String model, int year, double mileage,
                   String fuelType, String status, double value) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.fuelType = fuelType;
        this.currentStatus = status;
        this.fuelConsumed = 0.0;
        this.maintenanceCost = 0.0;
        this.value = value;
        totalVehicles++;
        fleetValue += value;
    }
    public void assignDriver(Driver d) {
        d.setAssignedVehicle(this);
        System.out.println("Driver " + d.getDriverName() + " assigned to vehicle " + model);
    }
    public void scheduleMaintenance(double cost) {
        maintenanceCost += cost;
        System.out.println("Maintenance scheduled for " + model + ". Cost: " + cost);
    }
    public void calculateRunningCost(double fuelUsed, double fuelRate) {
        double cost = fuelUsed * fuelRate + maintenanceCost;
        fuelConsumed += fuelUsed;
        totalFuelConsumption += fuelUsed;
        System.out.println("Running cost of " + model + ": " + cost);
    }
    public void updateMileage(double distance) {
        mileage += distance;
        System.out.println("Updated mileage of " + model + ": " + mileage);
    }
    public void checkServiceDue() {
        if (mileage >= 10000) {
            System.out.println(model + " is due for service!");
        } else {
            System.out.println(model + " does not need service yet.");
        }
    }
    // Getters for reports
    public String getModel() { return model; }
    public double getMileage() { return mileage; }
    public double getMaintenanceCost() { return maintenanceCost; }

    // ---------- Static Reports ----------
    public static void getFleetUtilization(Vehicle v) {
        System.out.println("Fleet Utilization: Vehicle " + v.model + " has mileage " + v.mileage);
    }
    public static void calculateTotalMaintenanceCost(Vehicle[] vehicles) {
        double total = 0.0;
        for (Vehicle v : vehicles) {
            if (v != null) total += v.getMaintenanceCost();
        }
        System.out.println("Total Maintenance Cost for Fleet: " + total);
    }
    public static void getVehiclesByType(String type, Vehicle[] vehicles) {
        System.out.println("\n--- Vehicles of type: " + type + " ---");
        for (Vehicle v : vehicles) {
            if ((type.equals("Car") && v instanceof Car) ||
                (type.equals("Bus") && v instanceof Bus) ||
                (type.equals("Truck") && v instanceof Truck)) {
                System.out.println("Found: " + v.getModel());
            }
        }
    }
    // Static getters
    public static void printCompanyReport() {
        System.out.println("\n=== Company Report ===");
        System.out.println("Company: " + companyName);
        System.out.println("Total Vehicles: " + totalVehicles);
        System.out.println("Fleet Value: " + fleetValue);
        System.out.println("Total Fuel Consumed: " + totalFuelConsumption);
    }
}
class Car extends Vehicle {
    private String carType;
    public Car(String vehicleId, String brand, String model, int year, double mileage,
               String fuelType, String status, double value, String carType) {
        super(vehicleId, brand, model, year, mileage, fuelType, status, value);
        this.carType = carType;
    }
}
class Bus extends Vehicle {
    private int seatingCapacity;
    public Bus(String vehicleId, String brand, String model, int year, double mileage,
               String fuelType, String status, double value, int seatingCapacity) {
        super(vehicleId, brand, model, year, mileage, fuelType, status, value);
        this.seatingCapacity = seatingCapacity;
    }
}
class Truck extends Vehicle {
    private double loadCapacity;
    public Truck(String vehicleId, String brand, String model, int year, double mileage,
                 String fuelType, String status, double value, double loadCapacity) {
        super(vehicleId, brand, model, year, mileage, fuelType, status, value);
        this.loadCapacity = loadCapacity;
    }
}
class Driver {
    private String driverId;
    private String driverName;
    private String licenseType;
    private Vehicle assignedVehicle;
    private int totalTrips;
    public Driver(String driverId, String driverName, String licenseType) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.licenseType = licenseType;
        this.totalTrips = 0;
    }
    public String getDriverName() { return driverName; }
    public void setAssignedVehicle(Vehicle v) { assignedVehicle = v; }
    public void completeTrip(double distance, double fuelUsed) {
        if (assignedVehicle != null) {
            totalTrips++;
            assignedVehicle.updateMileage(distance);
            assignedVehicle.calculateRunningCost(fuelUsed, 100);
            System.out.println("Driver " + driverName + " completed trip of " + distance + " km.");
        } else {
            System.out.println("No vehicle assigned to driver " + driverName);
        }
    }
}
public class Assignment7_Sajani_G {
    public static void main(String[] args) {
        Car car1 = new Car("V101", "Toyota", "Corolla", 2022, 9000, "Petrol", "Available", 15000, "Sedan");
        Bus bus1 = new Bus("V102", "Volvo", "B9R", 2020, 20000, "Diesel", "Available", 50000, 50);
        Truck truck1 = new Truck("V103", "Tata", "LPT", 2021, 15000, "Diesel", "Available", 30000, 10.0);
        Vehicle[] fleet = {car1, bus1, truck1};
        Driver d1 = new Driver("D1", "Alice", "Car");
        Driver d2 = new Driver("D2", "Bob", "Bus");
        car1.assignDriver(d1);
        bus1.assignDriver(d2);
        d1.completeTrip(200, 20);
        d2.completeTrip(500, 50);
        car1.scheduleMaintenance(500);
        bus1.scheduleMaintenance(1000);
        car1.checkServiceDue();
        truck1.checkServiceDue();
        Vehicle.getFleetUtilization(car1);
        Vehicle.calculateTotalMaintenanceCost(fleet);
        Vehicle.getVehiclesByType("Bus", fleet);
        Vehicle.printCompanyReport();
    }
}
