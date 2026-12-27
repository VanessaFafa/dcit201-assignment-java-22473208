// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 2 - Inheritance

class Vehicle {

    private final String registrationNumber;
    private final int capacity;
    private final double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public double calculateFare(double km) {
        return baseFare * km;
    }

    public String getDetails() {
        return "Registration: " + registrationNumber
                + " | Capacity: " + capacity
                + " | Base Fare: " + baseFare;
    }
}

public class Taxi extends Vehicle {

    private final boolean airConditioned;

    // Constructor
    public Taxi(String registrationNumber, double baseFare,
                boolean airConditioned) {

        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    // Calculate taxi fare
    @Override
    public double calculateFare(double km) {

        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare * 1.20;
        }

        return fare;
    }

    // Display taxi details
    @Override
    public String getDetails() {

        String acStatus = airConditioned ? "Yes" : "No";

        return super.getDetails() + " | A/C: " + acStatus;
    }
}
