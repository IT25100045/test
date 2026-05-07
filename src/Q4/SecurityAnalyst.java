package Q4;

public class SecurityAnalyst extends Employee {
    private boolean hasShiftAllowance;

    public SecurityAnalyst(String name, double baseSalary, boolean hasShiftAllowance){
        super(name, baseSalary);
        this.hasShiftAllowance=hasShiftAllowance;
    }

    @Override
    public double calculateBonus(){
        if(hasShiftAllowance){
            return baseSalary*0.1;
        }else{
            return baseSalary*0.07;
        }
    }



}
