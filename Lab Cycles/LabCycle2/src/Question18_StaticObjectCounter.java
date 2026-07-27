package Other.LabCycle2.src;

/**
 * Question 18:
 * Write a Java program to count the total number of objects created
 * for a class using a static variable.
 *
 * Concepts Demonstrated:
 * - Static Variables (Class-level variables shared across all instances)
 * - Object Counting in Constructor
 * - Static Methods
 */
public class Question18_StaticObjectCounter {

    // Student class with a static counter
    static class Student {
        // Static variable shared by all instances of Student class
        static int objectCount = 0;

        // Instance variables
        int studentId;
        String studentName;

        // Constructor increments the static counter each time an object is instantiated
        public Student(int id, String name) {
            this.studentId = id;
            this.studentName = name;
            objectCount++; // Increment static counter
        }

        // Static method to get the total number of objects created
        public static int getTotalStudents() {
            return objectCount;
        }

        public void display() {
            System.out.println("Student ID: " + studentId + ", Name: " + studentName);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Question 18: Static Object Counter ===\n");

        System.out.println("Initial object count: " + Student.getTotalStudents());

        System.out.println("\nCreating Student 1...");
        Student s1 = new Student(101, "Rahul");
        s1.display();
        System.out.println("Current Total Objects: " + Student.getTotalStudents());

        System.out.println("\nCreating Student 2...");
        Student s2 = new Student(102, "Sneha");
        s2.display();
        System.out.println("Current Total Objects: " + Student.getTotalStudents());

        System.out.println("\nCreating Student 3...");
        Student s3 = new Student(103, "Aljo");
        s3.display();
        System.out.println("Current Total Objects: " + Student.getTotalStudents());

        System.out.println("\n==========================================");
        System.out.println("Final Total Number of Student Objects Created = " + Student.getTotalStudents());
        System.out.println("==========================================");
    }
}
