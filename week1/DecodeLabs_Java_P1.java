import java.util.Scanner;
import java.util.Random;

public class DecodeLabs_Java_P1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char playAgain;

        do {
            int target = random.nextInt(100) + 1;
            int attemptsLeft = 10;

            System.out.println("=== Number Guessing Game ===");
            System.out.println("Guess a number between 1 and 100");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number only.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();
                attemptsLeft--;

                if (guess == target) {
                    System.out.println("Hurray! Your guess is correct.");
                    System.out.println("Attempts used: " + (10 - attemptsLeft));

                    if ((10 - attemptsLeft) <= 5)
                        System.out.println("Excellent Performance!");
                    else
                        System.out.println("Good Job!");

                    break;
                } else if (guess < target) {
                    System.out.println("Too Low! Try a larger number.");
                } else {
                    System.out.println("Too High! Try a smaller number.");
                }

                System.out.println("Attempts Left: " + attemptsLeft);
            }

            if (attemptsLeft == 0) {
                System.out.println("Game Over!");
                System.out.println("The number was " + target);
            }

            System.out.print("Play Again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("Thank you for playing!");
        sc.close();
    }
}