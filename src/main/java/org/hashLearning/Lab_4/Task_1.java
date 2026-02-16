package org.hashLearning.Lab_4;

import java.util.Scanner;

public class Task_1 {

    public static int sum(int[] arr, int length){
        int sum =0;
        for(int i =0; i<length; i++){
            sum += arr[i];
        }
        return sum;
    }
    public static void printArray(int[] arr, int length){
        for (int i =0; i<length; i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void getArray(int[] arr, int length){
        Scanner input = new Scanner(System.in);
        for (int i=0; i<length; i++){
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
        getArray(num, length);
        System.out.print("The array is: ");
        printArray(num, length);
        System.out.println("\nThe sum of array is: "+sum(num, length));

    }
}
