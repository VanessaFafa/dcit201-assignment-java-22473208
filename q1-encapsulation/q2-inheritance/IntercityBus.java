// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 2 - Inheritance

public class IntercityBus extends Vehicle {

    private final String company;

    public IntercityBus(String registrationNumber, int capacity,
                        double baseFare, String company) {

        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}

class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    private final double baseFare;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public String getDetails() {
        return "Registration: " + registrationNumber
                + " | Capacity: " + capacity
                + " | Base Fare: " + baseFare;
    }
}