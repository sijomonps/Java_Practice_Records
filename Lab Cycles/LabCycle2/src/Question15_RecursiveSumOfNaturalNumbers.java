package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 15:
 * Write a Java program to calculate the sum of the first n natural numbers
 * using a recursive method.
 *
 * Concepts Demonstrated:
 * - Direct Recursion
 * - Summation: sum(n) = n + sum(n - 1) with sum(1) = 1
 */
public class Question15_RecursiveSumOfNaturalNumbers {

    // Recursive method to find sum of first n natural numbers
    public static int calculateSum(int n) {
        // Base case: sum of first 1 natural number is 1 (or 0 for n <= 0)
        if (n <= 1) {
            return n;
        }

        // Recursive case: n + sum of previous (n - 1) numbers
        return n + calculateSum(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 15: Recursive Sum of Natural Numbers ===\n");

        System.out.print("Enter value of n (positive integer): ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            int sum = calculateSum(n);
            System.out.println("Sum of first " + n + " natural numbers = " + sum);
        }

        scanner.close();
    }
}
