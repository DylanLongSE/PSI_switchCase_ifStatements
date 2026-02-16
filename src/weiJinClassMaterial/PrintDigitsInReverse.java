package weiJinClassMaterial;

import java.util.Scanner;

public class PrintDigitsInReverse {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number between 0 and 1000 (inclusive): ");
        int num = scanner.nextInt();

        int updateNum = num;

        int hundreds = updateNum / 100;
        updateNum %= 100;

        int tens = updateNum / 10;
        updateNum %= 10;

        int ones = updateNum;

        System.out.println(num + "'s digits in reverse: " + ones + tens + hundreds);

    }
}
