import java.util.Scanner;

public class PrimeNumberFinder
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            System.out.print("Enter a positive number to check for prime (negative number to exit): ");
            int num = scanner.nextInt();

            if (num < 0)
            {
                System.out.println("Exiting program.");
                break;
            }

            boolean isPrime = true;
            if (num < 2)
            {
                isPrime = false;
            }
            else
            {
                for (int i = 2; i <= Math.sqrt(num); i++)
                {
                    if (num % i == 0)
                    {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (!isPrime)
            {
                System.out.println(num  + "is not a prime number.");
                continue;
            }

            System.out.println(num + "is a prime number.");
        }
    }
}