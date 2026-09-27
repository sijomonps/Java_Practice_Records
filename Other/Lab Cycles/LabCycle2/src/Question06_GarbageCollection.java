// Date: 09-07-2026

package Other.LabCycle2.src;

public class Question06_GarbageCollection {

    // Item class
    static class Item {
        int id;
        String name;

        public Item(int id, String name) {
            this.id = id;
            this.name = name;
            System.out.println("Created: Item #" + id + " (" + name + ")");
        }

        // Finalize method
        @Override
        @SuppressWarnings("deprecation")
        protected void finalize() throws Throwable {
            System.out.println("--> finalize() called: Item #" + id + " (" + name + ") is being garbage collected.");
        }
    }

    public static void main(String[] args) {
        // Create objects
        Item item1 = new Item(1, "Laptop");
        Item item2 = new Item(2, "Smartphone");
        Item item3 = new Item(3, "Tablet");

        // Nullify references
        System.out.println("\nNullifying object references...");
        item1 = null;
        item2 = null;
        item3 = null;

        System.out.println("Requesting JVM to run Garbage Collector using System.gc()...\n");
        // Request garbage collection
        System.gc();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\nGarbage collection process complete.");
    }
}
