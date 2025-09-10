public class GameController {
    private String controllerBrand;
    private String connectionType;
    private boolean hasVibration;
    private int batteryLevel;
    private double sensitivity;
    public GameController() {
        controllerBrand = "GenericPad";
        connectionType = "USB";
        hasVibration = true;
        batteryLevel = 100;
        sensitivity = 1.0;
    }
    public GameController(String controllerBrand, String connectionType,
                          boolean hasVibration, int batteryLevel, double sensitivity) {
        this.controllerBrand = controllerBrand;
        this.connectionType = connectionType;
        this.hasVibration = hasVibration;
        if (batteryLevel < 0) {
            this.batteryLevel = 0;
        } else if (batteryLevel > 100) {
            this.batteryLevel = 100;
        } else {
            this.batteryLevel = batteryLevel;
        }
        if (sensitivity < 0.1) {
            this.sensitivity = 0.1;
        } else if (sensitivity > 3.0) {
            this.sensitivity = 3.0;
        } else {
            this.sensitivity = sensitivity;
        }
    }
    public GameController(String brand, String connectionType) {
        this.controllerBrand = brand;
        this.connectionType = connectionType;
        this.hasVibration = true;
        this.batteryLevel = 100;
        this.sensitivity = 1.0;
    }
    public void calibrateController() {
        System.out.println("Calibrating " + controllerBrand + " controller...");
    }
    public void displayConfiguration() {
        System.out.println("Controller Brand: " + controllerBrand);
        System.out.println("Connection Type: " + connectionType);
        System.out.println("Has Vibration: " + hasVibration);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Sensitivity: " + sensitivity);
        System.out.println();
    }
    public void testVibration() {
        if (hasVibration) {
            System.out.println("*BUZZ* Vibration test successful!");
        } else {
            System.out.println("Vibration disabled on this controller.");
        }
    }
    public static void main(String[] args) {
        System.out.println("=== GAMING CONTROLLER SETUP ===\n");
        GameController defaultController = new GameController();
        System.out.println("Default Controller:");
        defaultController.displayConfiguration();
        defaultController.calibrateController();
        defaultController.testVibration();
        GameController customController = new GameController("ProGamerX", "Wireless",
                false, 85, 2.5);
        System.out.println("Custom Controller:");
        customController.displayConfiguration();
        customController.calibrateController();
        customController.testVibration();
        GameController simpleController = new GameController("MiniPad", "Bluetooth");
        System.out.println("Convenience Constructor Controller:");
        simpleController.displayConfiguration();
        simpleController.calibrateController();
        simpleController.testVibration();
        System.out.println("=== COMPARISON ===");
        System.out.println("Default brand: " + defaultController.controllerBrand);
        System.out.println("Custom brand: " + customController.controllerBrand);
        System.out.println("Convenience brand: " + simpleController.controllerBrand);
    }
}
