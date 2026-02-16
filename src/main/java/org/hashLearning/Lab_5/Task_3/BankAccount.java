package org.hashLearning.Lab_5.Task_3;

public class BankAccount {

    // Declaring the attributes of the Bank Account class
    private String accountHolder;
    private double balance;

    // All argument Constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Method to deposit Money
    public void depositMoney(double amount){
        // Checking for the edge cases
        if (amount==0) {
            System.out.println("Empty amount was entered");
            return;
        }
        balance+= amount;

    }

    // Method to withdraw Money
    public void withdrawMoney(double amount){
        // Checking for the edge cases
        if (amount==0) {
            System.out.println("Empty amount was entered");
            return;
        }
       if (balance< amount ){
           System.out.println("Your current balance is less than the required amount you want to withdraw.");
           return;
       }
       balance-= amount;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    // Method to get the balance
    public double getBalance() {
        return balance;
    }
}
