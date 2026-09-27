// Date: 18-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question12_ReturnStudentObject {

    // Student class
    static class Student {
        String name;
        double marks;

        public Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }

        // Display details
        public void display() {
            System.out.println("Student Name : " + name);
            System.out.println("Student Mark : " + marks);
        }
    }

    // Method to create and return student object
    public static Student createStudent(String name, double marks) {
        Student newStudent = new Student(name, marks);
        return newStudent;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = scanner.nextDouble();

        // Get student object from method
        Student returnedStudent = createStudent(name, marks);

        System.out.println("\n--- Details of Returned Student Object ---");
        returnedStudent.display();

        scanner.close();
    }
}
