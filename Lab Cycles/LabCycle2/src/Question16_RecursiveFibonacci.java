package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 16:
 * Write a Java program to find the nth Fibonacci number
 * using a recursive method.
 *
 * Concepts Demonstrated:
 * - Tree Recursion / Multiple Recursive Calls
 * - Fibonacci definition: fib(n) = fib(n - 1) + fib(n - 2)
 *   with fib(0) = 0, fib(1) = 1 (or 1st = 0, 2nd = 1, 3rd = 1...)
 */
public class Question16_RecursiveFibonacci {

    // Recursive method to find nth Fibonacci number
    public static int fibonacci(int n) {
        // Base cases
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        // Recursive case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 16: Recursive Fibonacci ===\n");

        System.out.print("Enter value of n (0-indexed or 1-indexed term): ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Fibonacci term index cannot be negative.");
        } else {
            int result = fibonacci(n);
            System.out.println("The Fibonacci number at position " + n + " is: " + result);

            System.out.print("Fibonacci series up to " + n + " terms: ");
            for (int i = 0; i <= n; i++) {
                System.out.print(fibonacci(i) + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
