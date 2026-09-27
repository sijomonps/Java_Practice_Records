// Date: 13-07-2026

package Other.LabCycle2.src;

public class Question08_MethodOverloadingDisplay {

    // Printer class
    static class Printer {

        // Display integer
        public void display(int value) {
            System.out.println("Displaying Integer value : " + value);
        }

        // Display double
        public void display(double value) {
            System.out.println("Displaying Double value  : " + value);
        }

        // Display string
        public void display(String value) {
            System.out.println("Displaying String value  : \"" + value + "\"");
        }
    }

    public static void main(String[] args) {
        // Create printer object
        Printer printer = new Printer();

        // Call overloaded methods
        printer.display(42);
        printer.display(99.75);
        printer.display("Hello, Marian College!");
    }
}
