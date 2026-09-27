import java.util.Scanner;

public class CA1QuestionPaper2 {
    public static void main(String[] args){
        System.out.print("Enter a Number: ");
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        String numbers = "";
        int evenSum = 0;
        int oddCount = 0;
        int largMult = 0;
        for (int i = 1; i <= n; i++){
            numbers += i + " ";

            if (i % 2 == 0){
                evenSum += i;
            }else{
                oddCount++;
            }
            if (i % 5 == 0 && i > largMult){
                largMult = i;
            }
        }
        System.out.println(numbers);
        System.out.println(evenSum);
        System.out.println(oddCount);
        System.out.println(largMult);
    }
}
