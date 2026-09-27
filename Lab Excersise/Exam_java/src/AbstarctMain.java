import payement.*;

public class AbstarctMain {
    public static void main(String[] args){
        PayementMethod p = new Upi();
        p.pay(1);
    }
}
