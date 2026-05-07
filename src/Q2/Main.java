package Q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("---Car Management System---");

        System.out.print("Enter car model (e.g - Toyota, Honda ...): ");
        String model = scanner.nextLine();

        System.out.print("Enter fuel type (e.g - Petrol, Hybrid ...): ");
        String fuelType = scanner.nextLine();

        System.out.print("Enter Engine Capacity in Liters (e.g., 1.8, 3.0): ");
        double capacity = scanner.nextDouble();

        Car myCar = new Car(model, capacity, fuelType);

        myCar.displayCarDetails();
        myCar.displayPerformanceStatus();

        scanner.close();
    }
}
