package Q4;

public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary){
        this.name=name;
        this.baseSalary=baseSalary;
    }

    public double calculateBonus(){
        return baseSalary*0.05;
    }

    public void displayDetails(){
        System.out.println("Employee's Name: " + name);
        System.out.println("Employee's Base Salary: " + baseSalary);
        System.out.println("Employee's Calculated Bonus: $" + calculateBonus() + "\n" );
    }
}
