// Name: SARPONG DENTEH | Student ID: 22471728 | Question: 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 3000.0),
            new HourlyEmployee("Kojo Asante", "ST002", 20.0, 170.0),
            new CommissionEmployee("Abena Owusu", "ST003", 2000.0, 10000.0, 0.05),
            new Intern("Yaw Boateng", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
