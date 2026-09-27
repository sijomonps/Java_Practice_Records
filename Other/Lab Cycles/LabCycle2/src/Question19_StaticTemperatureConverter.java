// Date: 29-07-2026

package Other.LabCycle2.src;

import java.util.Scanner;

public class Question19_StaticTemperatureConverter {

    // Utility class with static conversion methods
    static class TemperatureConverter {

        // Celsius to Fahrenheit
        public static double toFahrenheit(double celsius) {
            return (celsius * 9.0 / 5.0) + 32.0;
        }

        // Fahrenheit to Celsius
        public static double toCelsius(double fahrenheit) {
            return (fahrenheit - 32.0) * 5.0 / 9.0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsiusInput = scanner.nextDouble();

        // Call static method directly
        double fahrenheitResult = TemperatureConverter.toFahrenheit(celsiusInput);

        System.out.println("\n--- Conversion Result ---");
        System.out.println(celsiusInput + " °C = " + fahrenheitResult + " °F");

        scanner.close();
    }
}
