import java.util.Scanner;

public class DistanceConverter {
    public void main(String[] args){
        //input
        Scanner s = new Scanner(System.in);
        System.out.print("Enter distance in km: ");
        double kilometer = s.nextDouble();

        double meter = kilometer * 1000;
        double centimeter = meter * 100;

        //output
        System.out.println("Meters = "+ meter);
        System.out.println("Centimeter = "+ centimeter);



    }
}
