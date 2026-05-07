package Q2;

public class Engine {
    private double capacity;
    private String fuelType;

    public Engine(double capacity, String fuelType){
        this.capacity=capacity;
        this.fuelType=fuelType;
    }

    public double getCapacity() {
        return capacity;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void displayEngineDetails(){
        System.out.println("Engine Capacity: " + capacity);
        System.out.println("Fuel Type: " + fuelType);
    }
}
