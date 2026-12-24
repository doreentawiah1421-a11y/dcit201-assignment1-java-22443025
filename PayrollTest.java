import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP-101", 6000.00),
            new HourlyEmployee("Kojo Asante", "EMP-102", 25.00, 175),
            new CommissionEmployee("Esi Boateng", "EMP-103",
                    3000.00, 20000.00, 0.05),
            new Intern("Yaw Owusu", "EMP-104")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf(Locale.US, "Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Default bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf(Locale.US, "5%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 5.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
