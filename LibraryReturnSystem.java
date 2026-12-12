import java.util.Scanner;

public class LibraryReturnSystem
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        double totalFees = 0;

        while (true)
        {
            System.out.println("\nLibrary Book Return System");
            System.out.print("Enter the number of days the book was overdue (0 for on time): ");
            int daysLate = scanner.nextInt();

            if (daysLate > 0)
            {
                double fee = daysLate * 0.5;  // $0.5 fee per day late
                totalFees += fee;
                System.out.println("Book returned late. Late fee: $" + fee);
            }
            else
            {
                System.out.println("Book returned on time. No fee applied.");
            }

            System.out.print("Do you want to return another book? (yes/no): "); // ✅ fixed missing parenthesis & wording
            String response = scanner.next();

            if (response.equalsIgnoreCase("no"))   // ✅ fixed method name
            {
                System.out.println("Total fees owed: $" + totalFees);
                System.out.println("Thank you for using the library system.");
                break;
            }
        }

        //scanner.close();
    }
}
