import java.util.Scanner;

public class RestaurantOrderSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] menuItems = {
            "1. Pizza ($12.99)",
            "2. Burger ($8.99)",
            "3. Pasta ($10.99)",
            "4. Salad ($5.99)",
            "5. Soda ($1.99)"
        };

        double[] menuPrices = {12.99, 8.99, 10.99, 5.99, 1.99};
        double totalBill = 0.0;
        int choice;

        while (true) {
            System.out.println("\nRestaurant Menu:");
            for (String item : menuItems) {
                System.out.println(item);
            }

            System.out.println("6. View total bill");
            System.out.println("7. Exit");

            System.out.print("Enter your choice (1-7): ");
            choice = scanner.nextInt();

            if (choice == 7) {
                System.out.println("Exiting the Restaurant Order System. Thank you for visiting!");
                break;
            }
            if (choice == 6) {
                System.out.println("Your total bill is: $" + totalBill);
                continue;
            }
            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice! Please choose a valid option.");
                continue;
            }

            totalBill += menuPrices[choice - 1];
            System.out.println("You added: " + menuItems[choice - 1]);
        }

        scanner.close();
    }
}
               