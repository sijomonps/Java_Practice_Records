package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 2:
 * Write a Java program to create an Employee class with a parameterized constructor
 * to initialize employee name and salary, and display the details.
 *
 * Concepts Demonstrated:
 * - Parameterized Constructor
 * - Instance Variables
 * - Display Method
 */
public class Question02_Employee {

    // Employee class
    static class Employee {
        // Instance variables
        String name;
        double salary;

        // Parameterized constructor to initialize instance variables
        public Employee(String empName, double empSalary) {
            name = empName;
            salary = empSalary;
        }

        // Method to display employee details
        public void display() {
            System.out.println("Employee Name   : " + name);
            System.out.println("Employee Salary : Rs. " + salary);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 2: Parameterized Constructor Demonstration ===\n");

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = scanner.nextDouble();

        // Creating Employee object by passing arguments to the parameterized constructor
        Employee emp1 = new Employee(name, salary);

        System.out.println("\n--- Employee Details ---");
        emp1.display();

        scanner.close();
    }
}
