package org.hashLearning.Lab_4;

import java.util.Scanner;

public class Task_4 {
        public static void main(String[] args) {
            // Declaring of variables
            int marks, max = 0, min= 100;
            int numOfStudents, aboveAverage= 0;
            double total =0, average;

            // Prompting the user to enter the number of students
            Scanner input = new Scanner(System.in);
            System.out.println("Enter the amount of Students: ");
            numOfStudents = input.nextInt();
            // Declaring array to store the marks of students
            int[] students =  new int[numOfStudents];

            // Loop to enter the marks of all students
            for (int i = 0; i<numOfStudents; i++){
                // Prompting the user to enter the marks of the students
                System.out.println("Enter the marks of the student: "+ (i+1));
                marks = input.nextInt();
                // Validating the user input
                while (marks < 0 || marks> 100){
                    System.out.println("Invalid marks entered. Enter the valid marks: ");
                    marks = input.nextInt();
                }
                // Calculating the total
                total += marks;
                // Storing the marks in the array
                students[i] = marks;
                // Checking for the highest and lowest marks
                if (students[i]>max) max= students[i];
                if (students[i]<min) min= students[i];
            }
            // Calculating the average
            average = total/ numOfStudents;
            // Loop to check the students above average
            for (int i = 0; i<numOfStudents; i++) if (students[i]> average) aboveAverage++;

            // Displaying the results
            System.out.println("The total of class is: "+ total);
            System.out.println("The average of "+ numOfStudents+ " students is: "+ average);
            System.out.println("The max marks are: "+ max);
            System.out.println("The min marks are: "+ min);
            System.out.println("Students above average are: "+ aboveAverage);
        }

}