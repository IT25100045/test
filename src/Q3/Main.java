package Q3;

public class Main {
    public static void main(String[] args) {
        System.out.println("---Medical Clinic System---\n");

        Patient p1 = new Patient("P-10001" , "Dasuni Sanketha");

        Doctor d1 = new Doctor("Silva");

        d1.displayConsultation();
        System.out.println();

        d1.assignPatient(p1);

        d1.displayConsultation();
    }
}
