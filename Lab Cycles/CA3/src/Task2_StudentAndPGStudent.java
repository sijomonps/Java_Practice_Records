// Date: 07-08-2026

class Student {
    protected int rollNo;
    protected String name;
    protected double marks;

    // Constructor
    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Display student details
    void displayStudent() {
        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Marks   : " + marks);
    }
}

class PGStudent extends Student {
    String specialization;
    int semester;

    // Constructor
    PGStudent(int rollNo, String name, double marks, String specialization, int semester) {
        super(rollNo, name, marks);
        this.specialization = specialization;
        this.semester = semester;
    }

    // Display PG student details
    void displayPGStudent() {
        System.out.println("\nPG Student Details");
        System.out.println("------------------");
        // Direct access to protected members
        System.out.println("Roll No        : " + rollNo);
        System.out.println("Name           : " + name);
        System.out.println("Marks          : " + marks);
        System.out.println("Specialization : " + specialization);
        System.out.println("Semester       : " + semester);
    }
}

public class Task2_StudentAndPGStudent {
    public static void main(String[] args) {
        // Create student object
        Student s = new Student(101, "Rahul", 85.5);
        s.displayStudent();

        // Create PG student object
        PGStudent pg = new PGStudent(102, "Sneha", 92.0, "Computer Science", 1);
        pg.displayPGStudent();
    }
}