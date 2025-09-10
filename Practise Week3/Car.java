public class Car {
    String brand;
    String model;
    int year;
    String color;
    boolean isRunning;
    Car(String brand, String model, int year, String color) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.isRunning = false;
    }
    void startEngine() {
        if (!isRunning) {
            isRunning = true;
            System.out.println(brand + " " + model + " engine started.");
        } else {
            System.out.println(brand + " " + model + " is already running.");
        }
    }
    void stopEngine() {
        if (isRunning) {
            isRunning = false;
            System.out.println(brand + " " + model + " engine stopped.");
        } else {
            System.out.println(brand + " " + model + " is already off.");
        }
    }
    void displayInfo() {
        System.out.println("Car Info: " + brand + " " + model + ", Year: " + year + ", Color: " + color);
        System.out.println("Is Running: " + isRunning);
    }
    int getAge(int currentYear) {
        return currentYear - year;
    }
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Corolla", 2018, "Red");
        Car car2 = new Car("Honda", "Civic", 2020, "Blue");
        Car car3 = new Car("Ford", "Mustang", 2015, "Black");
        car1.displayInfo();
        car1.startEngine();
        System.out.println("Age of car1: " + car1.getAge(2025) + " years\n");
        car2.displayInfo();
        car2.startEngine();
        car2.stopEngine();
        System.out.println("Age of car2: " + car2.getAge(2025) + " years\n");
        car3.displayInfo();
        car3.startEngine();
        car3.startEngine();
        car3.stopEngine();
        System.out.println("Age of car3: " + car3.getAge(2025) + " years\n");
    }
}
