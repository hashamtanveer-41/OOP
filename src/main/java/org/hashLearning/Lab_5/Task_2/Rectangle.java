package org.hashLearning.Lab_5.Task_2;

public class Rectangle {

    // Declaring attributes of the Rectangle class
    private double width=1;
    private double length=1;

    // No args constructor
    public Rectangle() {
    }

    // All arguments constructor
    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    // Methods to get width, length, area and perimeter
    public double getWidth() {
        return width;
    }
    public double getLength() {
        return length;
    }
    public double getArea(){
        return width*length;
    }
    public double getPerimeter(){
        return 2*(width+length);
    }

}
