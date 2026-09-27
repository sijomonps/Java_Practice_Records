// Date: 18-06-2026

package Other.LabCycle1.src;

import java.util.Scanner;

public class Task12_StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        // Calculate grade
        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade = A");
        }
        else if (marks >= 80) {
            System.out.println("Grade = B");
        }
        else if (marks >= 70) {
            System.out.println("Grade = C");
        }
        else {
            System.out.println("Grade = D");
        }

        sc.close();
    }
}
