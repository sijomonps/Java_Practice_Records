// UG Course Evaluation

class UGCourseEvaluation extends StudentEvaluation {

    int mark1;
    int mark2;
    int total;

    public UGCourseEvaluation(String studentName, int rollNo, int mark1, int mark2) {

        super(studentName, rollNo);

        this.mark1 = mark1;
        this.mark2 = mark2;
    }

    // Calculate total marks
    @Override
    void calculateTotalMarks() {

        total = mark1 + mark2;

        System.out.println("Total Marks : " + total);
    }

    // Display grade
    @Override
    void displayGrade() {

        if (total >= 180)
            System.out.println("Grade : A");

        else if (total >= 150)
            System.out.println("Grade : B");

        else
            System.out.println("Grade : C");
    }
}