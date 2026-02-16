package scannerAndMainMethod;

import java.util.Scanner;

public class Ex {

    public static void main(String[] args) {

        double ADULT_TICKET_PRICE = 12.50;
        double CHILD_TICKET_PRICE = 8.75;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter # of adult tickets then # of child tickets: ");
        int numberOfAdults = scanner.nextInt();
        int numberOfChildren = scanner.nextInt();

        double adultPrice = numberOfAdults * ADULT_TICKET_PRICE;
        double childPrice = numberOfChildren * CHILD_TICKET_PRICE;

        System.out.printf("Adult: $%.2f\n", adultPrice);
        System.out.printf("Child: $%.2f", childPrice);


    }
}
