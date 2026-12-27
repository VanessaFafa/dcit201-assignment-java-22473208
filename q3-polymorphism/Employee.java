// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 3 - Polymorphism

public abstract class Employee {

    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public abstract double calculatePay();

    public abstract String getRole();

    @Override
    public String toString() {
        return "Name: " + name
                + " | Staff ID: " + staffId
                + " | Role: " + getRole()
                + " | Pay: GHS " + calculatePay();
    }
}
