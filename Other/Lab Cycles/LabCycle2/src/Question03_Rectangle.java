// Date: 05-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question03_Rectangle {

    // Rectangle class
    static class Rectangle {
        double length;
        double breadth;

        // Default constructor
        public Rectangle() {
            length = 0.0;
            breadth = 0.0;
        }

        // Parameterized constructor
        public Rectangle(double l, double b) {
            length = l;
            breadth = b;
        }

        // Calculate area
        public double calculateArea() {
            return length * breadth;
        }

        // Display dimensions and area
        public void displayArea(String rectangleType) {
            System.out.println(rectangleType + " Dimensions: " + length + " x " + breadth);
            System.out.println(rectangleType + " Area: " + calculateArea());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create object using default constructor
        Rectangle rectDefault = new Rectangle();
        rectDefault.displayArea("Default Rectangle");

        System.out.println();

        // Read dimensions for custom rectangle
        System.out.print("Enter length for custom rectangle: ");
        double len = scanner.nextDouble();

        System.out.print("Enter breadth for custom rectangle: ");
        double brd = scanner.nextDouble();

        // Create object using parameterized constructor
        Rectangle rectParam = new Rectangle(len, brd);
        rectParam.displayArea("Custom Rectangle");

        scanner.close();
    }
}
