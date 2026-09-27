// Date: 23-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question15_RecursiveSumOfNaturalNumbers {

    // Recursive method to find sum
    public static int calculateSum(int n) {
        // Base case
        if (n <= 1) {
            return n;
        }

        // Recursive call
        return n + calculateSum(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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
