package Q3;

public class Patient {
    String patientId;
    String name;

    public Patient(String patientId, String name){
        this.patientId=patientId;
        this.name=name;
    }

    public void displayPatientDetails(){
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}
