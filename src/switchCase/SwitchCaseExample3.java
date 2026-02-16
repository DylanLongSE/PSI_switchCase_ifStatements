package switchCase;

import java.util.Scanner;

public class SwitchCaseExample3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number between 1-7 (inclusive): ");
        int num = scanner.nextInt();
        String day;

        switch (num) {
            case 1 -> {
                day = "Monday";
                System.out.println(day + " is the " + num + "st " + "day of the week!");
            }
            case 2 -> {
                day = "Tuesday";
                System.out.println(day + " is the " + num + "nd " + "day of the week!");
            }
            case 3 -> {
                day = "Wednesday";
                System.out.println(day + " is the " + num + "rd " + "day of the week!");
            }
            case 4 -> {
                day = "Thursday";
                System.out.println(day + " is the " + num + "th " + "day of the week!");
            }
            case 5 -> {
                day = "Friday";
                System.out.println(day + " is the " + num + "th " + "day of the week!");
            }
            case 6 -> {
                day = "Saturday";
                System.out.println(day + " is the " + num + "th " + "day of the week!");
            }
            case 7 -> {
                day = "Sunday";
                System.out.println(day + " is the " + num + "th " + "day of the week!");
            }
            default -> {
                System.out.println("Error: did not enter a number between 1-7");
            }
        }
    }
}
