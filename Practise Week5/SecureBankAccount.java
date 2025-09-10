public class SecureBankAccount {
    private String accountNumber;
    private double balance;
    private int pin;
    private boolean isLocked;
    private int failedAttempts;
    private static final int MAX_FAILED_ATTEMPTS = 3;
    private static final double MIN_BALANCE = 0.0;
    public SecureBankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = Math.max(initialBalance, MIN_BALANCE);
        this.pin = 0;
        this.isLocked = false;
        this.failedAttempts = 0;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        if (isLocked) {
            System.out.println("Account is locked. Cannot display balance.");
            return -1;
        }
        return balance;
    }
    public boolean isAccountLocked() {
        return isLocked;
    }
    public void setPin(int oldPin, int newPin) {
        if (this.pin == oldPin) {
            this.pin = newPin;
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Incorrect old PIN.");
        }
    }
    public boolean validatePin(int enteredPin) {
        if (isLocked) {
            System.out.println("Account is locked.");
            return false;
        }
        if (this.pin == enteredPin) {
            resetFailedAttempts();
            return true;
        } else {
            incrementFailedAttempts();
            System.out.println("Invalid PIN.");
            return false;
        }
    }
    public void unlockAccount(int correctPin) {
        if (this.pin == correctPin) {
            isLocked = false;
            resetFailedAttempts();
            System.out.println("Account unlocked successfully.");
        } else {
            System.out.println("Incorrect PIN. Cannot unlock account.");
        }
    }
    public void deposit(double amount, int pin) {
        if (validatePin(pin)) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount + " | New Balance: " + balance);
            } else {
                System.out.println("Invalid deposit amount.");
            }
        }
    }
    public void withdraw(double amount, int pin) {
        if (validatePin(pin)) {
            if (amount > 0 && balance - amount >= MIN_BALANCE) {
                balance -= amount;
                System.out.println("Withdrew: " + amount + " | New Balance: " + balance);
            } else {
                System.out.println("Insufficient funds or invalid amount.");
            }
        }
    }
    public void transfer(SecureBankAccount target, double amount, int pin) {
        if (validatePin(pin)) {
            if (amount > 0 && balance - amount >= MIN_BALANCE) {
                balance -= amount;
                target.balance += amount;
                System.out.println("Transferred: " + amount + " to " + target.getAccountNumber());
            } else {
                System.out.println("Transfer failed. Insufficient funds or invalid amount.");
            }
        }
    }
    private void lockAccount() {
        isLocked = true;
        System.out.println("Account locked due to multiple failed attempts.");
    }
    private void resetFailedAttempts() {
        failedAttempts = 0;
    }
    private void incrementFailedAttempts() {
        failedAttempts++;
        if (failedAttempts >= MAX_FAILED_ATTEMPTS) {
            lockAccount();
        }
    }
    public static void main(String[] args) {
        SecureBankAccount acc1 = new SecureBankAccount("ACC123", 500.0);
        SecureBankAccount acc2 = new SecureBankAccount("ACC456", 300.0);
        // acc1.balance = 10000; // not allowed
        // acc1.pin = 1234;      // not allowed
        acc1.setPin(0, 1234);
        acc2.setPin(0, 5678);
        acc1.deposit(200, 1234);
        acc1.withdraw(100, 1234);
        acc1.transfer(acc2, 150, 1234);
        acc1.withdraw(1000, 1234);
        acc1.validatePin(1111);
        acc1.validatePin(2222);
        acc1.validatePin(3333);
        acc1.deposit(50, 1234);
        acc1.unlockAccount(1234);
        acc1.deposit(50, 1234);
    }
}
