import java.util.*;

// BankAccount class
class BankAccount {

    private String accountName;
    private String accountNumber;
    private int pinNumber;
    private double depositAmount;
    private double interestRate;

    // static counter
    private static int staticCounter = 1000;

    // Constructor
    public BankAccount(String name, int pin, double initialAmount, double interestRate) {
        this.accountName = name;
        this.pinNumber = pin;
        this.depositAmount = initialAmount;
        this.interestRate = interestRate;

        // generate account number
        this.accountNumber = "ACC" + staticCounter++;
    }

    // deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            depositAmount += amount;
            System.out.println("Amount deposited successfully!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // withdraw method
    public void withdraw(double amount, int pin) {
        if (pin != pinNumber) {
            System.out.println("Invalid PIN!");
            return;
        }

        if (amount > depositAmount) {
            System.out.println("Insufficient balance!");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else {
            depositAmount -= amount;
            System.out.println("Amount withdrawn successfully!");
        }
    }

    // check balance
    public double checkBalance(int pin) {
        if (pin != pinNumber) {
            System.out.println("Invalid PIN!");
            return -1;
        }
        return depositAmount;
    }

    // toString method
    public String toString() {
        return "Account Name: " + accountName +
               "\nAccount Number: " + accountNumber +
               "\nBalance: " + depositAmount +
               "\nInterest Rate: " + interestRate;
    }
}

// Test Class
public class BankAccountTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter 4-digit PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter initial deposit: ");
        double amount = sc.nextDouble();

        System.out.print("Enter interest rate: ");
        double rate = sc.nextDouble();

        BankAccount acc = new BankAccount(name, pin, amount, rate);

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    acc.deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    System.out.print("Enter PIN: ");
                    int wpin = sc.nextInt();
                    acc.withdraw(wd, wpin);
                    break;

                case 3:
                    System.out.print("Enter PIN: ");
                    int cpin = sc.nextInt();
                    double bal = acc.checkBalance(cpin);
                    if (bal != -1)
                        System.out.println("Balance: " + bal);
                    break;

                case 4:
                    System.out.println(acc);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}