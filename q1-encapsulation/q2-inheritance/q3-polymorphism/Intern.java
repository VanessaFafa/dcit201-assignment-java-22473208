// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 3 - Polymorphism

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @Override
    public double calculatePay() {
        return 1200.00;
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
