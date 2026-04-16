import java.util.*;

// Date class
class Date {

    private int day, month, year;

    // Constructor
    public Date(int day, int month, int year) {

        if (isValid(day, month, year)) {
            this.day = day;
            this.month = month;
            this.year = year;
        } else {
            this.day = 0;
            this.month = 0;
            this.year = 0;
            System.out.println("Invalid Date");
        }
    }

    // Validation method
    private boolean isValid(int d, int m, int y) {

        if (y <= 0 || m < 1 || m > 12 || d < 1)
            return false;

        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};

        // Leap year check
        if (isLeapYear(y)) {
            days[1] = 29;
        }

        return d <= days[m - 1];
    }

    // Leap year check
    private boolean isLeapYear(int y) {
        return (y % 400 == 0) || (y % 4 == 0 && y % 100 != 0);
    }

    // Set methods
    public void setDay(int d) { this.day = d; }
    public void setMonth(int m) { this.month = m; }
    public void setYear(int y) { this.year = y; }

    // Get methods
    public int getDay() { return day; }
    public int getMonth() { return month; }
    public int getYear() { return year; }

    // Compare method
    public int compare(Date d) {
        if (this.year < d.year) return -1;
        if (this.year > d.year) return 1;

        if (this.month < d.month) return -1;
        if (this.month > d.month) return 1;

        if (this.day < d.day) return -1;
        if (this.day > d.day) return 1;

        return 0;
    }

    // Format dd/mm/yyyy
    public String format1() {
        return day + "/" + month + "/" + year;
    }

    // Format mm/dd/yyyy
    public String format2() {
        return month + "/" + day + "/" + year;
    }

    // Day of year
    public int dayOfYear() {

        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};

        if (isLeapYear(year)) {
            days[1] = 29;
        }

        int sum = 0;

        for (int i = 0; i < month - 1; i++) {
            sum += days[i];
        }

        sum += day;

        return sum;
    }

    // Check if invalid
    public boolean isInvalid() {
        return (day == 0 && month == 0 && year == 0);
    }
}

// Test class
public class DateOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter date1 (dd mm yyyy): ");
        int d1 = sc.nextInt();
        int m1 = sc.nextInt();
        int y1 = sc.nextInt();

        System.out.print("Enter date2 (dd mm yyyy): ");
        int d2 = sc.nextInt();
        int m2 = sc.nextInt();
        int y2 = sc.nextInt();

        Date date1 = new Date(d1, m1, y1);
        Date date2 = new Date(d2, m2, y2);

        // Check invalid
        if (date1.isInvalid() || date2.isInvalid()) {
            System.out.println("INVALID DATE");
            return;
        }

        // Display formats
        System.out.println("Date1: " + date1.format1());
        System.out.println("Date2: " + date2.format2());

        // Compare
        int cmp = date1.compare(date2);

        if (cmp == -1)
            System.out.println("Date1 < Date2");
        else if (cmp == 1)
            System.out.println("Date1 > Date2");
        else
            System.out.println("Date1 = Date2");

        // Day of year
        System.out.println("Day number of Date1: " + date1.dayOfYear());
        System.out.println("Day number of Date2: " + date2.dayOfYear());
    }
}