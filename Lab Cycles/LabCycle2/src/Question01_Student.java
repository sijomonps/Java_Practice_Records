package Other.LabCycle2.src;

/**
 * Question 1:
 * Write a Java program to create a Student class with a default constructor
 * that displays a welcome message when an object is created.
 *
 * Concepts Demonstrated:
 * - Default Constructor
 * - Object Creation
 */
public class Question01_Student {

    // Student class definition
    static class Student {
        // Default constructor - called automatically when object is created
        public Student() {
            System.out.println("Welcome to the Student Management System!");
            System.out.println("Default constructor has been successfully executed.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Question 1: Default Constructor Demonstration ===\n");

        // Creating an object of Student class using the default constructor
        System.out.println("Creating student object 1:");
        Student student1 = new Student();

        System.out.println("\nCreating student object 2:");
        Student student2 = new Student();
    }
}
