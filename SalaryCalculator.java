import java.util.Scanner;

public class SalaryCalculator{
    public static void main(String[] args){
        final double DA_RATE = 0.20;
        final double HRA_RATE = 0.10;

        //input
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Basic Salary: ");
        double BasicSalary = s.nextDouble();

        double da = BasicSalary * DA_RATE;
        double hra = BasicSalary * HRA_RATE;
        double gross = BasicSalary + da + hra;

        System.out.println("DA = " + Math.round(da));
        System.out.println("HRA = " + Math.round(hra));
        System.out.println("Gross Salary = " + Math.round(gross));


    }
}
