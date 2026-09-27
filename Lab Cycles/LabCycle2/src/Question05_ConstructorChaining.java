// Date: 08-07-2026

package Other.LabCycle2.src;

public class Question05_ConstructorChaining {

    // Student class
    static class Student {
        int id;
        String name;
        String course;

        // Default constructor calling 2-parameter constructor
        public Student() {
            this(101, "Unknown Student");
            System.out.println("-> Inside Default Constructor Student()");
        }

        // 2-parameter constructor calling 3-parameter constructor
        public Student(int id, String name) {
            this(id, name, "MCA");
            System.out.println("-> Inside 2-Parameter Constructor Student(id, name)");
        }

        // 3-parameter constructor
        public Student(int id, String name, String course) {
            this.id = id;
            this.name = name;
            this.course = course;
            System.out.println("-> Inside 3-Parameter Constructor Student(id, name, course)");
        }

        // Display details
        public void display() {
            System.out.println("Student ID     : " + id);
            System.out.println("Student Name   : " + name);
            System.out.println("Student Course : " + course);
        }
    }

    public static void main(String[] args) {
        // Create object with default constructor
        System.out.println("1. Creating object with Default Constructor:");
        Student s1 = new Student();
        System.out.println("Resulting Details:");
        s1.display();

        // Create object with 2-parameter constructor
        System.out.println("\n2. Creating object with 2-Parameter Constructor:");
        Student s2 = new Student(102, "Aljo");
        System.out.println("Resulting Details:");
        s2.display();

        // Create object with 3-parameter constructor
        System.out.println("\n3. Creating object with 3-Parameter Constructor:");
        Student s3 = new Student(103, "Rahul", "B.Tech");
        System.out.println("Resulting Details:");
        s3.display();
    }
}
