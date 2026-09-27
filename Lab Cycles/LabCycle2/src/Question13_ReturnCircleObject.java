// Date: 20-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question13_ReturnCircleObject {

    // Circle class
    static class Circle {
        double radius;
        double area;

        public Circle(double radius, double area) {
            this.radius = radius;
            this.area = area;
        }

        // Display circle details
        public void display() {
            System.out.println("Circle Radius : " + radius);
            System.out.println("Circle Area   : " + area);
        }
    }

    // Method to calculate area and return circle object
    public static Circle computeAndCreateCircle(double radius) {
        double calculatedArea = Math.PI * radius * radius;
        return new Circle(radius, calculatedArea);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Radius of Circle: ");
        double r = scanner.nextDouble();

        // Call method to get circle object
        Circle myCircle = computeAndCreateCircle(r);

        System.out.println("\n--- Returned Circle Object Details ---");
        myCircle.display();

        scanner.close();
    }
}
