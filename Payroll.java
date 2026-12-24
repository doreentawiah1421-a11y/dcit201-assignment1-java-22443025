import java.util.Locale;

public class Payroll {
    private Payroll() {
    }

    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourlyEmployee) {
            return employee.getName() + " worked "
                    + formatNumber(hourlyEmployee.getHoursWorked()) + " hours.";
        }
        if (employee instanceof CommissionEmployee commissionEmployee) {
            return employee.getName() + " sold GHS "
                    + formatNumber(commissionEmployee.getSalesTotal()) + ".";
        }
        return employee.getName() + " is on a fixed amount.";
    }

    private static String formatNumber(double value) {
        return String.format(Locale.US, "%.2f", value);
    }
}
