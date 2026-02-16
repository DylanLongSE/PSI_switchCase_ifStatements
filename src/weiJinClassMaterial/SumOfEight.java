package weiJinClassMaterial; /**
 * Class: SumOfEight
 * @author: Dr. Wei Jin, ___Your name___
 * @date: _______
 * @course: ITEC 2140
 * This program will calculate and display the sum of eight integers user enters.
 */
import java.util.Scanner;

public class SumOfEight {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        int sum = 0;

        System.out.print("Enter eight integers: ");

        for (int i = 0; i < 8; i++) {
            sum += input.nextInt();
        }

        System.out.println("sum = " + sum);


    }

}
