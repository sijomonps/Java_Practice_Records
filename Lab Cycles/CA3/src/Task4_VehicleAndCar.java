// Date: 20-08-2026

class Vehicle {
    public String company;
    protected String model;
    String fuelType;

    // Constructor
    Vehicle(String company, String model, String fuelType) {
        this.company = company;
        this.model = model;
        this.fuelType = fuelType;
    }
}

class Car extends Vehicle {
    // Constructor
    Car(String company, String model, String fuelType) {
        super(company, model, fuelType);
    }

    // Display inherited members
    void displayCar() {
        System.out.println("Vehicle Information");
        System.out.println("-------------------");
        System.out.println("Company : " + company);
        System.out.println("Model : " + model);
        System.out.println("Fuel Type : " + fuelType);
    }
}

public class Task4_VehicleAndCar {
    // Method in main class to display accessible members
    static void displayAccessibleMembers(Car car) {
        System.out.println("Vehicle Information");
        System.out.println("-------------------");
        System.out.println("Company : " + car.company);
        System.out.println("Model : " + car.model);
        System.out.println("Fuel Type : " + car.fuelType);
        System.out.println("Car object created successfully.");
    }

    public static void main(String[] args) {
        // Create car object
        Car car = new Car("Toyota", "Innova", "Diesel");

        // Display details
        displayAccessibleMembers(car);
    }
}