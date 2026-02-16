package weiJinClassMaterial;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // 1. Get a year number from user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // 2. Check if the year is a leap year
        boolean isLeapYear = false;  //TODO: change false to the correct boolean expression

        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    isLeapYear = true;
                }
            }
            else {
                isLeapYear = true;
            }
        }

        // 3. Display the result
        System.out.println(year + " is a leap year? " + isLeapYear);
    }
}

