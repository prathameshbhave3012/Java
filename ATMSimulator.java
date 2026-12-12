import java.util.Scanner;

public class ATMSimulator
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        // Ask user for initial balance
        System.out.print("Enter your current balance: ₹");
        double balance = scanner.nextDouble();

        int choice;
        System.out.println("Welcome to ATM!");

        do
        {
            System.out.println("\nATM Menu:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");
            choice = scanner.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.println("Your current balance is: ₹" + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = scanner.nextDouble();
                    if (depositAmount > 0)
                    {
                        balance += depositAmount;
                        System.out.println("You have successfully deposited ₹" + depositAmount);
                    } else
                    {
                        System.out.println("Invalid amount. Please enter a positive number.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = scanner.nextDouble();
                    if (withdrawAmount > 0 && withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        System.out.println("You have successfully withdrawn ₹" + withdrawAmount);
                    } else if (withdrawAmount > balance) {
                        System.out.println("Insufficient Balance.");
                    } else {
                        System.out.println("Invalid amount. Please enter a positive number.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
