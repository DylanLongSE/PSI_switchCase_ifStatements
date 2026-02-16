package weiJinClassMaterial;

import java.util.Scanner;

public class ChangeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the total change in cents: ");
        int cents = scanner.nextInt();

        int dollars = cents / 100;
        int newCents = cents % 100;

        int quarters = newCents / 25;
        int remaining = newCents % 25;

        int dimes = remaining / 10;
        int remaining2 = remaining % 10;

        int nickles = remaining2 / 5;
        int remaining3 = remaining2 % 5;

        int pennies = remaining3 / 1;
        int remaining4 = remaining3 % 1;

        System.out.println(dollars + " " + quarters + " " + dimes + " " + nickles + " " + pennies);
    }
}
