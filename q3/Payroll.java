package q3;

public class Payroll {
    public static double totalPayroll(Employee[] staff){
        double total = 0;
        for(Employee employee : staff){
            total += employee.calculatePay();
        }
        return total;
    }
    
    public static double calculateBonus(Employee employee){
        return calculateBonus(employee, 10);
    }

    public static double calculateBonus(Employee employee, double bonusPercentage){
        return employee.calculatePay() * (bonusPercentage / 100);
    }

    public static String describe(Employee employee){
        if(employee instanceof HourlyEmployee h){
            return h.getName() + "worked " + h.getHoursWorked() + " hours at $" + h.getHourlyRate() + " per hour.";
        }
        if (employee instanceof CommissionEmployee c){
            return c.getName() + " sold $" + String.format("%.2f", c.getSalesTotal()) + ".";
        }
        if (employee instanceof Intern i){
            return i.getName() + " is an intern.";
        }
        return employee.getName() + " is on a fixed amount. ";
    }
}
