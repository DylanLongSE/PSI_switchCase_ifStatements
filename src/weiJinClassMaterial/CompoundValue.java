package weiJinClassMaterial;

import java.util.Scanner;

public class CompoundValue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double MONTHLY_RATE = .05 / 12;

        System.out.print("Enter the monthly saving amount: ");
        int monthlySaving = scanner.nextInt();

        double month1Value = monthlySaving * (1 + MONTHLY_RATE);
        System.out.printf("After month 1, the account value is $%.2f\n", month1Value);

        double month2Value = (month1Value + monthlySaving) * (1 + MONTHLY_RATE);
        System.out.printf("After month 2, the account value is $%.2f\n", month2Value);

        double month3Value = (month2Value + monthlySaving) * (1 + MONTHLY_RATE);
        System.out.printf("After month 3, the account value is $%.2f\n", month3Value);


    }
}
