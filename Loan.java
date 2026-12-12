import java.util.Scanner;

public class Loan
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter monthly income: ");
        double income = sc.nextDouble();

        if (age >= 21 && income >= 20000)
        {
            System.out.println("You are eligible for loan.");
        }
        else
        {
            System.out.println("You are not eligible for loan.");
        }
    }
}