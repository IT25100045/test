package Q4;

public class Main {
    public static void main(String[] args) {
        System.out.println("---Annual Bonus System---");

        Employee employee = new Employee("Dasuni Sanketha(Standard HR)" , 50000.0);

        SecurityAnalyst securityAnalyst = new SecurityAnalyst("Ravishi Silva(Night Shift SOC)", 45000.00, true);

        Manager manager = new Manager("Heshini(Security Director)", 800000, 5);

        employee.displayDetails();
        securityAnalyst.displayDetails();
        manager.displayDetails();
    }
}
