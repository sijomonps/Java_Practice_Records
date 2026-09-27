// Date: 06-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question04_ThisKeyword {

    // Student class
    static class Student {
        int rollNumber;
        String name;
        double marks;

        // Constructor using this keyword
        public Student(int rollNumber, String name, double marks) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.marks = marks;
        }

        // Display student details
        public void display() {
            System.out.println("Roll Number : " + this.rollNumber);
            System.out.println("Name        : " + this.name);
            System.out.println("Marks       : " + this.marks);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input
        System.out.print("Enter Roll Number: ");
        int roll = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();

        // Create student object
        Student student = new Student(roll, name, marks);

        System.out.println("\n--- Student Information ---");
        student.display();

        scanner.close();
    }
}
