package org.hashLearning.Lab_1;

import java.util.Scanner;

public class Task_2 {

    public static void main(String[] args) {

        int num;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 digit number: ");
        num = sc.nextInt();
        while (String.valueOf(num).length()<5){
                System.out.println("Invalid length. Enter 5 digit number: ");
                num = sc.nextInt();
        }
        digits(num);
    }

    public static void digits(int val){
        if (val == 0) return;
        digits(val/10);
        System.out.print(val%10+" ");
    }
}
