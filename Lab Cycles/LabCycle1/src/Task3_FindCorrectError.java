// Date: 05-06-2026

package Other.LabCycle1.src;

import java.util.Scanner;

public class Task3_FindCorrectError {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int sum = a + b + c;

        // Calculate average
        double average = sum / 3.0;

        System.out.println("Average = " + average);

        sc.close();
    }
}
