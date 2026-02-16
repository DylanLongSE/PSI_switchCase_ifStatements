package weiJinClassMaterial; /**
 * Class: DistanceToGgc
 * @author: Dr. Wei Jin, ___Your name___
 * @date: _______
 * @course: ITEC 2140
 * This program will echo the distance user enters.
 */
import java.util.Scanner;

public class DistanceToGgc {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter how far you live from GGC: ");
        double res = input.nextDouble();
        System.out.println("The distance between your place and GGC: " + res);


    }
}
