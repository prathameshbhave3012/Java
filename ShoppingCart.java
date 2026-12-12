import java.util.Scanner;

public class ShoppingCart
{

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        double totalCost = 0;

        while (true)
        {
            System.out.print("Enter item price (or 0 to checkout): $");
            double itemPrice = scanner.nextDouble();

            if (itemPrice == 0)
            {
                break; // End shopping
            }
            if (itemPrice < 0)
            {
                System.out.println("Invalid price. Please enter a positive value.");
                continue;
            }

            totalCost += itemPrice;
            System.out.println("Item added. Current total: $" + totalCost);
        }

        System.out.println("Checkout complete. Total cost: $" + totalCost);
        scanner.close();
    }
}
