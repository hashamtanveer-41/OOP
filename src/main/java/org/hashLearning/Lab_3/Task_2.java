package org.hashLearning.Lab_3;

import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) {

        // Declaring the variable
        boolean quit = true;
        double balance = 0, withdraw, deposit;
        int choice;
        // Creare object of the Scanner class
        Scanner input = new Scanner(System.in);

        // Loop until the user exits
        while (quit) {

            // Displaying the menu
            System.out.println("""
                    "----------Welcome to the Bank Management System--------"
                    Select the operation:
                    1. Deposit the Money
                    2. Withdraw Money
                    3. Check Balance
                    4. Quit
                    """);
            // Prompting the user to enter the operation
            choice = input.nextInt();
            // Validating the user input
            while (choice<1 || choice>4){
                System.out.println("Enter valid operation: ");
                choice = input.nextInt();
            }
            // Performing the operation based on the user choice
            switch (choice) {
                // Depositing the amount
                case 1:
                    // Prompting the user to enter the amount
                    System.out.println("Enter the amount you want to deposit: ");
                    deposit =  input.nextDouble();
                    // Validating the user input
                    while (deposit<0){
                        System.out.println("You entered invalid amount. Enter a valid amount: ");
                        deposit =  input.nextDouble();
                    }
                    // Performing the deposit operation
                    balance +=deposit;
                    // Displaying the confirmation message
                    System.out.println("Amount deposited successfully.");
                    break;
                case 2:
                    // Withdrawing the amount
                    System.out.println("Enter the amount you want to withdraw: ");
                    withdraw =  input.nextDouble();
                    // Validating the user input
                   while ( withdraw < 0|| withdraw> balance){
                       if (withdraw < 0) {
                           System.out.println("Invalid amount. Enter a positive value: ");
                       } else {
                           System.out.println("Insufficient balance! Your current balance is: " + balance);
                           System.out.println("Enter a valid amount: ");
                       }
                       withdraw =  input.nextDouble();
                   }
                    // Performing the withdraw operation
                    balance -=withdraw;
                    // Displaying the confirmation message
                    System.out.println("Amount withdraw successfully.");
                   break;
                case 3:
                    // Displaying the user balanace
                    System.out.println("Your current balance is: " + balance);
                    break;
                case 4:
                    // Exiting the loop based on the user choice
                    System.out.println("Thanks for using the bank.");
                    quit = false;
                    break;
            }
        }
    }
}
