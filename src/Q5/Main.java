package Q5;

abstract class Software{
    protected String softwareName;
    protected double basePrice;

    public Software(String softwareName,double basePrice ){
        this.softwareName=softwareName;
        this.basePrice=basePrice;
    }

    public abstract double calculateTotalCost();

    public void displayDetails(){
        System.out.println("Software : " + softwareName);
        System.out.println("Base Price : $" + basePrice);
    }
}

class OSLicense extends Software{
    private int numberOfUsers;

    public OSLicense(String softwareName, double basePrice, int numberOfUsers){
        super(softwareName, basePrice);
        this.numberOfUsers=numberOfUsers;
    }

    @Override
    public double calculateTotalCost(){
        return basePrice * numberOfUsers;
    }
}

class AppLicense extends Software{
    private boolean isCloudSubscription;

    public AppLicense(String softwareName, double basePrice, boolean isCloudSubscription){
        super(softwareName, basePrice);
        this.isCloudSubscription=isCloudSubscription;
    }

    @Override
    public double calculateTotalCost(){
        if(isCloudSubscription){
            return basePrice + 50.0;
        }else{
            return basePrice;
        }
    }
}


public class Main {
    public static void main(String[] args) {
        System.out.println("---IT Asset Management---");

        Software[] myLicenses = new Software[2];

        myLicenses[0] = new OSLicense("Windows 11 Pro" , 120.00, 5);

}
