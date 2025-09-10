/**
 * Assignment 8: Hospital Patient Management System
 * Demonstrates Object Relationships, Patient Records, Appointments, and Billing
 */
import java.util.*;
class Patient {
    private String patientId;
    private String patientName;
    private int age;
    private String gender;
    private String contactInfo;
    private String[] medicalHistory;
    private String[] currentTreatments;
    private static int totalPatients = 0;
    public Patient(String patientId, String patientName, int age, String gender, String contactInfo) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.contactInfo = contactInfo;
        this.medicalHistory = new String[5];
        this.currentTreatments = new String[5];
        totalPatients++;
    }
    public void updateTreatment(String treatment) {
        for (int i = 0; i < currentTreatments.length; i++) {
            if (currentTreatments[i] == null) {
                currentTreatments[i] = treatment;
                System.out.println("Treatment added for " + patientName + ": " + treatment);
                return;
            }
        }
    }
    public void dischargePatient() {
        System.out.println(patientName + " discharged from hospital.");
        currentTreatments = new String[5];
    }
    public String getPatientName() { return patientName; }
    public String getPatientId() { return patientId; }
    public static int getTotalPatients() { return totalPatients; }
}
class Doctor {
    private String doctorId;
    private String doctorName;
    private String specialization;
    private String[] availableSlots;
    private int patientsHandled;
    private double consultationFee;
    public Doctor(String doctorId, String doctorName, String specialization, double consultationFee) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.availableSlots = new String[] {"10:00AM", "11:00AM", "2:00PM"};
        this.patientsHandled = 0;
        this.consultationFee = consultationFee;
    }
    public String getDoctorName() { return doctorName; }
    public double getConsultationFee() { return consultationFee; }
    public void incrementPatients() { patientsHandled++; }
}
class Appointment {
    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String appointmentDate;
    private String appointmentTime;
    private String status;
    private static int totalAppointments = 0;
    private static String hospitalName = "City Care Hospital";
    private static double totalRevenue = 0.0;
    public Appointment(String appointmentId, Patient patient, Doctor doctor, 
                       String date, String time, String type) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = date;
        this.appointmentTime = time;
        this.status = "Scheduled";
        totalAppointments++;
        generateBill(type);
    }
    public void cancelAppointment() {
        this.status = "Cancelled";
        System.out.println("Appointment " + appointmentId + " cancelled.");
    }
    private void generateBill(String type) {
        double amount = doctor.getConsultationFee();
        if (type.equals("Follow-up")) {
            amount *= 0.5;
        } else if (type.equals("Emergency")) {
            amount *= 2.0;
        }
        totalRevenue += amount;
        doctor.incrementPatients();
        System.out.println("Bill Generated for Appointment " + appointmentId + ": " + amount);
    }
    public static void generateHospitalReport() {
        System.out.println("\n=== Hospital Report ===");
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Total Patients: " + Patient.getTotalPatients());
        System.out.println("Total Appointments: " + totalAppointments);
        System.out.println("Total Revenue: " + totalRevenue);
    }
}
public class Assignment8_Sajani_G {
    public static void main(String[] args) {
        Patient p1 = new Patient("P101", "Alice", 30, "Female", "1234567890");
        Patient p2 = new Patient("P102", "Bob", 45, "Male", "9876543210");
        Doctor d1 = new Doctor("D201", "Dr. Smith", "Cardiologist", 500);
        Doctor d2 = new Doctor("D202", "Dr. Johnson", "Orthopedic", 400);
        Appointment a1 = new Appointment("A301", p1, d1, "2025-09-10", "10:00AM", "Consultation");
        Appointment a2 = new Appointment("A302", p2, d2, "2025-09-11", "11:00AM", "Follow-up");
        Appointment a3 = new Appointment("A303", p1, d1, "2025-09-12", "2:00PM", "Emergency");
        p1.updateTreatment("Blood Pressure Monitoring");
        p2.updateTreatment("Fracture Treatment");
        a2.cancelAppointment();
        p1.dischargePatient();
        Appointment.generateHospitalReport();
    }
}
