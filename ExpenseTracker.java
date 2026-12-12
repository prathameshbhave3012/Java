import java.util.Scanner;

public class ExpenseTracker
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double totalExpense = 0;

        while (true)
        { 
            System.out.println("\nExpense Tracker Menu:");
            System.out.println("1. Add Expense");
            System.out.println("2. View Total Expense");
            System.out.println("3. Exit");
            System.out.println("Choose an option: ");
            int choice = scanner.nextInt();   // ✅ use object, not class
            scanner.nextLine();               // ✅ consume newline

            if (choice == 1)
            {
                System.out.println("Enter expense description: ");
                String description = scanner.nextLine();
                System.out.println("Enter Amount: $");
                double amount = scanner.nextDouble();

                if (amount > 0)
                {
                    totalExpense += amount;   // ✅ removed stray backslash
                    System.out.println("Expense added: " + description + " - $" + amount);
                }
                else
                {
                    System.out.println("Invalid amount.");
                }
            }
            else if (choice == 2)
            {
                System.out.println("Total Expenses: $" + totalExpense);
            }
            else if (choice == 3)
            {
                System.out.println("Exiting Expense Tracker. Thank You!");
                break;
            }
            else
            {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();   // ✅ good practice
    }
}
