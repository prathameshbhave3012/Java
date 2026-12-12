import java.util.Random;
import java.util.Scanner;

public class GuessTheNumberGame
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int targetNumber = random.nextInt(100) + 1; // Random number between 1 to 100.
        int MaxAttempts = 5;

        System.out.println("Welcome to the Guess the number game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + MaxAttempts + " attempts to guess the number.");

        for (int attempt = 1; attempt <= MaxAttempts; attempt++)
        {
            System.out.print("Attempt " + attempt + ": Enter your guess: ");
            int guess = scanner.nextInt();   // ✅ fixed

            if (guess == targetNumber)
            {
                System.out.println("Congratulations! You guessed the correct number: " + targetNumber);
                break;
            }
            else if (guess < targetNumber)
            {
                System.out.println("Too low! Try Again.");
            }
            else
            {
                System.out.println("Too High! Try again.");
            }

            // Check if this was the last attempt
            if (attempt == MaxAttempts)
            {
                System.out.println("Sorry, you've used all your attempts. The correct number was: " + targetNumber);
            }
        }

        scanner.close();   // ✅ fixed
        System.out.println("Thank You for playing!");
    }
}