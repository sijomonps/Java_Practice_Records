// Date: 14-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question09_AreaOverloading {

    // Shape calculator
    static class ShapeCalculator {

        // Area of square
        public double area(double side) {
            return side * side;
        }

        // Area of rectangle
        public double area(double length, double breadth) {
            return length * breadth;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShapeCalculator calc = new ShapeCalculator();

        // Calculate area of square
        System.out.print("Enter side length of square: ");
        double side = scanner.nextDouble();
        double squareArea = calc.area(side);
        System.out.println("Area of Square (" + side + " x " + side + ") = " + squareArea);

        System.out.println();

        // Calculate area of rectangle
        System.out.print("Enter length of rectangle: ");
        double length = scanner.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        double breadth = scanner.nextDouble();
        double rectArea = calc.area(length, breadth);
        System.out.println("Area of Rectangle (" + length + " x " + breadth + ") = " + rectArea);

        scanner.close();
    }
}
