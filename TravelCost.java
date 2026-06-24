import java.util.Scanner;

public class TravelCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Distance (km): ");
        double distance = sc.nextDouble();

        System.out.print("Enter Mileage (km/l): ");
        double mileage = sc.nextDouble();

        System.out.print("Enter Petrol Price: ");
        double petrolPrice = sc.nextDouble();

        double fuelNeeded = distance / mileage;
        double cost = fuelNeeded * petrolPrice;

        System.out.println("Fuel Needed = " + fuelNeeded + " litres");
        System.out.println("Cost = " + cost);
    }
}