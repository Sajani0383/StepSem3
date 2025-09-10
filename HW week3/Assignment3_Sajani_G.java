/**
 * Assignment 3: Hotel Reservation System
 * Demonstrates Multiple Classes with Complex Interactions
 */
import java.util.*;
class Room {
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean isAvailable;
    private int maxOccupancy;
    public Room(String roomNumber, String roomType, double pricePerNight, int maxOccupancy) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.maxOccupancy = maxOccupancy;
        this.isAvailable = true;
    }
    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }
}
class Guest {
    private String guestId;
    private String guestName;
    private String phoneNumber;
    private String email;
    private String[] bookingHistory;
    private int historyCount;
    public Guest(String guestId, String guestName, String phoneNumber, String email, int maxBookings) {
        this.guestId = guestId;
        this.guestName = guestName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.bookingHistory = new String[maxBookings];
        this.historyCount = 0;
    }
    public String getGuestId() { return guestId; }
    public String getGuestName() { return guestName; }
    public void addBookingHistory(String bookingId) {
        if (historyCount < bookingHistory.length) {
            bookingHistory[historyCount++] = bookingId;
        }
    }
    public void showBookingHistory() {
        System.out.println("Booking history of " + guestName + ":");
        for (int i = 0; i < historyCount; i++) {
            System.out.println("- " + bookingHistory[i]);
        }
    }
}
class Booking {
    private String bookingId;
    private Guest guest;
    private Room room;
    private String checkInDate;
    private String checkOutDate;
    private double totalAmount;
    private static int totalBookings = 0;
    private static double hotelRevenue = 0;
    private static String hotelName = "Sunrise Hotel";
    public Booking(Guest guest, Room room, String checkInDate, String checkOutDate) {
        this.bookingId = "B" + (totalBookings + 1);
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = calculateBill();
        totalBookings++;
        hotelRevenue += totalAmount;
        room.setAvailable(false);
        guest.addBookingHistory(bookingId);
    }
    private double calculateBill() {
        return room.getPricePerNight() * 2; // Assume 2 nights stay for simplicity
    }
    public static void makeReservation(Guest guest, Room room, String checkIn, String checkOut) {
        if (room.isAvailable()) {
            Booking b = new Booking(guest, room, checkIn, checkOut);
            System.out.println("Reservation successful! Booking ID: " + b.bookingId + " for " + guest.getGuestName());
        } else {
            System.out.println("Room " + room.getRoomNumber() + " is not available.");
        }
    }
    public static void cancelReservation(Room room) {
        if (!room.isAvailable()) {
            room.setAvailable(true);
            System.out.println("Reservation cancelled. Room " + room.getRoomNumber() + " is now available.");
        }
    }
    public static void checkAvailability(Room[] rooms) {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r.getRoomNumber() + " - " + r.getRoomType() + " ($" + r.getPricePerNight() + ")");
            }
        }
    }
    public static double getTotalRevenue() { return hotelRevenue; }
    public static int getTotalBookings() { return totalBookings; }
    public static String getHotelName() { return hotelName; }
}
public class Assignment3_Sajani_G {
    public static void main(String[] args) {
        // Create rooms
        Room[] rooms = {
            new Room("R101", "Single", 2000, 1),
            new Room("R102", "Double", 3500, 2),
            new Room("R103", "Suite", 6000, 4)
        };
        // Create guests
        Guest g1 = new Guest("G1", "Alice", "1234567890", "alice@mail.com", 5);
        Guest g2 = new Guest("G2", "Bob", "9876543210", "bob@mail.com", 5);
        // Check availability before booking
        Booking.checkAvailability(rooms);
        // Make reservations
        Booking.makeReservation(g1, rooms[0], "2025-09-10", "2025-09-12");
        Booking.makeReservation(g2, rooms[1], "2025-09-11", "2025-09-13");
        // Try booking an already booked room
        Booking.makeReservation(g2, rooms[0], "2025-09-15", "2025-09-17");
        // Show booking history
        g1.showBookingHistory();
        g2.showBookingHistory();
        // Cancel a reservation
        Booking.cancelReservation(rooms[0]);
        // Check availability again
        Booking.checkAvailability(rooms);
        // Hotel revenue report
        System.out.println("\nHotel: " + Booking.getHotelName());
        System.out.println("Total Bookings: " + Booking.getTotalBookings());
        System.out.println("Total Revenue: " + Booking.getTotalRevenue());
    }
}
