package Other.LabCycle2.src;

/**
 * Question 6:
 * Write a Java program to create multiple objects, request garbage collection
 * using System.gc(), and demonstrate object destruction using finalize().
 *
 * NOTE: The finalize() method has been deprecated since Java 9 and is marked
 * for removal in future Java versions. It is implemented here specifically
 * to fulfill the historical requirement of the lab curriculum.
 *
 * Concepts Demonstrated:
 * - Object lifecycle and dereferencing
 * - Garbage collection request with System.gc()
 * - finalize() method cleanup callback
 */
public class Question06_GarbageCollection {

    // Demo class overriding finalize()
    static class Item {
        int itemId;

        public Item(int id) {
            this.itemId = id;
            System.out.println("Item " + itemId + " created.");
        }

        // finalize() method is called by the Garbage Collector before destroying an unreferenced object
        @Override
        @SuppressWarnings("deprecation")
        protected void finalize() throws Throwable {
            System.out.println("Item " + itemId + " is being destroyed by Garbage Collector (finalize() called).");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Question 6: Garbage Collection with System.gc() ===\n");

        // Step 1: Create multiple objects
        Item item1 = new Item(101);
        Item item2 = new Item(102);
        Item item3 = new Item(103);

        System.out.println("\nDereferencing objects (making them eligible for Garbage Collection)...");
        // Step 2: Make objects eligible for Garbage Collection by setting references to null
        item1 = null;
        item2 = null;
        item3 = null;

        System.out.println("Requesting JVM to run Garbage Collector using System.gc()...\n");
        // Step 3: Requesting garbage collection
        System.gc();

        // Brief pause to allow the garbage collection thread time to invoke finalize()
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\nGarbage collection process complete.");
    }
}
