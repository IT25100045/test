package Q3;

public class Doctor {
    private String doctorName;
    private Patient currentPatient;

    public Doctor(String doctorName){
        this.doctorName=doctorName;
    }

    public void assignPatient(Patient p){
        this.currentPatient=p;
    }

    public void displayConsultation(){
        System.out.println("Dr. " + doctorName + "'s Consultation Room:");

        if(currentPatient!=null){
            System.out.println("Status: Consulting");
            currentPatient.displayPatientDetails();
        }else{
            System.out.println("Status: Available (No patient assigned) ");
        }
    }

}
