/*
 * Name: David Addo
 * Student ID: 22471852
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee employee1 = new Employee("Ama Mensah", "ST001", 4000);

        Employee employee2 = new HourlyEmployee("Kojo Asare", "ST002", 20, 170);

        Employee employee3 = new CommissionEmployee("Akosua Boateng", "ST003", 2000, 50000, 0.05);

        Employee employee4 = new Intern("Yaw Osei", "ST004");

        Employee[] staff = {employee1, employee2, employee3, employee4};

        System.out.println("STAFF PAYROLL");
        System.out.println("----------------------------");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println();
        System.out.println("TOTAL PAYROLL: GHS " +
                String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println();
        System.out.println("BONUS CALCULATIONS");
        System.out.println("----------------------------");

        System.out.println("Default 10% bonus: GHS " +
                String.format("%.2f", Payroll.calculateBonus(employee3)));

        System.out.println("Custom 15% bonus: GHS " +
                String.format("%.2f", Payroll.calculateBonus(employee3, 15)));

        System.out.println();
        System.out.println("EMPLOYEE DESCRIPTIONS");
        System.out.println("----------------------------");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}