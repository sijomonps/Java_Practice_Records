// New course added without modifying abstract class

class DiplomaCourseEvaluation extends StudentEvaluation {

    int theory;
    int project;
    int total;

    public DiplomaCourseEvaluation(String studentName, int rollNo,
                                   int theory, int project) {

        super(studentName, rollNo);

        this.theory = theory;
        this.project = project;
    }

    @Override
    void calculateTotalMarks() {

        total = theory + project;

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