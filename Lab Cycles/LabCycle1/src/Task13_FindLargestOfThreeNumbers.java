// Date: 20-06-2026

package Other.LabCycle1.src;

import java.util.Scanner;

public class Task13_FindLargestOfThreeNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        // Find largest number
        if (a >= b && a >= c) {
            System.out.println("Largest = " + a);
        }
        else if (b >= a && b >= c) {
            System.out.println("Largest = " + b);
        }
        else {
            System.out.println("Largest = " + c);
        }

        sc.close();
    }
}
