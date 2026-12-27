// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 2 - Inheritance

public class VehicleTest {

    static class Vehicle {
        private final String registrationNumber;
        private final int passengerCapacity;
        private final double farePerKm;

        Vehicle(String registrationNumber, int passengerCapacity, double farePerKm) {
            this.registrationNumber = registrationNumber;
            this.passengerCapacity = passengerCapacity;
            this.farePerKm = farePerKm;
        }

        public String getDetails() {
            return "Registration Number: " + registrationNumber
                + " | Passenger Capacity: " + passengerCapacity
                + " | Fare per km: GHS " + String.format("%.2f", farePerKm);
        }

        public double calculateFare(double distanceInKm) {
            return farePerKm * distanceInKm;
        }
    }

    static class Trotro extends Vehicle {
        private final String route;

        Trotro(String registrationNumber, int passengerCapacity,
               double farePerKm, String route) {
            super(registrationNumber, passengerCapacity, farePerKm);
            this.route = route;
        }

        @Override
        public String getDetails() {
            return super.getDetails() + " | Route: " + route;
        }
    }

    public static void main(String[] args) {

        Vehicle[] vehicles = new Vehicle[5];

        vehicles[0] = new Vehicle("GR-1234-24", 15, 10.00);

        vehicles[1] = new Trotro(
            "GR-2345-24", 18, 8.00, "Madina - Legon"
        );

        vehicles[2] = new Vehicle(
            "GR-3456-24", 15, 15.00
        );

        vehicles[3] = new Vehicle(
            "GR-4567-24", 50, 30.00
        );

        vehicles[4] = new Vehicle(
            "GR-5678-24", 40, 50.00
        );

        System.out.println("===== VEHICLE INFORMATION =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println();
            System.out.println(vehicle.getDetails());

            System.out.printf(
                "Fare for 20 km: GHS %.2f%n",
                vehicle.calculateFare(20)
            );
        }

        System.out.println("\n===== END OF VEHICLE TEST =====");
    }
}