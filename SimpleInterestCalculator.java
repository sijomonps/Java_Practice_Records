import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double DEFAULT_RATE = 5.0;

        System.out.print("Enter Principal Amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Time: ");
        double time = sc.nextDouble();

        System.out.print("Enter Rate: ");
        double rate = sc.nextDouble();
        if (rate == 0){
            rate = DEFAULT_RATE;
        }

        double interest = (principal * DEFAULT_RATE * time) / 100;

        System.out.println("Interest = " + interest);
    }
}