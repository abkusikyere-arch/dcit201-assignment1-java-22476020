package q3;

public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String id, double hourlyRate, double hoursWorked){
        super(name, id, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate(){
        return hourlyRate;
    }

    public double getHoursWorked(){
        return hoursWorked;
    }

    @Override
    public double calculatePay(){
        if(hoursWorked <= 160){
            return hourlyRate * hoursWorked;
        }
        double overtime = hoursWorked - 160;
        return hourlyRate * 160 + overtime * hourlyRate * 1.5;
    }

    @Override
    public String getRole(){
        return "Hourly";
    }
}