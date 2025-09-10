/**
 * Assignment 1: Personal Finance Manager
 * Demonstrates Classes, Objects, Encapsulation, Static Members, and Basic OOP
 */
import java.util.*;
class PersonalAccount {
    // Private instance variables
    private String accountHolderName;
    private String accountNumber;
    private double currentBalance;
    private double totalIncome;
    private double totalExpenses;
    // Static variables
    private static int totalAccounts = 0;
    private static String bankName = "Default Bank";
    // Constructor
    public PersonalAccount(String accountHolderName) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = generateAccountNumber();
        this.currentBalance = 0.0;
        this.totalIncome = 0.0;
        this.totalExpenses = 0.0;
        totalAccounts++;
    }
    /** Adds income to the account */
    public void addIncome(double amount, String description) {
        if (amount <= 0) {
            System.out.println("Invalid income amount!");
            return;
        }
        currentBalance += amount;
        totalIncome += amount;
        System.out.println(description + " credited: " + amount);
    }
    /** Adds expense from the account */
    public void addExpense(double amount, String description) {
        if (amount <= 0 || amount > currentBalance) {
            System.out.println("Invalid expense or insufficient balance!");
            return;
        }
        currentBalance -= amount;
        totalExpenses += amount;
        System.out.println(description + " debited: " + amount);
    }
    /** Calculates savings */
    public double calculateSavings() {
        return totalIncome - totalExpenses;
    }
    /** Displays account summary */
    public void displayAccountSummary() {
        System.out.println("\n--- Account Summary ---");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + currentBalance);
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expenses: " + totalExpenses);
        System.out.println("Savings: " + calculateSavings());
    }
    // ---------- Static Methods ----------
    public static void setBankName(String name) {
        bankName = name;
    }
    public static int getTotalAccounts() {
        return totalAccounts;
    }
    private static String generateAccountNumber() {
        return "ACCT" + (1000 + totalAccounts + 1);
    }
}
// -------- Main Class --------
public class Assignment1_Sajani_G {
    public static void main(String[] args) {
        // Set bank name (static)
        PersonalAccount.setBankName("National Bank of Java");
        // Create 3 accounts
        PersonalAccount acc1 = new PersonalAccount("Alice");
        PersonalAccount acc2 = new PersonalAccount("Bob");
        PersonalAccount acc3 = new PersonalAccount("Charlie");
        // Perform transactions
        acc1.addIncome(5000, "Salary");
        acc1.addExpense(1200, "Groceries");
        acc2.addIncome(7000, "Freelance Work");
        acc2.addExpense(2500, "Rent");
        acc3.addIncome(10000, "Business Profit");
        acc3.addExpense(4000, "Travel");
        // Display summaries
        acc1.displayAccountSummary();
        acc2.displayAccountSummary();
        acc3.displayAccountSummary();
        // Static demonstration
        System.out.println("\nTotal Accounts Created: " + PersonalAccount.getTotalAccounts());
    }
}
