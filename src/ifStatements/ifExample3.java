package ifStatements;

import java.util.Scanner;

public class ifExample3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter 2nd number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter 3rd number: ");
        int num3 = scanner.nextInt();

        int largestNum;

        if (num1 > num2) {
            if (num1 > num3) {
                largestNum = num1;
            }
            else {
                largestNum = num3;
            }
        }
        else {
            if (num2 > num3) {
                largestNum = num2;
            }
            else {
                largestNum = num3;
            }
        }
        System.out.println(largestNum);
    }
}
