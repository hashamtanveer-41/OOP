package org.hashLearning.Lab_1;

import java.util.Scanner;

public class Task_4{

    public static void main(String[] args) {

        double sI, vI, a, t;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of initial position: ");
        sI = sc.nextDouble();
        System.out.println("Enter the value of initial velocity: ");
        vI = sc.nextDouble();
        System.out.println("Enter the value of acceleration: ");
        a = sc.nextDouble();
        System.out.println("Enter the value of time: ");
        t = sc.nextDouble();

        System.out.println("The position is: " +(sI + vI*t + (a*Math.pow(t, 2)/2)));


    }
}
