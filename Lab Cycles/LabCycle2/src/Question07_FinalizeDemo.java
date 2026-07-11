package Other.LabCycle2.src;

/**
 * Question 7:
 * Write a Java program to demonstrate the finalize() method by making
 * an object eligible for garbage collection (e.g., nullifying its reference).
 *
 * NOTE: The finalize() method has been deprecated since Java 9 and is marked
 * for removal in future Java versions. It is demonstrated here solely for
 * academic and historical lab assignment purposes.
 *
 * Concepts Demonstrated:
 * - Making an object eligible for Garbage Collection (Nullifying reference)
 * - Overriding finalize()
 * - Observing Garbage Collector execution
 */
public class Question07_FinalizeDemo {

    // Class demonstrating finalize()
    static class Resource {
        String resourceName;

        public Resource(String name) {
            this.resourceName = name;
            System.out.println("Resource allocated: " + resourceName);
        }

        // finalize() callback method
        @Override
        @SuppressWarnings("deprecation")
        protected void finalize() throws Throwable {
            System.out.println(">>> finalize() invoked for: " + resourceName + ". Resource cleaned up.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Question 7: finalize() Demonstration ===\n");

        // 1. Create an object
        Resource res = new Resource("Database Connection Pool");

        System.out.println("\nNullifying the object reference to make it eligible for GC...");
        // 2. Make the object eligible for GC
        res = null;

        System.out.println("Calling System.gc()...\n");
        // 3. Requesting Garbage Collection
        System.gc();

        // Allow GC thread to run finalization
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }

        System.out.println("\nProgram execution finished.");
    }
}
