import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public class SmartDevice {
    private final String deviceId;
    private final LocalDateTime manufacturingDate;
    private final String serialNumber;
    private String deviceName;
    private boolean enabled;
    private final LocalDateTime startupTime;
    private int hashedEncryptionKey;
    private int hashedAdminPassword;
    public SmartDevice(String deviceName) {
        this.deviceId = UUID.randomUUID().toString();
        this.manufacturingDate = LocalDateTime.now().minusMonths(6);
        this.serialNumber = UUID.randomUUID().toString().substring(0, 8);
        this.deviceName = deviceName;
        this.startupTime = LocalDateTime.now();
    }
    public String getDeviceId() {
        return deviceId;
    }
    public LocalDateTime getManufacturingDate() {
        return manufacturingDate;
    }
    public String getSerialNumber() {
        return serialNumber;
    }
    public long getUptime() {
        return ChronoUnit.SECONDS.between(startupTime, LocalDateTime.now());
    }
    public int getDeviceAge() {
        return (int) ChronoUnit.YEARS.between(manufacturingDate, LocalDateTime.now());
    }
    public void setEncryptionKey(String key) {
        if (key != null && key.length() >= 8) {
            this.hashedEncryptionKey = key.hashCode();
        } else {
            throw new IllegalArgumentException("Encryption key too weak");
        }
    }
    public void setAdminPassword(String password) {
        if (password != null && password.length() >= 6) {
            this.hashedAdminPassword = password.hashCode();
        } else {
            throw new IllegalArgumentException("Password too weak");
        }
    }
    public boolean validateEncryptionKey(String key) {
        return key != null && key.hashCode() == this.hashedEncryptionKey;
    }
    public boolean validateAdminPassword(String password) {
        return password != null && password.hashCode() == this.hashedAdminPassword;
    }
    public String getDeviceName() {
        return deviceName;
    }
    public void setDeviceName(String name) {
        this.deviceName = name;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    public Map<String, String> getPropertyInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("deviceId", "Read-Only");
        info.put("manufacturingDate", "Read-Only");
        info.put("serialNumber", "Read-Only");
        info.put("uptime", "Computed Read-Only");
        info.put("deviceAge", "Computed Read-Only");
        info.put("encryptionKey", "Write-Only");
        info.put("adminPassword", "Write-Only");
        info.put("deviceName", "Read-Write");
        info.put("isEnabled", "Read-Write");
        return info;
    }
    public void resetDevice() {
        this.hashedEncryptionKey = 0;
        this.hashedAdminPassword = 0;
        this.enabled = false;
        this.deviceName = "Unnamed";
    }
    public static void main(String[] args) {
        SmartDevice device1 = new SmartDevice("Sensor A");
        System.out.println("Device ID: " + device1.getDeviceId());
        System.out.println("Manufacturing Date: " + device1.getManufacturingDate());
        System.out.println("Serial Number: " + device1.getSerialNumber());
        System.out.println("Uptime: " + device1.getUptime());
        System.out.println("Device Age: " + device1.getDeviceAge());
        device1.setEncryptionKey("secureKey123");
        device1.setAdminPassword("admin123");
        System.out.println("Encryption Key Valid: " + device1.validateEncryptionKey("secureKey123"));
        System.out.println("Admin Password Valid: " + device1.validateAdminPassword("admin123"));
        System.out.println("Device Name: " + device1.getDeviceName());
        device1.setDeviceName("Updated Sensor");
        System.out.println("Updated Device Name: " + device1.getDeviceName());
        device1.setEnabled(true);
        System.out.println("Enabled: " + device1.isEnabled());
        SmartDevice device2 = new SmartDevice("Camera B");
        System.out.println("Device 2 ID: " + device2.getDeviceId());
        System.out.println("Device 2 Name: " + device2.getDeviceName());
        System.out.println("Property Info: " + device1.getPropertyInfo());
        device1.resetDevice();
        System.out.println("After reset: " + device1.getDeviceName() + ", Enabled: " + device1.isEnabled());
    }
}
