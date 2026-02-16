package org.hashLearning.Lab_5.Task_1;

public class Main{
    public static void main(String[] args) {

        // Creating Objects of Student Class
        Student student1 = new Student("Ali", 21, 89);
        Student student2 = new Student("Ahmed", 24, 90);

        // Printing the details of the students
        System.out.println("The details of the students are: ");
        System.out.println("Name of Student 1 are: "+student1.name );
        System.out.println("Age of Student 1 are: "+student1.age );
        System.out.println("Marks of Student 1 are: "+student1.marks );

        System.out.println("\nName of Student 2 are: "+student2.name );
        System.out.println("Age of Student 2 are: "+student2.age );
        System.out.println("Marks of Student 2 are: "+student2.marks );
    }
}


