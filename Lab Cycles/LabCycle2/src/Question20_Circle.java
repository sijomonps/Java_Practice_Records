package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 20:
 * Write a Java program to calculate the area and circumference of a circle
 * using a 'final' constant for PI.
 *
 * Concepts Demonstrated:
 * - 'final' Keyword for Constants (Cannot be modified after initialization)
 * - Circle Area Formula: Area = PI * r * r
 * - Circle Circumference Formula: Circumference = 2 * PI * r
 */
public class Question20_Circle {

    // Circle class with final constant PI
    static class Circle {
        // 'final' constant - value is fixed and cannot be reassigned
        final double PI = 3.141592653589793;

        double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        // Method to calculate area
        public double calculateArea() {
            return PI * radius * radius;
        }

        // Method to calculate circumference / perimeter
        public double calculateCircumference() {
            return 2 * PI * radius;
        }

        // Display results
        public void display() {
            System.out.println("Circle Radius        : " + radius);
            System.out.println("Constant PI Used     : " + PI);
            System.out.println("Area of Circle       : " + calculateArea());
            System.out.println("Circumference        : " + calculateCircumference());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 20: 'final' Constant & Circle Calculations ===\n");

        System.out.print("Enter radius of the circle: ");
        double radius = scanner.nextDouble();

        Circle circle = new Circle(radius);

        System.out.println("\n--- Circle Results ---");
        circle.display();

        scanner.close();
    }
}
