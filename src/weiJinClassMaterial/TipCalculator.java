package weiJinClassMaterial;

import java.util.Scanner;

public class TipCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a subtotal and a tip rate: ");
        int subtotal = scanner.nextInt();
        int tipRate = scanner.nextInt();

        double tip = subtotal * (tipRate/100.0);
        double total = subtotal + tip;

        System.out.printf("The tip is $%.2f and total is $%.2f", tip, total);
    }
}
