// Abstract class
abstract class StudentEvaluation {

    // Common data
    String studentName;
    int rollNo;

    // Constructor
    public StudentEvaluation(String studentName, int rollNo) {
        this.studentName = studentName;
        this.rollNo = rollNo;
    }

    // Concrete method
    public void displayStudentDetails() {
        System.out.println("Student Name : " + studentName);
        System.out.println("Roll Number  : " + rollNo);
    }

    // Abstract methods
    abstract void calculateTotalMarks();

    abstract void displayGrade();
}