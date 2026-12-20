// Name: SARPONG DENTEH | Student ID: 22471728 | Question: 3
public class Payroll {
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
        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        if (employee instanceof CommissionEmployee commission) {
            return employee.getName() + " sold GHS "
                    + String.format(java.util.Locale.US, "%.2f", commission.getSalesTotal()) + ".";
        }
        return employee.getName() + " is on a fixed amount of GHS "
                + String.format(java.util.Locale.US, "%.2f", employee.calculatePay()) + ".";
    }
}
