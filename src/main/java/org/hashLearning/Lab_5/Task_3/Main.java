    package org.hashLearning.Lab_5.Task_3;

    public class Main {
        public static void main(String[] args) {
            // Declaring the object of BankAccount class and initializing values
            BankAccount account1 = new BankAccount("Ali", 10000);

            // Depositing money
            account1.depositMoney(20000);
            // Inputting more amount then the balance
            account1.withdrawMoney(300000);
            // Withdraw money
            account1.withdrawMoney(30000);

            System.out.println("The current balance of "+
                    account1.getAccountHolder()+
                    " is: "+ account1.getBalance());
        }
    }
    
    
