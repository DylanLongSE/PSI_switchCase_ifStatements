package weiJinClassMaterial;

import java.util.Scanner;

public class PoundsToKilograms {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number in pounds: ");
        double pounds = scanner.nextDouble();
        double kilograms = pounds / 2.205;
        System.out.printf(pounds + "pounds is %.3f kilograms", kilograms);
    }
}
