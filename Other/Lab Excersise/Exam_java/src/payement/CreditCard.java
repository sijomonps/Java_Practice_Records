package payement;

public class CreditCard extends PayementMethod{

    @Override
    public void pay(double amount) {
        System.out.println("Credit Card Payement");
    }
}