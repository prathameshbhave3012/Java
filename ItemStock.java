import java.util.Scanner;

public class ItemStock
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Quantity: ");
        int stock = sc.nextInt();

        if (stock > 0)
        {
            System.out.println("Item is available.");
        }
        else
        {
            System.out.println("Sorry! We're out of stock.");
        }
    }
}