// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 3 - Polymorphism

public class CommissionEmployee extends Employee {

    private final double totalSales;
    private final double commissionRate;

    public CommissionEmployee(String name, String staffId,
                              double monthlySalary, double totalSales,
                              double commissionRate) {
        super(name, staffId, monthlySalary);
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return getMonthlySalary() + (totalSales * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission Employee";
    }
}
