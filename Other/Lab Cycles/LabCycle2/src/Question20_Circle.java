// Date: 30-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question20_Circle {

    // Circle class
    static class Circle {
        // Final constant for PI
        final double PI = 3.141592653589793;

        double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        // Calculate area
        public double calculateArea() {
            return PI * radius * radius;
        }

        // Calculate circumference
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

        System.out.print("Enter radius of the circle: ");
        double radius = scanner.nextDouble();

        // Create circle object
        Circle circle = new Circle(radius);

        System.out.println("\n--- Circle Results ---");
        circle.display();

        scanner.close();
    }
}
