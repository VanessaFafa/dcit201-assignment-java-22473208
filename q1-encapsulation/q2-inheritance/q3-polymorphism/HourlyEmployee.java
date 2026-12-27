// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 3 - Polymorphism

public class HourlyEmployee extends Employee {

    private final double hourlyRate;
    private final int hoursWorked;

    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, int hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        }

        double normalPay = hourlyRate * 160;
        double overtimePay = (hoursWorked - 160) * hourlyRate * 1.5;

        return normalPay + overtimePay;
    }

    public String getRole() {
        return "Hourly Employee";
    }
}
