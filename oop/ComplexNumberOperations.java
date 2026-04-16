import java.util.*;

// Complex class
class Complex {

    private int rp; // real part
    private int ip; // imaginary part

    // Constructor
    public Complex(int rp, int ip) {
        this.rp = rp;
        this.ip = ip;
    }

    // Addition
    public Complex add(Complex c) {
        int real = this.rp + c.rp;
        int imag = this.ip + c.ip;
        return new Complex(real, imag);
    }

    // Subtraction
    public Complex subtract(Complex c) {
        int real = this.rp - c.rp;
        int imag = this.ip - c.ip;
        return new Complex(real, imag);
    }

    // Multiplication
    public Complex multiply(Complex c) {
        int real = this.rp * c.rp - this.ip * c.ip;
        int imag = this.rp * c.ip + this.ip * c.rp;
        return new Complex(real, imag);
    }

    // Division
    public Complex divide(Complex c) {

        int denominator = c.rp * c.rp + c.ip * c.ip;

        if (denominator == 0) {
            throw new ArithmeticException("Division by zero");
        }

        int real = (this.rp * c.rp + this.ip * c.ip) / denominator;
        int imag = (this.ip * c.rp - this.rp * c.ip) / denominator;

        return new Complex(real, imag);
    }

    // toString method
    public String toString() {
        if (ip >= 0)
            return rp + " + " + ip + "i";
        else
            return rp + " - " + (-ip) + "i";
    }
}

// Test class
public class ComplexNumberOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter real and imaginary part of first complex number: ");
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();

        System.out.print("Enter real and imaginary part of second complex number: ");
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();

        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);

        System.out.println("First Complex Number: " + c1);
        System.out.println("Second Complex Number: " + c2);

        // Operations
        System.out.println("Addition: " + c1.add(c2));
        System.out.println("Subtraction: " + c1.subtract(c2));
        System.out.println("Multiplication: " + c1.multiply(c2));

        try {
            System.out.println("Division: " + c1.divide(c2));
        } catch (Exception e) {
            System.out.println("Division Error: " + e.getMessage());
        }
    }
}