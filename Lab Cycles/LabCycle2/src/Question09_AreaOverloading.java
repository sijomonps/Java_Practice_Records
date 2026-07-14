package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 9:
 * Write a Java program to calculate the area of a square and a rectangle
 * using an overloaded area() method.
 *
 * Concepts Demonstrated:
 * - Method Overloading with different number of parameters
 * - Area of Square (1 parameter: side)
 * - Area of Rectangle (2 parameters: length, breadth)
 */
public class Question09_AreaOverloading {

    // Geometry calculator with overloaded area methods
    static class ShapeCalculator {

        // 1. Area of Square: takes 1 parameter (side)
        public double area(double side) {
            return side * side;
        }

        // 2. Area of Rectangle: takes 2 parameters (length, breadth)
        public double area(double length, double breadth) {
            return length * breadth;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShapeCalculator calc = new ShapeCalculator();

        System.out.println("=== Question 9: Overloaded area() Method ===\n");

        // 1. Calculating area of Square
        System.out.print("Enter side length of square: ");
        double side = scanner.nextDouble();
        double squareArea = calc.area(side); // Calls area(double)
        System.out.println("Area of Square (" + side + " x " + side + ") = " + squareArea);

        System.out.println();

        // 2. Calculating area of Rectangle
        System.out.print("Enter length of rectangle: ");
        double length = scanner.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        double breadth = scanner.nextDouble();
        double rectArea = calc.area(length, breadth); // Calls area(double, double)
        System.out.println("Area of Rectangle (" + length + " x " + breadth + ") = " + rectArea);

        scanner.close();
    }
}
