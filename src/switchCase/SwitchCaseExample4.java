package switchCase;

import java.util.Scanner;

public class SwitchCaseExample4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number between 1-7 (inclusive): ");
        int num = scanner.nextInt();

        String day = switch (num) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> null;
        };

        if (day == null) {
            System.out.println("Error: did not enter a number between 1-7");
            return;
        }

        String suffix = switch (num) {
            case 1 -> "st";
            case 2 -> "nd";
            case 3 -> "rd";
            default -> "th";
        };

        System.out.println(day + " is the " + num + suffix + " day of the week!");
    }
}
