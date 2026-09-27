// Date: 16-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question10_PassObjectToMethod {

    // Student class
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

    // Method that accepts student object
    public static void printStudentDetails(Student s) {
        System.out.println("--------------------------------");
        System.out.println("Roll Number : " + s.rollNo);
        System.out.println("Name        : " + s.name);
        System.out.println("Marks       : " + s.marks);
        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int roll = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();

        // Create student object
        Student studentObj = new Student(roll, name, marks);

        System.out.println("\nPassing student object to printStudentDetails() method:");
        // Pass object to method
        printStudentDetails(studentObj);

        scanner.close();
    }
}
