package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 10:
 * Write a Java program to create a Student class, pass a Student object
 * to a method, and display the student's details.
 *
 * Concepts Demonstrated:
 * - Passing Objects as Method Parameters (Pass by Reference Value)
 * - Accessing object fields inside a method
 */
public class Question10_PassObjectToMethod {

    // Student entity class
    static class Student {
        int rollNo;
        String name;
        double marks;

        public Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }
    }

    // Method that accepts a Student object as a parameter
    public static void printStudentDetails(Student s) {
        System.out.println("--------------------------------");
        System.out.println("Roll Number : " + s.rollNo);
        System.out.println("Name        : " + s.name);
        System.out.println("Marks       : " + s.marks);
        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 10: Passing Object to Method ===\n");

        System.out.print("Enter Roll Number: ");
        int roll = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();

        // 1. Create a Student object
        Student studentObj = new Student(roll, name, marks);

        System.out.println("\nPassing student object to printStudentDetails() method:");
        // 2. Pass the object as an argument to the method
        printStudentDetails(studentObj);

        scanner.close();
    }
}
