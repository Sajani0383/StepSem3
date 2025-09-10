class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean isAvailable;
    private int rentedDays;
    private static int totalVehicles = 0;
    private static double totalRevenue = 0;
    private static String companyName;
    private static int rentalDays = 0;
    public Vehicle(String brand, String model, double rentPerDay) {
        this.vehicleId = generateVehicleId();
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
        this.rentedDays = 0;
        totalVehicles++;
    }
    public double rentVehicle(int days) {
        if (isAvailable) {
            double rent = calculateRent(days);
            isAvailable = false;
            rentedDays += days;
            System.out.println(vehicleId + " rented for " + days + " days. Rent: " + rent);
            return rent;
        } else {
            System.out.println(vehicleId + " is not available.");
            return 0;
        }
    }
    public void returnVehicle() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println(vehicleId + " returned and available for rent.");
        } else {
            System.out.println(vehicleId + " was already available.");
        }
    }
    public double calculateRent(int days) {
        double rent = days * rentPerDay;
        totalRevenue += rent;
        rentalDays += days;
        return rent;
    }
    public void displayVehicleInfo() {
        System.out.println("Vehicle ID   : " + vehicleId);
        System.out.println("Brand        : " + brand);
        System.out.println("Model        : " + model);
        System.out.println("Rent/Day     : " + rentPerDay);
        System.out.println("Available    : " + (isAvailable ? "Yes" : "No"));
        System.out.println("Rented Days  : " + rentedDays);
        System.out.println("----------------------------");
    }
    private static String generateVehicleId() {
        return "VH" + String.format("%03d", totalVehicles + 1);
    }
    public static void setCompanyName(String name) {
        companyName = name;
    }
    public static double getTotalRevenue() {
        return totalRevenue;
    }
    public static double getAverageRentPerDay() {
        if (rentalDays == 0) return 0;
        return totalRevenue / rentalDays;
    }
    public static void displayCompanyStats() {
        System.out.println("Company Name       : " + companyName);
        System.out.println("Total Vehicles     : " + totalVehicles);
        System.out.println("Total Revenue      : " + totalRevenue);
        System.out.println("Average Rent/Day   : " + getAverageRentPerDay());
        System.out.println("----------------------------");
    }
}
public class VehicleRentalSystem {
    public static void main(String[] args) {
        Vehicle.setCompanyName("ZoomCars");
        Vehicle v1 = new Vehicle("Toyota", "Innova", 2000);
        Vehicle v2 = new Vehicle("Honda", "City", 1500);
        Vehicle v3 = new Vehicle("Suzuki", "Swift", 1200);
        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        v3.displayVehicleInfo();
        v1.rentVehicle(3);
        v2.rentVehicle(5);
        v2.returnVehicle();
        v2.rentVehicle(2);
        v3.rentVehicle(1);
        Vehicle.displayCompanyStats();
        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        v3.displayVehicleInfo();
    }
}
