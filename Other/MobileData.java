import java.util.Scanner;


public class MobileData {
    public static double calculation(double DATA_LIMIT, double usedData){
        return DATA_LIMIT - usedData;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double DATA_LIMIT = 30.0;

        System.out.print("Enter Data Used (GB): ");
        double usedData = sc.nextDouble();

        double remaining = calculation(DATA_LIMIT, usedData);

        System.out.println("Used: " + usedData + " GB");
        System.out.println("Remaining: " + remaining + " GB");
    }
}
