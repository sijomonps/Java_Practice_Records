// PG Course Evaluation

class PGCourseEvaluation extends StudentEvaluation {

    int assignment;
    int exam;
    int total;

    public PGCourseEvaluation(String studentName, int rollNo, int assignment, int exam) {

        super(studentName, rollNo);

        this.assignment = assignment;
        this.exam = exam;
    }

    @Override
    void calculateTotalMarks() {

        total = assignment + exam;

        System.out.println("Total Marks : " + total);
    }

    @Override
    void displayGrade() {

        if (total >= 170)
            System.out.println("Grade : A");

        else if (total >= 140)
            System.out.println("Grade : B");

        else
            System.out.println("Grade : C");
    }
}