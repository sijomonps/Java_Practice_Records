package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 14:
 * Write a Java program to calculate the factorial of a given positive integer
 * using a recursive method.
 *
 * Concepts Demonstrated:
 * - Recursion (Base Case and Recursive Step)
 * - Factorial Calculation: n! = n * (n - 1)! with 0! = 1, 1! = 1
 */
public class Question14_RecursiveFactorial {

    // Recursive method to find factorial
    public static long factorial(int n) {
        // Base case: factorial of 0 or 1 is 1
        if (n <= 1) {
            return 1;
        }

        // Recursive case: n * factorial(n - 1)
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 14: Recursive Factorial ===\n");

        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long result = factorial(number);
            System.out.println("Factorial of " + number + " (" + number + "!) = " + result);
        }

        scanner.close();
    }
}
