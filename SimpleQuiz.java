//simple quiz program
import java. util. Scanner;

public class SimpleQuiz
{
    public static void main (String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int score = 0;

        // Question 1
        System.out.print ("Question 1: What is 5 + 3? ");
        int answer1 = scanner.nextInt();
        if (answer1 == 8)
        {
            System.out.println("Correct!") ;
            score += 1;
        }
        else
        {
        System.out.println("Incorrect.") ;
        }

        // Question 2
        System.out.print ("Question 2: What is 10 - 4? ");
        int answer2 = scanner.nextInt();
        if (answer2 == 6)
        {
            System.out.println("Correct!");
            score += 1;
        }
        else
        {
            System.out.println("Incofrect.");
        }

        System.out.println("Your total score: " + score + "/2");

        scanner.close();
    }
}