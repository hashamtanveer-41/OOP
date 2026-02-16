package org.hashLearning.Lab_1;

import java.math.BigDecimal;
import java.util.Scanner;

public class Task_1 {
    public static void main(String[] args) {
        int year, courses;
        BigDecimal GPA;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Year: ");
       year= scanner.nextInt();
        System.out.println("Enter the Courses: ");
        courses= scanner.nextInt();
        System.out.println("Enter the GPA: ");
        GPA= scanner.nextBigDecimal();
        System.out.println("Year: "+year+" Courses: "+ courses+ " GPA: "+ GPA);
    }
}
