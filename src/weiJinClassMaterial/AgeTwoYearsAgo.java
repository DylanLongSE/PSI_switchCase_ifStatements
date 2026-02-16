package weiJinClassMaterial; /**
 * Class: AgeTwoYearsAgo
 * @author: Dr. Wei Jin, ___Your name___
 * @date: _______
 * @course: ITEC 2140
 * This program will ask for user's age two years ago and print the current age.
 */
import java.util.Scanner;

public class AgeTwoYearsAgo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age 2 years ago: ");
        int oldAge = input.nextInt();
        int currentAge = oldAge + 2;
        System.out.println("You are " + currentAge + " years old.");



    }
}
