package org.hashLearning.Lab_3;

import java.util.Scanner;

public class Task_1 {

    public static void main(String[] args) {
        // Declaring the variables
        int marks, subjects=0;
        double total = 0, percentage;
        boolean eligible, counter= true;

        // Importing the scanner class to take the input
        Scanner input = new Scanner(System.in);

        // Loop to take input of the marks
        while (counter){
            System.out.println("Enter the marks: (Press -1 to quit)");
            marks =  input.nextInt();
            total += marks;
            // if user wants to stop entering the marks
            if (marks == -1) counter = false;
            // Else incrementing the subjects
            else subjects++;
        }
        // Calculating the percentage
        percentage = total/subjects;
        // Checking the eligibility of the scholarship
        eligible = percentage > 80;
        // Printing the percentage
        System.out.println("Your percentage is:"+ percentage);
        // Displaying the eligibility of the student
        if (eligible) System.out.println("Congratulations you are eligible for the scholarship");
        else System.out.println("You are not eligible for the scholarship");
    }
}
