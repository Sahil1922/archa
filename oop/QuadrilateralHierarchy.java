// Point class
class Point {
    double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Distance between two points
    public double distance(Point p) {
        return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2));
    }
}

// Superclass Quadrilateral
class Quadrilateral {
    protected Point p1, p2, p3, p4;

    public Quadrilateral(Point p1, Point p2, Point p3, Point p4) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.p4 = p4;
    }

    // Perimeter method (common for all)
    public double perimeter() {
        return p1.distance(p2) + p2.distance(p3) +
               p3.distance(p4) + p4.distance(p1);
    }

    // Area (default - can be overridden)
    public double area() {
        return 0;
    }
}

// Trapezoid
class Trapezoid extends Quadrilateral {

    public Trapezoid(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    // Override area
    public double area() {
        double a = p1.distance(p2);
        double b = p3.distance(p4);
        double h = Math.abs(p1.y - p3.y); // approximate height
        return 0.5 * (a + b) * h;
    }
}

// Parallelogram
class Parallelogram extends Quadrilateral {

    public Parallelogram(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    public double area() {
        double base = p1.distance(p2);
        double height = Math.abs(p1.y - p3.y);
        return base * height;
    }
}

// Rectangle
class Rectangle extends Parallelogram {

    public Rectangle(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    // Reuse area from Parallelogram (no need to override)
}

// Square
class Square extends Rectangle {

    public Square(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    // Reuse both area and perimeter (no override needed)
}

// Main class
public class QuadrilateralHierarchy {

    public static void main(String[] args) {

        // Create points
        Point p1 = new Point(0, 0);
        Point p2 = new Point(4, 0);
        Point p3 = new Point(4, 3);
        Point p4 = new Point(0, 3);

        // Objects
        Quadrilateral q = new Quadrilateral(p1, p2, p3, p4);
        Trapezoid t = new Trapezoid(p1, p2, p3, p4);
        Parallelogram p = new Parallelogram(p1, p2, p3, p4);
        Rectangle r = new Rectangle(p1, p2, p3, p4);
        Square s = new Square(p1, p2, p3, p4);

        // Display results
        System.out.println("Quadrilateral Perimeter: " + q.perimeter());

        System.out.println("\nTrapezoid Area: " + t.area());
        System.out.println("Trapezoid Perimeter: " + t.perimeter());

        System.out.println("\nParallelogram Area: " + p.area());
        System.out.println("Parallelogram Perimeter: " + p.perimeter());

        System.out.println("\nRectangle Area: " + r.area());
        System.out.println("Rectangle Perimeter: " + r.perimeter());

        System.out.println("\nSquare Area: " + s.area());
        System.out.println("Square Perimeter: " + s.perimeter());
    }
}