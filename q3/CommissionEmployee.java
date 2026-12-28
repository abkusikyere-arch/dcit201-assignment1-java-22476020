package q3;

public class CommissionEmployee extends Employee{
    private double commissionRate;
    private double salesTotal;

    public CommissionEmployee(String name, String id, double commissionRate, double salesTotal){
        super(name, id, 0);
        this.commissionRate = commissionRate;
        this.salesTotal = salesTotal;
    }

    public double getCommissionRate(){
        return commissionRate;
    }

    public double getSalesTotal(){
        return salesTotal;
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + commissionRate * salesTotal;
    }

    @Override
    public String getRole(){
        return "Commission";
    }
}