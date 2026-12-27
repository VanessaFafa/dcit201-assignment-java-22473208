// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 3 - Polymorphism

public class Payroll {

    public static double calculateTotalPayroll(Employee[] employees) {
        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Default bonus of GHS 500
    public static double calculateBonus(Employee employee) {
        return 500.00;
    }

    // Bonus calculated as a percentage of the employee's pay
    public static double calculateBonus(Employee employee, double percentage) {
        return employee.calculatePay() * percentage / 100;
    }

    public static String getEmployeeDescription(Employee employee) {

        if (employee == null) {
            return "Unknown employee.";
        }

        if (employee instanceof HourlyEmployee hourly) {
            return hourly.getName() + " is an hourly employee.";
        }

        if (employee instanceof CommissionEmployee commission) {
            return commission.getName() + " is a commission employee.";
        }

        if (employee instanceof Intern intern) {
            return intern.getName() + " is an intern.";
        }

        return employee.getName() + " is an employee.";
    }
}
