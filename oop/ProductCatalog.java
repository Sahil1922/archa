import java.util.*;

// Abstract class Product
abstract class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Abstract methods
    abstract double calculateDiscount();
    abstract double calculateTax();
}

// Interface Returnable
interface Returnable {
    void returnPolicy();
}

// Electronics class
class Electronics extends Product implements Returnable {

    public Electronics(String name, double price) {
        super(name, price);
    }

    // Variable discount (example: 10%)
    double calculateDiscount() {
        return price * 0.10;
    }

    // 15% tax
    double calculateTax() {
        return price * 0.15;
    }

    public void returnPolicy() {
        System.out.println(name + ": Return within 7 days");
    }
}

// Clothing class
class Clothing extends Product implements Returnable {

    public Clothing(String name, double price) {
        super(name, price);
    }

    // Fixed discount (example: ₹100)
    double calculateDiscount() {
        return 100;
    }

    // 5% tax
    double calculateTax() {
        return price * 0.05;
    }

    public void returnPolicy() {
        System.out.println(name + ": Return within 3 days");
    }
}

// Grocery class
class Grocery extends Product {

    public Grocery(String name, double price) {
        super(name, price);
    }

    // No discount
    double calculateDiscount() {
        return 0;
    }

    // 2% tax
    double calculateTax() {
        return price * 0.02;
    }
}

// Main class
public class ProductCatalog {

    public static void main(String[] args) {

        // List of Product references (Polymorphism)
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Electronics("Laptop", 50000));
        products.add(new Clothing("Shirt", 2000));
        products.add(new Grocery("Rice", 1000));

        // Process all products
        for (Product p : products) {

            double discount = p.calculateDiscount();
            double tax = p.calculateTax();
            double finalPrice = p.price - discount + tax;

            System.out.println("\nProduct: " + p.name);
            System.out.println("Original Price: " + p.price);
            System.out.println("Discount: " + discount);
            System.out.println("Tax: " + tax);
            System.out.println("Final Price: " + finalPrice);

            // Check if returnable
            if (p instanceof Returnable) {
                ((Returnable) p).returnPolicy();
            }
        }
    }
}