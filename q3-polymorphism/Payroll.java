/*
 * Name: David Addo
 * Student ID: 22471852
 * Question: 3 - Polymorphism
 */

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " +
                   hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {
            return commission.getName() + " made sales of GHS " +
                   String.format("%.2f", commission.getSalesTotal()) + ".";

        } else {
            return e.getName() + " receives a fixed amount.";
        }
    }
}