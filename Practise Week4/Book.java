public class Book {
    String title;
    String author;
    double price;
    Book() {
        title = "Unknown Title";
        author = "Unknown Author";
        price = 0.0;
    }
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
    public static void main(String[] args) {
        Book book1 = new Book();
        Book book2 = new Book("The Alchemist", "Paulo Coelho", 499.50);
        System.out.println("Book 1 details:");
        book1.display();
        System.out.println("Book 2 details:");
        book2.display();
    }
}
