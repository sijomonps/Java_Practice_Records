// Certificate Course Evaluation

class CertificateCourseEvaluation extends StudentEvaluation {

    int practical;
    int viva;
    int total;

    public CertificateCourseEvaluation(String studentName, int rollNo,
                                       int practical, int viva) {

        super(studentName, rollNo);

        this.practical = practical;
        this.viva = viva;
    }

    @Override
    void calculateTotalMarks() {

        total = practical + viva;

        System.out.println("Total Marks : " + total);
    }

    @Override
    void displayGrade() {

        if (total >= 90)
            System.out.println("Grade : A");

        else if (total >= 75)
            System.out.println("Grade : B");

        else
            System.out.println("Grade : C");
    }
}