/**
 * Assignment 5: Library Management System with Fine Calculation
 * Demonstrates Member & Book Management with Business Logic
 */

import java.util.*;
class Book {
    private String bookId;
    private String title;
    private String author;
    private String isbn;
    private String category;
    private boolean isIssued;
    private String issueDate;
    private String dueDate;
    // static variables
    private static int totalBooks = 0;
    private static int totalMembers = 0;
    private static String libraryName = "Central Library";
    private static double finePerDay = 2.0;
    private static int maxBooksAllowed = 3;
    public Book(String bookId, String title, String author, String isbn, String category) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.isIssued = false;
        this.issueDate = "";
        this.dueDate = "";
        totalBooks++;
    }
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getCategory() { return category; }
    public boolean isIssued() { return isIssued; }
    public void setIssued(boolean status) { this.isIssued = status; }
    public void setIssueDate(String date) { this.issueDate = date; }
    public void setDueDate(String date) { this.dueDate = date; }
    // static getters
    public static String getLibraryName() { return libraryName; }
    public static int getTotalBooks() { return totalBooks; }
    public static double getFinePerDay() { return finePerDay; }
    public static int getMaxBooksAllowed() { return maxBooksAllowed; }
}
class Member {
    private String memberId;
    private String memberName;
    private String memberType;
    private Book[] booksIssued;
    private int issuedCount;
    private double totalFines;
    private String membershipDate;
    public Member(String memberId, String memberName, String memberType, String membershipDate) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.memberType = memberType;
        this.membershipDate = membershipDate;
        this.booksIssued = new Book[Book.getMaxBooksAllowed()];
        this.issuedCount = 0;
        this.totalFines = 0.0;
    }
    public void issueBook(Book book, String issueDate, String dueDate) {
        if (issuedCount >= Book.getMaxBooksAllowed()) {
            System.out.println(memberName + " cannot issue more than " + Book.getMaxBooksAllowed() + " books.");
            return;
        }
        if (book.isIssued()) {
            System.out.println("Book " + book.getTitle() + " is already issued.");
            return;
        }
        booksIssued[issuedCount++] = book;
        book.setIssued(true);
        book.setIssueDate(issueDate);
        book.setDueDate(dueDate);
        System.out.println(memberName + " issued book: " + book.getTitle());
    }
    public void returnBook(String bookId, int overdueDays) {
        for (int i = 0; i < issuedCount; i++) {
            if (booksIssued[i] != null && booksIssued[i].getBookId().equals(bookId)) {
                booksIssued[i].setIssued(false);
                System.out.println(memberName + " returned book: " + booksIssued[i].getTitle());
                if (overdueDays > 0) {
                    double fine = overdueDays * Book.getFinePerDay();
                    totalFines += fine;
                    System.out.println("Fine for late return: " + fine);
                }
                booksIssued[i] = null;
                return;
            }
        }
        System.out.println("Book not found in " + memberName + "'s issued list.");
    }
    public void displayMemberInfo() {
        System.out.println("Member: " + memberName + " | Type: " + memberType + " | Fines: " + totalFines);
    }
}
public class Assignment5_Sajani_G {
    public static void main(String[] args) {
        System.out.println("Welcome to " + Book.getLibraryName());
        Book b1 = new Book("B101", "Java Basics", "James", "ISBN111", "Programming");
        Book b2 = new Book("B102", "Data Structures", "Mark", "ISBN222", "CS");
        Book b3 = new Book("B103", "Chemistry", "John", "ISBN333", "Science");
        Member m1 = new Member("M1", "Alice", "Student", "2023-01-01");
        Member m2 = new Member("M2", "Bob", "Faculty", "2022-12-15");
        m1.issueBook(b1, "2025-09-01", "2025-09-10");
        m1.issueBook(b2, "2025-09-02", "2025-09-12");
        m1.returnBook("B101", 3);
        m2.issueBook(b3, "2025-09-03", "2025-09-15");
        m2.returnBook("B103", 0);
        m1.displayMemberInfo();
        m2.displayMemberInfo();
        System.out.println("Total Books: " + Book.getTotalBooks());
    }
}
