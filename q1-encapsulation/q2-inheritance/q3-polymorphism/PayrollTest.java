// Name: Vanessa Yaa Fafa Awudi-Siaw
// Student ID: 22473208
// Question: 3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] employees = {
            new HourlyEmployee("Ama Mensah", "EMP001", 20.00, 180),
            new CommissionEmployee("Kofi Mensah", "EMP002", 2000.00, 10000.00, 0.10),
            new Intern("Abena Owusu", "EMP003")
        };

        System.out.println("===== STAFF PAYROLL SYSTEM =====");

        for (Employee employee : employees) {
            System.out.println(employee);
            System.out.println(Payroll.getEmployeeDescription(employee));
            System.out.printf("Default Bonus: GHS %.2f%n",
                    Payroll.calculateBonus(employee));
            System.out.printf("10%% Bonus: GHS %.2f%n",
                    Payroll.calculateBonus(employee, 10));
            System.out.println();
        }

        double total = Payroll.calculateTotalPayroll(employees);

        System.out.printf("Total Payroll: GHS %.2f%n", total);

        System.out.println("===== END OF PAYROLL TEST =====");
    }
}
