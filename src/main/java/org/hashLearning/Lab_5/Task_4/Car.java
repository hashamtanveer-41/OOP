package org.hashLearning.Lab_5.Task_4;

public class Car {

    // Declaring the attributes of the Car class
    private String brand;
    private String model;
    private int year;

    // All argument Constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method to display information
    public void displayInfo(){
        System.out.println("The brand of the car is: "+ brand+
                " model of the car is: "+ model+
                " year of the manufacturing of the car is: "+ year);
    }
}

