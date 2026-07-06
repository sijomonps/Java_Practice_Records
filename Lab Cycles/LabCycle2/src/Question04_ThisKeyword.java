package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 4:
 * Write a Java program to demonstrate the use of the 'this' keyword
 * to distinguish between instance variables and local method/constructor parameters.
 *
 * Concepts Demonstrated:
 * - 'this' keyword as a reference to current object
 * - Resolving variable shadowing (instance variable vs local variable)
 */
public class Question04_ThisKeyword {

    // Student class demonstrating 'this' keyword
    static class Student {
        // Instance variables
        int rollNumber;
        String name;
        double marks;

        // Constructor where parameter names match instance variable names exactly
        public Student(int rollNumber, String name, double marks) {
            // 'this.rollNumber' refers to the instance variable of the current object
            // 'rollNumber' refers to the local parameter passed to the constructor
            this.rollNumber = rollNumber;
            this.name = name;
            this.marks = marks;
        }

        // Method to display student details
        public void display() {
            System.out.println("Roll Number : " + this.rollNumber);
            System.out.println("Name        : " + this.name);
            System.out.println("Marks       : " + this.marks);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 4: 'this' Keyword Demonstration ===\n");

        System.out.print("Enter Roll Number: ");
        int roll = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();

        // Instantiate object passing local values
        Student student = new Student(roll, name, marks);

        System.out.println("\n--- Student Information (Initialized using 'this') ---");
        student.display();

        scanner.close();
    }
}
