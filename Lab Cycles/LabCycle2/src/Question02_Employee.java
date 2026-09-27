// Date: 03-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question02_Employee {

    // Employee class
    static class Employee {
        String name;
        double salary;

        // Parameterized constructor
        public Employee(String empName, double empSalary) {
            name = empName;
            salary = empSalary;
        }

        // Display employee details
        public void display() {
            System.out.println("Employee Name   : " + name);
            System.out.println("Employee Salary : Rs. " + salary);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read employee details
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = scanner.nextDouble();

        // Create employee object
        Employee emp1 = new Employee(name, salary);

        System.out.println("\n--- Employee Details ---");
        emp1.display();

        scanner.close();
    }
}
