package switchCase;

import java.util.Scanner;

public class SwitchCaseExample1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter a second number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter an operator: ");
        String operator = scanner.next();

        switch (operator) {
            case "+":
                int sum = num1 + num2;
                System.out.println(num1 + " + " + num2 + " = " + sum);
                break;

            case "-":
                int difference = num1 - num2;
                System.out.println(num1 + " - " + num2 + " = " + difference);
                break;

            case "*":
                int product = num1 * num2;
                System.out.println(num1 + " * " + num2 + " = " + product);
                break;

            case "/":
                double quotient = (double) num1 / num2;
                System.out.printf(num1 + " / " + num2 + " = %.2f", quotient);
                break;
        }
    }
}



