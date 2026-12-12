import java.util.Scanner;

public class CurrencyConverter
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter amount in USD: ");
        double amount = scanner.nextDouble();

        System.out.println("Convert to: ");
        System.out.println("1. EUR");
        System.out.println("2. GBP");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        
        double convertedAmount = 0;

        switch (choice)
        {
            case 1:
                convertedAmount = amount * 0.85; // Assuming 1 USD = 0.85 EUR
                System.out.println("Amount in EUR: " + convertedAmount);
                break;
            case 2:
                convertedAmount = amount * 0.75; // Assuming 1 USD = 0.75 GBP
                System.out.println("Amount in GBP: " + convertedAmount);
                break;
            default:
                System.out.println("Invalid Choice");
                break;
        }
        scanner.close();       
    }   
}
