package q3;

public class Employee{
    private String name;
    private String id;
    private double monthlySalary;

    public Employee(String name, String id, double monthlySalary){
        this.name = name;
        this.id = id;
        this.monthlySalary = monthlySalary;
    }

    public String getName(){
        return name;
    }

    public String getId(){
        return id;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString(){
        return String.format("%s|%s|%s| GHS %.2f", name, id,  getRole(), calculatePay());
    }
}