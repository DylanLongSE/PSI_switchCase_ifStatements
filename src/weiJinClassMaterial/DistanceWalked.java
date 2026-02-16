package weiJinClassMaterial;

import java.util.Scanner;

public class DistanceWalked {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int FEET_PER_MILE = 5280;
        final int INCHES_PER_FEET = 12;
        final int INCHES_PER_MILE = FEET_PER_MILE * INCHES_PER_FEET;

        System.out.println("Enter the stride length in inches: ");
        int strideLength = scanner.nextInt();

        System.out.println("Enter the average strides per minute: ");
        int avgStrides = scanner.nextInt();

        System.out.println("Enter minutes walked: ");
        int minutesWalked = scanner.nextInt();

    }
}
