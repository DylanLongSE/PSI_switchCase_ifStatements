package weiJinClassMaterial;

import java.util.Scanner;

public class RunwayLengthCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter speed and acceleration: ");
        int velocity = scanner.nextInt();
        double acc = scanner.nextDouble();

        double length = velocity * velocity / (2 * acc);

        System.out.printf("The minimum runaway length for this airplane is %.3f", length);


    }
}
