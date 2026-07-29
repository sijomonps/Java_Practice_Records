package Other.LabCycle2.src;

import java.util.Scanner;

/**
 * Question 19:
 * Write a Java program to convert temperature from Celsius to Fahrenheit
 * using a static method (without instantiating the class).
 *
 * Concepts Demonstrated:
 * - Static Methods (Invoked directly via ClassName.methodName())
 * - Utility Methods
 * - Temperature Conversion Formula: F = (C * 9/5) + 32
 */
public class Question19_StaticTemperatureConverter {

    // Utility class containing static conversion method
    static class TemperatureConverter {

        // Static method - can be called without creating an object of TemperatureConverter
        public static double toFahrenheit(double celsius) {
            return (celsius * 9.0 / 5.0) + 32.0;
        }

        // Additional static helper: Fahrenheit to Celsius
        public static double toCelsius(double fahrenheit) {
            return (fahrenheit - 32.0) * 5.0 / 9.0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Question 19: Static Method (Temperature Converter) ===\n");

        System.out.print("Enter temperature in Celsius: ");
        double celsiusInput = scanner.nextDouble();

        // Calling the static method directly using ClassName.methodName()
        double fahrenheitResult = TemperatureConverter.toFahrenheit(celsiusInput);

        System.out.println("\n--- Conversion Result ---");
        System.out.println(celsiusInput + " °C = " + fahrenheitResult + " °F");

        scanner.close();
    }
}
