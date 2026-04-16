import java.io.*;
import java.util.*;

// Serializable Question class
class Question implements Serializable {
    private String question;
    private boolean answer;

    public Question(String question, boolean answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public boolean getAnswer() {
        return answer;
    }
}

// Main class
public class QuestionAnswer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Create Question Bank");
        System.out.println("2. Take Test");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice == 1) {

            // CREATE QUESTION BANK
            try {
                ObjectOutputStream oos = new ObjectOutputStream(
                        new FileOutputStream("questions.dat"));

                System.out.print("Enter number of questions: ");
                int n = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < n; i++) {
                    System.out.print("Enter question: ");
                    String q = sc.nextLine();

                    System.out.print("Enter answer (true/false): ");
                    boolean ans = sc.nextBoolean();
                    sc.nextLine();

                    Question obj = new Question(q, ans);
                    oos.writeObject(obj);
                }

                oos.close();
                System.out.println("Question bank created successfully!");

            } catch (IOException e) {
                System.out.println("Error: " + e);
            }

        } else if (choice == 2) {

            // TAKE TEST
            int score = 0;
            int total = 0;

            try {
                ObjectInputStream ois = new ObjectInputStream(
                        new FileInputStream("questions.dat"));

                while (true) {

                    Question q = (Question) ois.readObject();

                    System.out.println("\nQuestion: " + q.getQuestion());
                    System.out.print("Your answer (true/false): ");
                    boolean userAns = sc.nextBoolean();

                    total++;

                    if (userAns == q.getAnswer()) {
                        System.out.println("Correct!");
                        score++;
                    } else {
                        System.out.println("Wrong! Correct answer: " + q.getAnswer());
                    }
                }

            } catch (EOFException e) {
                System.out.println("\nTest Completed!");
            } catch (Exception e) {
                System.out.println("Error: " + e);
            }

            System.out.println("Score: " + score + "/" + total);

        } else {
            System.out.println("Invalid choice!");
        }
    }
}