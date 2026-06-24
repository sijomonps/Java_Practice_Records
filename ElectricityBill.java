import java.util.Scanner;

public class ElectricityBill{
    public static void main(String[] args){

        //const
        final double RATE_PER_UNIT = 7.5;

        //Scanner
        Scanner s = new Scanner(System.in);

        System.out.print("Enter Units Consumed: ");
        int units = s.nextInt();

        double billAmount = units * RATE_PER_UNIT;
        System.out.println("Electricity Bil "+ billAmount);

    }
}