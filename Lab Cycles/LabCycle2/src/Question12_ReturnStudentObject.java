package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 12:
 * Write a Java program to create a method that creates and returns a Student object,
 * and display the returned student's name and marks.
 *
 * Concepts Demonstrated:
 * - Returning an Object from a Method
 * - Factory/Creation Method Pattern
 */
public class Question12_ReturnStudentObject {

    // Student class
    static class Student {
        String name;
        double marks;

        public Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }

        public void display() {
            System.out.println("Student Name : " + name);
            System.out.println("Student Mark : " + marks);
        }
    }

    // Method that creates and returns a Student object
    public static Student createStudent(String name, double marks) {
        // Instantiate and initialize the object inside the method
        Student newStudent = new Student(name, marks);

        // Return the object reference
        return newStudent;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 12: Returning an Object from a Method ===\n");

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = scanner.nextDouble();

        // Call method and store the returned Student object
        Student returnedStudent = createStudent(name, marks);

        System.out.println("\n--- Details of Returned Student Object ---");
        returnedStudent.display();

        scanner.close();
    }
}
