import java.util.Scanner;

public class Alcohol
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");

        int age = sc.nextInt();

        if (age >= 18)
        {
            System.out.println("You are allowed to take alcohol.");
        }
        else
        {
            System.out.println("You are not allowed to consume alcohol.");
        }
    }
}
