package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 13:
 * Write a Java program to create a method that calculates the area of a circle,
 * encapsulates the result in a Circle object, returns the object, and displays the details.
 *
 * Concepts Demonstrated:
 * - Returning an Object with Calculated State from a Method
 * - Encapsulating properties and calculated results in an object
 */
public class Question13_ReturnCircleObject {

    // Circle class
    static class Circle {
        double radius;
        double area;

        public Circle(double radius, double area) {
            this.radius = radius;
            this.area = area;
        }

        public void display() {
            System.out.println("Circle Radius : " + radius);
            System.out.println("Circle Area   : " + area);
        }
    }

    // Method that calculates area and returns a populated Circle object
    public static Circle computeAndCreateCircle(double radius) {
        // Calculate area of circle: Area = PI * r * r
        double calculatedArea = Math.PI * radius * radius;

        // Create and return the Circle object
        return new Circle(radius, calculatedArea);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 13: Returning a Circle Object after Area Calculation ===\n");

        System.out.print("Enter Radius of Circle: ");
        double r = scanner.nextDouble();

        // Call method which calculates area and returns Circle object
        Circle myCircle = computeAndCreateCircle(r);

        System.out.println("\n--- Returned Circle Object Details ---");
        myCircle.display();

        scanner.close();
    }
}
