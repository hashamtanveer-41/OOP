package org.hashLearning.Lab_5.Task_4;

public class Main {

    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "XLI", 2018);
        Car car2 = new Car("Buggati", "K52", 2008);

        System.out.println("--------Information of 1st Car--------");
        car1.displayInfo();

        System.out.println("\n--------Information of 2nd Car--------");
        car2.displayInfo();
    }
}
