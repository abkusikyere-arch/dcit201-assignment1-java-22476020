package q3;

public class PayrollTest{
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("abena M.", "E001", 3000),
            new HourlyEmployee("Jane Smith", "E002", 20, 170),
            new CommissionEmployee("Bob Johnson", "E003", 0.1, 5000),
            new Intern("Alice Brown", "E004", 1200)
        };
        
        for(Employee employee : staff){
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
        }

        System.out.println("Total Payroll:GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (10%%):GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus (15%%):GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));
    }
}