package Q4;

public class Manager extends Employee {
    private int teamSize;

    public Manager(String name, double baseSalary,int teamSize ){
        super(name, baseSalary);
        this.teamSize=teamSize;
    }

    @Override
    public double calculateBonus(){
        double percentageBonus = baseSalary * 0.15;
        double teamBonus = teamSize * 50.0;
        return percentageBonus + teamBonus;
    }
}
