import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Choose: 1 for Rock, 2 for Paper, 3 for Scissors");
        int userChoice = scanner.nextInt();
        int computerChoice = random.nextInt(3) + 1;

        System.out.println("You chose: " + choiceName(userChoice));
        System.out.println("Computer chose: " + choiceName(computerChoice));

        if (userChoice == computerChoice)
        {
            System.out.println("It's a tie!");
        }
        else if ((userChoice == 1 && computerChoice == 3) ||
                 (userChoice == 2 && computerChoice == 1) ||
                 (userChoice == 3 && computerChoice == 2))
        {
            System.out.println("You win!");
        }
        else
        {
            System.out.println("Computer wins!");
        }

        scanner.close();
    }

    public static String choiceName(int choice)
    {
        switch (choice)
        {
            case 1: return "Rock";
            case 2: return "Paper";
            case 3: return "Scissors";
            default: return "Invalid";
        }
    }
}
