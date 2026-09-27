// Date: 17-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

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

        // Calculate box volume
        public double getVolume() {
            return length * width * height;
        }
    }

    // Method to compare two box objects
    public static void displayLargerBox(Box b1, Box b2) {
        double vol1 = b1.getVolume();
        double vol2 = b2.getVolume();

        System.out.println("\n--- Box Volume Comparison ---");
        System.out.println(b1.label + " Volume = " + vol1 + " (Dimensions: " + b1.length + " x " + b1.width + " x " + b1.height + ")");
        System.out.println(b2.label + " Volume = " + vol2 + " (Dimensions: " + b2.length + " x " + b2.width + " x " + b2.height + ")");

        // Check which box is larger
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

        // Read dimensions for Box 1
        System.out.println("Enter dimensions for Box 1:");
        System.out.print("Length: ");
        double l1 = scanner.nextDouble();
        System.out.print("Width : ");
        double w1 = scanner.nextDouble();
        System.out.print("Height: ");
        double h1 = scanner.nextDouble();
        Box box1 = new Box("Box 1", l1, w1, h1);

        // Read dimensions for Box 2
        System.out.println("\nEnter dimensions for Box 2:");
        System.out.print("Length: ");
        double l2 = scanner.nextDouble();
        System.out.print("Width : ");
        double w2 = scanner.nextDouble();
        System.out.print("Height: ");
        double h2 = scanner.nextDouble();
        Box box2 = new Box("Box 2", l2, w2, h2);

        // Compare both box objects
        displayLargerBox(box1, box2);

        scanner.close();
    }
}
