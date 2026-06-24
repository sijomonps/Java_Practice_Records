import java.util.Scanner;

class GroceryBill {
    private double item1;
    private double item2;
    private double item3;

    public void setItem1(double item1) {
        this.item1 = item1;
    }

    public void setItem2(double item2) {
        this.item2 = item2;
    }

    public void setItem3(double item3) {
        this.item3 = item3;
    }

    public double getItem1() {
        return item1;
    }

    public double getItem2() {
        return item2;
    }

    public double getItem3() {
        return item3;
    }
}

public class GroceryShopBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double DISCOUNT = 0.10;

        GroceryBill bill = new GroceryBill();

        System.out.print("Enter Price of Item 1: ");
        bill.setItem1(sc.nextDouble());

        System.out.print("Enter Price of Item 2: ");
        bill.setItem2(sc.nextDouble());

        System.out.print("Enter Price of Item 3: ");
        bill.setItem3(sc.nextDouble());

        double total = bill.getItem1() + bill.getItem2() + bill.getItem3();
        double discountAmount = total * DISCOUNT;
        double finalAmount = total - discountAmount;

        System.out.println("Total = " + total);
        System.out.println("Discount = " + discountAmount);
        System.out.println("Final Amount = " + finalAmount);
    }
}