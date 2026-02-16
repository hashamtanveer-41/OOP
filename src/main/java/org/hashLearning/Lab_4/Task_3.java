package org.hashLearning.Lab_4;

import java.util.Scanner;

public class Task_3 {

    public static void getEvenOdd(int[] arr){
        int even =0, odd =0;
        for (int j : arr) {
            if (j % 2 == 0) even++;
            else odd++;
        }
        System.out.println("\nEven numbers: "+even);
        System.out.println("Odd numbers: "+odd);
    }
    public static void printArray(int[] arr){
        for (int j : arr) {
            System.out.print(j + " ");
        }
    }
    public static void getArray(int[] arr){
        Scanner input = new Scanner(System.in);
        for (int i=0; i<arr.length; i++){
            System.out.println("Enter the element "+i+" of array: " );
            arr[i]=input.nextInt();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length =0;
        System.out.println("Enter the length of array: ");
        length = input.nextInt();
        int[] num = new int[length];
        getArray(num);
        System.out.print("The array is: ");
        printArray(num);
        getEvenOdd(num);
    }
}
