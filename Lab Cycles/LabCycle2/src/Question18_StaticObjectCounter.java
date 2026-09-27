// Date: 27-07-2026

package Other.LabCycle2.src;

public class Question18_StaticObjectCounter {

    // Student class with static counter
    static class Student {
        static int objectCount = 0;

        int studentId;
        String studentName;

        // Increment counter in constructor
        public Student(int id, String name) {
            this.studentId = id;
            this.studentName = name;
            objectCount++;
        }

        // Static method to get total count
        public static int getTotalStudents() {
            return objectCount;
        }

        public void display() {
            System.out.println("Student ID: " + studentId + ", Name: " + studentName);
        }
    }

    public static void main(String[] args) {
        System.out.println("Initial object count: " + Student.getTotalStudents());

        // Create objects
        System.out.println("\nCreating Student 1...");
        Student s1 = new Student(101, "Rahul");
        s1.display();
        System.out.println("Current Total Objects: " + Student.getTotalStudents());

        System.out.println("\nCreating Student 2...");
        Student s2 = new Student(102, "Sneha");
        s2.display();
        System.out.println("Current Total Objects: " + Student.getTotalStudents());

        System.out.println("\nCreating Student 3...");
        Student s3 = new Student(103, "Aljo");
        s3.display();
        System.out.println("Current Total Objects: " + Student.getTotalStudents());

        System.out.println("\nFinal Total Number of Student Objects Created = " + Student.getTotalStudents());
    }
}
