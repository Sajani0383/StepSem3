/**
 * Assignment 6: Employee Payroll and Attendance System
 * Demonstrates Payroll, Attendance, and Performance Tracking
 */
import java.util.*;
class Employee {
    private String empId;
    private String empName;
    private String department;
    private String designation;
    private double baseSalary;
    private String joinDate;
    private boolean[] attendanceRecord;
    private String type; // Full-time, Part-time, Contract
    private static int totalEmployees = 0;
    private static String companyName = "TechCorp";
    private static double totalSalaryExpense = 0.0;
    private static int workingDaysPerMonth = 30;
    public Employee(String empId, String empName, String department, String designation,
                    double baseSalary, String joinDate, String type) {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.designation = designation;
        this.baseSalary = baseSalary;
        this.joinDate = joinDate;
        this.type = type;
        this.attendanceRecord = new boolean[workingDaysPerMonth];
        totalEmployees++;
    }
    public void markAttendance(int day, boolean present) {
        if (day >= 1 && day <= workingDaysPerMonth) {
            attendanceRecord[day - 1] = present;
        } else {
            System.out.println("Invalid day for attendance.");
        }
    }
    public double calculateSalary() {
        int presentDays = 0;
        for (boolean present : attendanceRecord) {
            if (present) presentDays++;
        }
        double dailyRate = baseSalary / workingDaysPerMonth;
        double salary = presentDays * dailyRate;

        if (type.equalsIgnoreCase("Part-time")) {
            salary *= 0.6; // 60% of full-time salary
        } else if (type.equalsIgnoreCase("Contract")) {
            salary *= 0.8; // 80% of full-time salary
        }

        totalSalaryExpense += salary;
        return salary;
    }
    public double calculateBonus() {
        int presentDays = 0;
        for (boolean present : attendanceRecord) {
            if (present) presentDays++;
        }
        if (presentDays >= workingDaysPerMonth * 0.9) {
            return baseSalary * 0.1; // 10% bonus for good attendance
        }
        return 0.0;
    }
    public void generatePaySlip() {
        double salary = calculateSalary();
        double bonus = calculateBonus();
        System.out.println("\n--- Pay Slip ---");
        System.out.println("Employee: " + empName);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Calculated Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Pay: " + (salary + bonus));
    }
    public void requestLeave(int days) {
        System.out.println(empName + " requested " + days + " days of leave.");
    }
    // ---------- Static Reports ----------
    public static void calculateCompanyPayroll() {
        System.out.println("Total Company Payroll Expense: " + totalSalaryExpense);
    }
    public static void getAttendanceReport(Employee[] employees) {
        System.out.println("\n--- Attendance Report ---");
        for (Employee e : employees) {
            int presentDays = 0;
            for (boolean p : e.attendanceRecord) {
                if (p) presentDays++;
            }
            System.out.println(e.empName + ": " + presentDays + " days present.");
        }
    }
}
class Department {
    private String deptId;
    private String deptName;
    private Employee manager;
    private Employee[] employees;
    private double budget;
    public Department(String deptId, String deptName, Employee manager, double budget, int capacity) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.manager = manager;
        this.budget = budget;
        this.employees = new Employee[capacity];
    }
    public void addEmployee(Employee e, int index) {
        if (index >= 0 && index < employees.length) {
            employees[index] = e;
        }
    }
    public void getDepartmentWiseExpenses() {
        double total = 0.0;
        for (Employee e : employees) {
            if (e != null) total += e.calculateSalary();
        }
        System.out.println("Total expenses for Department " + deptName + ": " + total);
    }
}
public class Assignment6_Sajani_G {
    public static void main(String[] args) {
        // Employees
        Employee e1 = new Employee("E1", "Alice", "IT", "Developer", 30000, "2022-01-01", "Full-time");
        Employee e2 = new Employee("E2", "Bob", "HR", "Recruiter", 20000, "2023-02-01", "Part-time");
        Employee e3 = new Employee("E3", "Charlie", "IT", "Tester", 25000, "2023-03-01", "Contract");
        // Mark attendance
        for (int i = 1; i <= 28; i++) e1.markAttendance(i, true);
        for (int i = 1; i <= 20; i++) e2.markAttendance(i, true);
        for (int i = 1; i <= 25; i++) e3.markAttendance(i, true);
        // Department
        Department itDept = new Department("D1", "IT", e1, 100000, 2);
        itDept.addEmployee(e1, 0);
        itDept.addEmployee(e3, 1);
        // PaySlips
        e1.generatePaySlip();
        e2.generatePaySlip();
        e3.generatePaySlip();
        // Reports
        itDept.getDepartmentWiseExpenses();
        Employee.calculateCompanyPayroll();
        Employee.getAttendanceReport(new Employee[]{e1, e2, e3});
        // Leave request
        e2.requestLeave(3);
    }
}
