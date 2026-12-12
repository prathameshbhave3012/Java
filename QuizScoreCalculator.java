import java.util.Scanner;

public class QuizScoreCalculator
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of quiz scores: ");
        int numScores = scanner.nextInt();

        int totalScore = 0;

        for (int i = 1; i <= numScores; i++)
        {
            System.out.print("Enter score for quiz " + i + ": ");
            int score = scanner.nextInt();

            totalScore += score;
        }
        double averageScore = (double) totalScore / numScores;
        System.out.println("Total Score: " + totalScore);
        System.out.println("Average Score: " + averageScore                 );

        scanner.close();
    }
}
