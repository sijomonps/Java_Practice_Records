import java.util.Scanner;

public class MarkCalculator{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the mark1: ");
        int mark1 = s.nextInt();

        System.out.print("Enter the mark2: ");
        int mark2 = s.nextInt();

        System.out.print("Enter the mark3: ");
        int mark3 = s.nextInt();

        int total = mark1 + mark2 + mark3;
        double average = total / 3;
        System.out.println(average);
    }
}