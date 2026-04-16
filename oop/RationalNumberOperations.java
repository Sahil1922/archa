import java.util.*;

// Rational Number class
class Rational {

    private int p; // numerator
    private int q; // denominator

    // Constructor
    public Rational(int p, int q) {
        if (q == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.p = p;
        this.q = q;
        simplify();
    }

    // GCD method (Euclidean Algorithm)
    private int gcd(int a, int b) {
        if (b == 0)
            return Math.abs(a);
        return gcd(b, a % b);
    }

    // Simplify method
    private void simplify() {
        int g = gcd(p, q);
        p = p / g;
        q = q / g;

        // keep denominator positive
        if (q < 0) {
            p = -p;
            q = -q;
        }
    }

    // Addition
    public Rational add(Rational r) {
        int num = this.p * r.q + r.p * this.q;
        int den = this.q * r.q;
        return new Rational(num, den);
    }

    // Subtraction
    public Rational subtract(Rational r) {
        int num = this.p * r.q - r.p * this.q;
        int den = this.q * r.q;
        return new Rational(num, den);
    }

    // Multiplication
    public Rational multiply(Rational r) {
        int num = this.p * r.p;
        int den = this.q * r.q;
        return new Rational(num, den);
    }

    // Division
    public Rational divide(Rational r) {
        if (r.p == 0) {
            throw new ArithmeticException("Division by zero");
        }
        int num = this.p * r.q;
        int den = this.q * r.p;
        return new Rational(num, den);
    }

    // toString method
    public String toString() {
        return p + "/" + q;
    }
}

// Main class
public class RationalNumberOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter a, b, c, d: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        try {
            Rational r1 = new Rational(a, b);
            Rational r2 = new Rational(c, d);

            System.out.println("Simplified a/b: " + r1);
            System.out.println("Simplified c/d: " + r2);

            System.out.println("Addition: " + r1.add(r2));
            System.out.println("Subtraction: " + r1.subtract(r2));
            System.out.println("Multiplication: " + r1.multiply(r2));
            System.out.println("Division: " + r1.divide(r2));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}