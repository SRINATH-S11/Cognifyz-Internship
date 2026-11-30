
import java.util.Random;
import java.util.Scanner;

public class Number_guessing_game {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scan = new Scanner(System.in);

        String playAgain;

        do {
            int secretnumber = random.nextInt(10) + 1;
            int guess = 0;
            int attempts = 0;

            System.out.println("Welcome to the Number Guessing Game!");
            System.out.println("Guess a number between 1 and 10");

            while (guess != secretnumber) {

                System.out.print("Enter your guess: ");

                if (!scan.hasNextInt()) {
                    System.out.println("Invalid input! Enter numbers only.");
                    scan.next();
                    continue;
                }

                guess = scan.nextInt();

                if (guess < 1 || guess > 10) {
                    System.out.println("Invalid input! Enter between 1 and 10.");
                    guess = 0;
                    continue;
                }

                attempts++;

                if (guess == secretnumber) {
                    System.out.println("Congratulations! You won!");
                }
                else if (guess > secretnumber) {
                    System.out.println("Too High! Try a smaller number.");
                }
                else {
                    System.out.println("Too Low! Try a bigger number.");
                }
            }

            System.out.println("Total attempts: " + attempts);

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = scan.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");

        scan.close();
    }
}
