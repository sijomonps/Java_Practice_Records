public class Main {

    public static void main(String[] args) {

        // Store objects using abstract class reference
        StudentEvaluation students[] = {

                new UGCourseEvaluation("Rahul",101,95,90),

                new UGCourseEvaluation("Anu",102,75,70),

                new PGCourseEvaluation("John",201,80,90),

                new CertificateCourseEvaluation("Meera",301,45,48),

                new DiplomaCourseEvaluation("Arun",401,82,90)
        };

        // Loop through all students
        for(StudentEvaluation s : students){

            System.out.println("----------------------------");

            s.displayStudentDetails();

            s.calculateTotalMarks();

            s.displayGrade();

            System.out.println();
        }

    }

}