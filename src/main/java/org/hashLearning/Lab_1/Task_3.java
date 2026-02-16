package org.hashLearning.Lab_1;

import java.util.Scanner;

public class Task_3 {

    public static void main(String[] args) {
        double x;
        Scanner scanner = new Scanner(System.in);
        x = scanner.nextDouble();
        double y = (12.3*Math.pow(x, 4)) - (9.1*Math.pow(x, 3))+ (19.3*Math.pow(x, 2))- (4.6*x)+34.2;

        System.out.println("The value of y is: "+ y);
    }
}
