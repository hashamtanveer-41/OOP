package org.hashLearning.Lab_4;

import java.util.Scanner;

public class Task_2 {

    public static int getLargestElement(int[] arr){
        int largest = arr[0];
        for (int i=1; i<arr.length; i++){
            if (arr[i]>largest){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void printArray(int[] arr){
        for (int i =0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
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
        System.out.println("\nThe largest element is: "+ getLargestElement(num));
    }
}
