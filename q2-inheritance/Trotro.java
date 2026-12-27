// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 2 - Inheritance

class Vehicle {

    protected String registrationNumber;
    protected int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public double calculateFare(double km) {
        return baseFare;
    }

    public String getDetails() {
        return "Registration: " + registrationNumber
                + " | Capacity: " + capacity
                + " | Base Fare: " + baseFare;
    }
}

public class Trotro extends Vehicle {

    private final String route;

    // Constructor
    public Trotro(String registrationNumber, int capacity,
                  double baseFare, String route) {

        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    // Calculate trotro fare
    @Override
    public double calculateFare(double km) {
        return baseFare + (0.80 * km);
    }

    // Display trotro details
    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
