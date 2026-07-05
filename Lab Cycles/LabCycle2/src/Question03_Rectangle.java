package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 3:
 * Write a Java program to create a Rectangle class demonstrating constructor
 * overloading using default and parameterized constructors, and display both areas.
 *
 * Concepts Demonstrated:
 * - Constructor Overloading
 * - Default vs Parameterized Constructor
 * - Method to calculate area
 */
public class Question03_Rectangle {

    // Rectangle class
    static class Rectangle {
        double length;
        double breadth;

        // 1. Default constructor (sets default dimensions, e.g., length=0, breadth=0 or length=1, breadth=1)
        public Rectangle() {
            length = 0.0;
            breadth = 0.0;
        }

        // 2. Parameterized constructor (sets custom dimensions)
        public Rectangle(double l, double b) {
            length = l;
            breadth = b;
        }

        // Method to calculate area of rectangle
        public double calculateArea() {
            return length * breadth;
        }

        // Method to display dimensions and area
        public void displayArea(String rectangleType) {
            System.out.println(rectangleType + " Dimensions: " + length + " x " + breadth);
            System.out.println(rectangleType + " Area: " + calculateArea());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 3: Constructor Overloading (Rectangle) ===\n");

        // Object 1: Created using Default Constructor
        Rectangle rectDefault = new Rectangle();
        rectDefault.displayArea("Default Rectangle");

        System.out.println();

        // Object 2: Created using Parameterized Constructor with user input
        System.out.print("Enter length for custom rectangle: ");
        double len = scanner.nextDouble();

        System.out.print("Enter breadth for custom rectangle: ");
        double brd = scanner.nextDouble();

        Rectangle rectParam = new Rectangle(len, brd);
        rectParam.displayArea("Custom Rectangle");

        scanner.close();
    }
}
