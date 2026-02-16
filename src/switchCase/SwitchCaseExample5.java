package switchCase;

import java.util.Scanner;

public class SwitchCaseExample5 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("""
                Welcome to McDonald's
                
                1. Big Mac ($5.99)
                2. 10 Piece Nuggets ($6.49)
                3. Double Cheeseburger ($3.99)
                4. Happy Meal ($4.49)
                
                Please enter a number 1-4 (inclusive):
                """);

        int num = scanner.nextInt();

        String item;
        double price;

        switch (num) {
            case 1 -> {
                item = "Big Mac";
                price = 5.99;
            }
            case 2 -> {
                item = "10 Piece Nuggets";
                price = 6.49;
            }
            case 3 -> {
                item = "Double Cheeseburger";
                price = 3.99;
            }
            case 4 -> {
                item = "Happy Meal";
                price = 4.49;
            }
            default -> {
                System.out.println("Not on the menu.");
                return;
            }
        }

        System.out.println("\nYou selected: " + item);

        System.out.print("How many orders of that would you like? ");
        int numOrders = scanner.nextInt();

        double total = price * numOrders;

        System.out.println("\nPlease review your order below:");
        System.out.println(numOrders + " orders of " + item);
        System.out.printf("Total: $%.2f", total);
    }
}
