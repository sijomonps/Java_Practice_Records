class Vehicle{
    private int regNo;
    private int dailyRate;

    Vehicle(int regNo, int dailyRate){
        this.regNo = regNo;
        this.dailyRate = dailyRate;
    }

    public int computerRent(int days){
        return dailyRate * days;
    }
}

class Car extends Vehicle{
    private int numDoors;

    Car(int regNo, int dailyRate, int numDoors){
        super(regNo, dailyRate);
        this.numDoors = numDoors;
    }

    @Override
    public int computerRent(int days) {
        return super.computerRent(days) + 200;
    }
}


public class one {
    public static void main(String[] args){
        Vehicle v;
        v = new Car(100, 200, 5);
        System.out.println(v.computerRent(2));

        v = new Vehicle(100,200);
        System.out.println(v.computerRent(2));
    }
}