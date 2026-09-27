// Date: 24-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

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

        // Recursive call
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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
