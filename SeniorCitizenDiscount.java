import java.util.Scanner;

public class SeniorCitizenDiscount {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age >= 60)
        {
            System.out.println("Congratulations! Senior citizen discount will be applied.");
        }
        else
        {
            System.out.println("Sorry! You are not eligible for senior citizen discount.");
        }
    }
}