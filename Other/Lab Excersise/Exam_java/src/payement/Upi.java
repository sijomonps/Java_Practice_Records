package payement;

public class Upi extends PayementMethod{

    @Override
    public void pay(double amount) {
        System.out.println("UPI Payement");
    }
}