package Other.LabCycle2.src;

/**
 * Question 8:
 * Write a Java program to demonstrate method overloading by creating
 * overloaded display() methods for integer, double, and String data types.
 *
 * Concepts Demonstrated:
 * - Method Overloading (Compile-Time Polymorphism)
 * - Same method name with different parameter data types
 */
public class Question08_MethodOverloadingDisplay {

    // Helper printer class with overloaded display() methods
    static class Printer {

        // 1. Overloaded display() for integer
        public void display(int value) {
            System.out.println("Displaying Integer value : " + value);
        }

        // 2. Overloaded display() for double
        public void display(double value) {
            System.out.println("Displaying Double value  : " + value);
        }

        // 3. Overloaded display() for String
        public void display(String value) {
            System.out.println("Displaying String value  : \"" + value + "\"");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Question 8: Method Overloading for display() ===\n");

        Printer printer = new Printer();

        // Calling display(int)
        printer.display(42);

        // Calling display(double)
        printer.display(99.75);

        // Calling display(String)
        printer.display("Hello, Marian College!");
    }
}
