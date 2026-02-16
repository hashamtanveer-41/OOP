package org.hashLearning.Lab_5.Task_5;

public class Main {

    public static void main(String[] args) {

        // Creating Object of Employee Class
        Employee employee1 = new Employee("Hasham", 20000);
        System.out.println("--------Annual Salary calculator--------");
        // Printing annual Salary of the employee
        System.out.println("Annual salary of employee "+employee1.getName()+" is: "+employee1.annualSalary());
    }
}