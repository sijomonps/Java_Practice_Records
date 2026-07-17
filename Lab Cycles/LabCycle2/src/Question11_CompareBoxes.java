package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 11:
 * Write a Java program to create a Box class with length, width, and height,
 * pass two Box objects to a method, and determine and display the larger box based on volume.
 *
 * Concepts Demonstrated:
 * - Passing Multiple Objects to a Method
 * - Comparing Object States
 * - Volume Calculation
 */
public class Question11_CompareBoxes {

    // Box class
    static class Box {
        String label;
        double length;
        double width;
        double height;

        public Box(String label, double length, double width, double height) {
            this.label = label;
            this.length = length;
            this.width = width;
            this.height = height;
        }

        // Method to calculate box volume
        public double getVolume() {
            return length * width * height;
        }
    }

    // Method that accepts two Box objects and determines the larger one
    public static void displayLargerBox(Box b1, Box b2) {
        double vol1 = b1.getVolume();
        double vol2 = b2.getVolume();

        System.out.println("\n--- Box Comparison Results ---");
        System.out.println(b1.label + " Volume = " + vol1 + " (Dimensions: " + b1.length + " x " + b1.width + " x " + b1.height + ")");
        System.out.println(b2.label + " Volume = " + vol2 + " (Dimensions: " + b2.length + " x " + b2.width + " x " + b2.height + ")");

        if (vol1 > vol2) {
            System.out.println("Result: " + b1.label + " is larger with volume " + vol1);
        } else if (vol2 > vol1) {
            System.out.println("Result: " + b2.label + " is larger with volume " + vol2);
        } else {
            System.out.println("Result: Both boxes have equal volume of " + vol1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 11: Passing Two Box Objects for Comparison ===\n");

        // Input for Box 1
        System.out.println("Enter dimensions for Box 1:");
        System.out.print("Length: ");
        double l1 = scanner.nextDouble();
        System.out.print("Width : ");
        double w1 = scanner.nextDouble();
        System.out.print("Height: ");
        double h1 = scanner.nextDouble();
        Box box1 = new Box("Box 1", l1, w1, h1);

        // Input for Box 2
        System.out.println("\nEnter dimensions for Box 2:");
        System.out.print("Length: ");
        double l2 = scanner.nextDouble();
        System.out.print("Width : ");
        double w2 = scanner.nextDouble();
        System.out.print("Height: ");
        double h2 = scanner.nextDouble();
        Box box2 = new Box("Box 2", l2, w2, h2);

        // Pass both Box objects to comparison method
        displayLargerBox(box1, box2);

        scanner.close();
    }
}
