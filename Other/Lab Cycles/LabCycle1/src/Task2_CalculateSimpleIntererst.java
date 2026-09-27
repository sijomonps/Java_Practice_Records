// Date: 03-06-2026

package Other.LabCycle1.src;

import java.util.Scanner;

public class Task2_CalculateSimpleIntererst {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read input
        System.out.print("Enter Principal: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate: ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time: ");
        double time = sc.nextDouble();

        // Calculate simple interest and amount
        double simpleInterest = (principal * rate * time) / 100;

        double amount = principal + simpleInterest;

        // Display results
        System.out.println("Simple Interest = " + simpleInterest);
        System.out.println("Amount = " + amount);

        sc.close();
    }
}
