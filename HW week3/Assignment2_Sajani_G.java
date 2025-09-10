/**
 * Assignment 2: Online Shopping Cart System
 * Demonstrates Object Relationships and Method Interaction
 */
import java.util.*;
class Product {
    private String productId;
    private String productName;
    private double price;
    private String category;
    private int stockQuantity;
    // Static members
    private static int totalProducts = 0;
    private static String[] categories = {"Electronics", "Clothing", "Books", "Food"};
    // Constructor
    public Product(String productId, String productName, double price, String category, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.stockQuantity = stockQuantity;
        totalProducts++;
    }
    // Getters
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public int getStockQuantity() { return stockQuantity; }
    // Update stock
    public void reduceStock(int quantity) {
        if (quantity > 0 && quantity <= stockQuantity) {
            stockQuantity -= quantity;
        }
    }
    public void increaseStock(int quantity) {
        if (quantity > 0) {
            stockQuantity += quantity;
        }
    }
    // Static methods
    public static Product findProductById(Product[] products, String productId) {
        for (Product p : products) {
            if (p != null && p.getProductId().equals(productId)) {
                return p;
            }
        }
        return null;
    }
    public static void getProductsByCategory(Product[] products, String category) {
        System.out.println("\nProducts in category: " + category);
        for (Product p : products) {
            if (p != null && p.getCategory().equalsIgnoreCase(category)) {
                System.out.println(p.getProductId() + " - " + p.getProductName() + " ($" + p.getPrice() + ")");
            }
        }
    }
    public static int getTotalProducts() {
        return totalProducts;
    }
}
class ShoppingCart {
    private String cartId;
    private String customerName;
    private Product[] products;
    private int[] quantities;
    private double cartTotal;
    private int itemCount;
    // Constructor
    public ShoppingCart(String cartId, String customerName, int capacity) {
        this.cartId = cartId;
        this.customerName = customerName;
        this.products = new Product[capacity];
        this.quantities = new int[capacity];
        this.cartTotal = 0.0;
        this.itemCount = 0;
    }
    // Add product
    public void addProduct(Product product, int quantity) {
        if (product != null && quantity > 0 && product.getStockQuantity() >= quantity) {
            products[itemCount] = product;
            quantities[itemCount] = quantity;
            cartTotal += product.getPrice() * quantity;
            product.reduceStock(quantity);
            itemCount++;
            System.out.println(quantity + " x " + product.getProductName() + " added to cart.");
        } else {
            System.out.println("Cannot add product. Invalid quantity or out of stock.");
        }
    }
    // Remove product
    public void removeProduct(String productId) {
        for (int i = 0; i < itemCount; i++) {
            if (products[i].getProductId().equals(productId)) {
                cartTotal -= products[i].getPrice() * quantities[i];
                products[i].increaseStock(quantities[i]);
                System.out.println(products[i].getProductName() + " removed from cart.");
                products[i] = null;
                quantities[i] = 0;
                return;
            }
        }
        System.out.println("Product not found in cart.");
    }
    // Calculate total
    public void calculateTotal() {
        System.out.println("Cart Total: $" + cartTotal);
    }
    // Display cart
    public void displayCart() {
        System.out.println("\n--- Cart Details ---");
        System.out.println("Customer: " + customerName);
        for (int i = 0; i < itemCount; i++) {
            if (products[i] != null) {
                System.out.println(products[i].getProductName() + " x " + quantities[i] + " = $" + (products[i].getPrice() * quantities[i]));
            }
        }
        System.out.println("Total: $" + cartTotal);
    }
    // Checkout
    public void checkout() {
        System.out.println("\nCheckout complete for " + customerName + ". Final Bill: $" + cartTotal);
        cartTotal = 0.0;
        products = new Product[products.length]; // reset
        quantities = new int[quantities.length];
        itemCount = 0;
    }
}
public class Assignment2_Sajani_G{
    public static void main(String[] args) {
        // Create products
        Product[] products = {
            new Product("P1", "Laptop", 50000, "Electronics", 5),
            new Product("P2", "T-Shirt", 500, "Clothing", 10),
            new Product("P3", "Novel", 300, "Books", 7),
            new Product("P4", "Burger", 150, "Food", 15)
        };
        // Browse by category
        Product.getProductsByCategory(products, "Electronics");
        Product.getProductsByCategory(products, "Food");
        // Create a shopping cart
        ShoppingCart cart = new ShoppingCart("C1", "Alice", 10);
        // Add products
        cart.addProduct(Product.findProductById(products, "P1"), 1);
        cart.addProduct(Product.findProductById(products, "P4"), 2);
        // Display cart
        cart.displayCart();
        // Remove one item
        cart.removeProduct("P4");
        // Recalculate
        cart.calculateTotal();
        // Checkout
        cart.checkout();
        System.out.println("\nTotal Products Created: " + Product.getTotalProducts());
    }
}
