package Q2;

public class Car {
    private String model;
    private Engine engine;

    public Car(String model, double engineCapacity, String fuelType){
        this.model=model;
        this.engine=new Engine(engineCapacity,fuelType);
    }

    public void displayCarDetails(){
        System.out.println("\n---Car Details---");
        System.out.println("Car Model: " + model);
        engine.displayEngineDetails();
    }

    public void displayPerformanceStatus(){
        if(engine.getCapacity()>2.0){
            System.out.println("Performance Status: This is a High-Performance vehicle. ");
        }else{
            System.out.println("Performance Status: This is a Standard-Performance vehicle.");
        }
    }
}
