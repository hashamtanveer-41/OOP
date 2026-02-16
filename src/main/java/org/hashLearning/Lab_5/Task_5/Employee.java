package org.hashLearning.Lab_5.Task_5;

public class Employee {

    // Declaring the attributes of the Car class
    private String name;
    private double salary;
    // All argument Constructor
    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to return annual salary
    public double annualSalary(){
        return salary*12;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

