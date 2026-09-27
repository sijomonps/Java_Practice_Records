// Date: 11-07-2026

package Other.LabCycle2.src;

public class Question07_FinalizeDemo {

    // Resource class
    static class Resource {
        String resourceName;

        public Resource(String name) {
            this.resourceName = name;
            System.out.println("Resource allocated: " + resourceName);
        }

        // Finalize method
        @Override
        @SuppressWarnings("deprecation")
        protected void finalize() throws Throwable {
            System.out.println(">>> finalize() invoked for: " + resourceName + ". Resource cleaned up.");
        }
    }

    public static void main(String[] args) {
        // Create object
        Resource res = new Resource("Database Connection Pool");

        System.out.println("\nNullifying the object reference to make it eligible for GC...");
        // Make object eligible for GC
        res = null;

        System.out.println("Calling System.gc()...\n");
        // Request garbage collection
        System.gc();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }

        System.out.println("\nProgram execution finished.");
    }
}
