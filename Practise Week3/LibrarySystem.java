import java.util.Scanner;
class Book {
    private String title;
    private String author;
    private String isbn;
    private double price;
    private int quantity;
    public Book(String title, String author, String isbn, double price, int quantity) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.quantity = quantity;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public double getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getTotalValue() {
        return price * quantity;
    }
    public void displayBook() {
        System.out.println("Title: " + title + ", Author: " + author + ", ISBN: " + isbn + ", Price: " + price + ", Quantity: " + quantity);
    }
}
class Library {
    private String libraryName;
    private Book[] books;
    private int totalBooks;
    public Library(String libraryName, int size) {
        this.libraryName = libraryName;
        this.books = new Book[size];
        this.totalBooks = 0;
    }
    public void addBook(Book book) {
        if (totalBooks < books.length) {
            books[totalBooks++] = book;
            System.out.println("Book added to library: " + book.getTitle());
        } else {
            System.out.println("Library is full.");
        }
    }
    public void searchBook(String keyword) {
        boolean found = false;
        for (int i = 0; i < totalBooks; i++) {
            if (books[i].getTitle().equalsIgnoreCase(keyword) || books[i].getAuthor().equalsIgnoreCase(keyword)) {
                books[i].displayBook();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No book found for: " + keyword);
        }
    }
    public void displayInventory() {
        System.out.println("\n--- " + libraryName + " Inventory ---");
        for (int i = 0; i < totalBooks; i++) {
            books[i].displayBook();
        }
        if (totalBooks == 0) {
            System.out.println("No books in the library.");
        }
    }
    public double calculateTotalValue() {
        double total = 0;
        for (int i = 0; i < totalBooks; i++) {
            total += books[i].getTotalValue();
        }
        return total;
    }
}
public class LibrarySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library("City Library", 100);
        boolean running = true;
        while (running) {
            System.out.println("\n--- LIBRARY MENU ---");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Calculate Total Value");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int quantity = scanner.nextInt();
                    Book book = new Book(title, author, isbn, price, quantity);
                    library.addBook(book);
                    break;
                case 2:
                    System.out.print("Enter Title or Author to search: ");
                    String keyword = scanner.nextLine();
                    library.searchBook(keyword);
                    break;
                case 3:
                    library.displayInventory();
                    break;
                case 4:
                    System.out.println("Total value of all books: " + library.calculateTotalValue());
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting Library System...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}

