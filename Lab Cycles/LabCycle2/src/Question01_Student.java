// Date: 02-07-2026

package Other.LabCycle2.src;

public class Question01_Student {

    // Student class
    static class Student {
        // Default constructor
        public Student() {
            System.out.println("Welcome to the Student Management System!");
            System.out.println("Default constructor has been successfully executed.");
        }
    }

    public static void main(String[] args) {
        // Create student objects
        System.out.println("Creating student object 1:");
        Student student1 = new Student();

        System.out.println("\nCreating student object 2:");
        Student student2 = new Student();
    }
}
