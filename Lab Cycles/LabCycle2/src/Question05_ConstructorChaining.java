package Other.LabCycle2.src;

/**
 * Question 5:
 * Write a Java program to demonstrate constructor chaining using this()
 * with multiple constructors in the same class.
 *
 * Concepts Demonstrated:
 * - Constructor Chaining with this()
 * - Multiple Overloaded Constructors
 * - Reusing initialization logic
 */
public class Question05_ConstructorChaining {

    // Student class demonstrating constructor chaining
    static class Student {
        int id;
        String name;
        String course;

        // 1. Default constructor - calls the 2-parameter constructor using this()
        public Student() {
            this(101, "Unknown Student");
            System.out.println("-> Inside Default Constructor Student()");
        }

        // 2. Two-parameter constructor - calls the 3-parameter constructor using this()
        public Student(int id, String name) {
            this(id, name, "MCA");
            System.out.println("-> Inside 2-Parameter Constructor Student(id, name)");
        }

        // 3. Three-parameter constructor - performs actual field assignment
        public Student(int id, String name, String course) {
            this.id = id;
            this.name = name;
            this.course = course;
            System.out.println("-> Inside 3-Parameter Constructor Student(id, name, course)");
        }

        // Method to display details
        public void display() {
            System.out.println("Student ID     : " + id);
            System.out.println("Student Name   : " + name);
            System.out.println("Student Course : " + course);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Question 5: Constructor Chaining using this() ===\n");

        System.out.println("1. Creating object with Default Constructor:");
        Student s1 = new Student();
        System.out.println("Resulting Details:");
        s1.display();

        System.out.println("\n2. Creating object with 2-Parameter Constructor:");
        Student s2 = new Student(102, "Aljo");
        System.out.println("Resulting Details:");
        s2.display();

        System.out.println("\n3. Creating object with 3-Parameter Constructor:");
        Student s3 = new Student(103, "Rahul", "B.Tech");
        System.out.println("Resulting Details:");
        s3.display();
    }
}
