import java.util.Scanner;

public class DiscountOnAge
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        if (age < 13)
        {
            System.out.println("Category: Child (Below 13)");
            System.out.println("Discount: 5%");
        } 
        else if (age >= 13 && age <= 19)
        {
            System.out.println("Category: Teenager");
            System.out.println("Discount: 10%");
        } 
        else if (age >= 20 && age <= 59)
        {
            System.out.println("Category: Adult");
            System.out.println("Discount: 12%");
        } 
        else
        {
            System.out.println("Category: Senior Citizen");
            System.out.println("Discount: 15%");
        }
    }
}
