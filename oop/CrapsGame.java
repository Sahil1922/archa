import java.util.*;

// Dice class
class Dice {
    Random rand = new Random();

    // rollDice method
    public int rollDice() {
        int d1 = 1 + rand.nextInt(6);
        int d2 = 1 + rand.nextInt(6);
        int sum = d1 + d2;

        System.out.println("Rolled: " + d1 + " + " + d2 + " = " + sum);
        return sum;
    }
}

// Main class
public class CrapsGame {

    public static void main(String[] args) {

        Dice dice = new Dice();

        int sum = dice.rollDice();

        // First throw rules
        if (sum == 7 || sum == 11) {
            System.out.println("Player Wins!");
        } else if (sum == 2 || sum == 3 || sum == 12) {
            System.out.println("Player Loses!");
        } else {

            int point = sum;
            System.out.println("Point is: " + point);

            // Continue rolling
            while (true) {
                sum = dice.rollDice();

                if (sum == point) {
                    System.out.println("Player Wins!");
                    break;
                } else if (sum == 7) {
                    System.out.println("Player Loses!");
                    break;
                }
            }
        }
    }
}