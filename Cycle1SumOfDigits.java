public class Cycle1SumOfDigits {
    public static void main(String[] args) {

        int number = 4567;
        int sum = 0;

        while (number > 0) {
            int digit = number % 10; // Get the last digit
            sum = sum + digit;       // Add it to sum
            number = number / 10;    // Remove the last digit
        }

        System.out.println("Sum of digits = " + sum);
    }
}
