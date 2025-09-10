/**
 * Assignment 4: Student Grade Management System
 * Demonstrates Static vs Instance Members and Data Processing
 */
import java.util.*;
class Subject {
    private String subjectCode;
    private String subjectName;
    private int credits;
    private String instructor;
    public Subject(String subjectCode, String subjectName, int credits, String instructor) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
        this.instructor = instructor;
    }
    public String getSubjectName() { return subjectName; }
}
class Student {
    private String studentId;
    private String studentName;
    private String className;
    private String[] subjects;
    private double[] marks;
    private double gpa;
    private static int totalStudents = 0;
    private static String schoolName = "Springfield High School";
    private static String[] gradingScale = {"A", "B", "C", "D", "F"};
    private static double passPercentage = 40.0;
    public Student(String studentId, String studentName, String className, String[] subjects) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.className = className;
        this.subjects = subjects;
        this.marks = new double[subjects.length];
        this.gpa = 0.0;
        totalStudents++;
    }
    public void addMarks(String subject, double score) {
        for (int i = 0; i < subjects.length; i++) {
            if (subjects[i].equals(subject)) {
                marks[i] = score;
            }
        }
    }
    public void calculateGPA() {
        double total = 0;
        for (double m : marks) {
            total += m;
        }
        double avg = total / marks.length;
        this.gpa = avg / 20; // scale GPA (0–5)
    }
    public void generateReportCard() {
        System.out.println("\nReport Card - " + studentName);
        for (int i = 0; i < subjects.length; i++) {
            String grade = getGrade(marks[i]);
            System.out.println(subjects[i] + ": " + marks[i] + " (" + grade + ")");
        }
        System.out.println("GPA: " + gpa);
        System.out.println("Promotion: " + (checkPromotionEligibility() ? "Eligible" : "Not Eligible"));
    }
    private String getGrade(double marks) {
        if (marks >= 80) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }
    public boolean checkPromotionEligibility() {
        double avg = 0;
        for (double m : marks) avg += m;
        avg = avg / marks.length;
        return avg >= passPercentage;
    }
    public double getAverage() {
        double total = 0;
        for (double m : marks) total += m;
        return total / marks.length;
    }
    public String getStudentName() { return studentName; }
    public double getGpa() { return gpa; }

    // ---------- Static Reporting Methods ----------
    public static void setGradingScale(String[] scale) {
        gradingScale = scale;
    }
    public static double calculateClassAverage(Student[] students) {
        double total = 0;
        for (Student s : students) {
            total += s.getAverage();
        }
        return total / students.length;
    }
    public static void getTopPerformers(Student[] students, int count) {
        Arrays.sort(students, (a, b) -> Double.compare(b.getGpa(), a.getGpa()));
        System.out.println("\nTop " + count + " Performers:");
        for (int i = 0; i < count && i < students.length; i++) {
            System.out.println((i + 1) + ". " + students[i].getStudentName() + " (GPA: " + students[i].getGpa() + ")");
        }
    }
    public static void generateSchoolReport(Student[] students) {
        System.out.println("\n--- School Report (" + schoolName + ") ---");
        System.out.println("Total Students: " + totalStudents);
        System.out.println("Class Average: " + calculateClassAverage(students));
    }
}
public class Assignment4_Sajani_G {
    public static void main(String[] args) {
        // Subjects offered
        String[] subjects = {"Math", "Science", "English"};
        // Students
        Student s1 = new Student("S1", "Alice", "10A", subjects);
        Student s2 = new Student("S2", "Bob", "10A", subjects);
        Student s3 = new Student("S3", "Charlie", "10A", subjects);
        // Add marks
        s1.addMarks("Math", 85);
        s1.addMarks("Science", 70);
        s1.addMarks("English", 90);
        s2.addMarks("Math", 40);
        s2.addMarks("Science", 55);
        s2.addMarks("English", 60);
        s3.addMarks("Math", 30);
        s3.addMarks("Science", 35);
        s3.addMarks("English", 45);
        // Calculate GPA
        s1.calculateGPA();
        s2.calculateGPA();
        s3.calculateGPA();
        // Generate report cards
        s1.generateReportCard();
        s2.generateReportCard();
        s3.generateReportCard();
        // Static reports
        Student[] allStudents = {s1, s2, s3};
        Student.getTopPerformers(allStudents, 2);
        Student.generateSchoolReport(allStudents);
    }
}
