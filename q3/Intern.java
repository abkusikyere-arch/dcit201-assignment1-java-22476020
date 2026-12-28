package q3;

public class Intern extends Employee{
    public Intern(String name, String id, double monthlySalary){
        super(name, id, 1200);
    }

    @Override
    public String getRole(){
        return "Intern";
    }
    
}
