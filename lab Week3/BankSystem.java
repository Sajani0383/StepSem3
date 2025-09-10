import java.util.Scanner;
class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private static int totalAccounts = 0;
    public BankAccount(String accountHolderName, double initialDeposit) {
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
        this.accountNumber = generateAccountNumber();
        totalAccounts++;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
    public void displayAccountInfo() {
        System.out.println("-------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Balance        : " + balance);
        System.out.println("-------------------------");
    }
    private static String generateAccountNumber() {
        return "ACC" + String.format("%03d", totalAccounts + 1);
    }
    public static int getTotalAccounts() {
        return totalAccounts;
    }
}
public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount[] accounts = new BankAccount[3];
        accounts[0] = new BankAccount("Alice", 1000);
        accounts[1] = new BankAccount("Bob", 2000);
        accounts[2] = new BankAccount("Charlie", 500);
        accounts[0].deposit(500);
        accounts[1].withdraw(1000);
        accounts[2].withdraw(1000);
        for (int i = 0; i < accounts.length; i++) {
            accounts[i].displayAccountInfo();
        }
        System.out.println("Total Accounts Created: " + BankAccount.getTotalAccounts());
        sc.close();
    }
}
