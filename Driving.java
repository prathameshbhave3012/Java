import java.util.Scanner;

public class Driving
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age < 18)
        {
            System.out.println("You cannot drive.");
        }
        else
        {
            System.out.print("Do you have a valid licence? (1 for Yes, 0 for No): ");
            int licence = sc.nextInt();

            if (licence == 1)
            {
                System.out.println("You can drive.");
            }
            else
            {
                System.out.println("You cannot drive.");
            }
        }
    }
}