
class Patient {
    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    double calculateTreatmentCharge() {
        return 0;
    }

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: Rs. " + calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {
    double roomCharge;
    double treatmentCharge;
    int days;

    Inpatient(int id, String name, double roomCharge,
              double treatmentCharge, int days) {
        super(id, name);
        this.roomCharge = roomCharge;
        this.treatmentCharge = treatmentCharge;
        this.days = days;
    }

    @Override
    double calculateTreatmentCharge() {
        return (roomCharge * days) + treatmentCharge;
    }
}

class Outpatient extends Patient {
    double consultationFee;
    double medicineFee;

    Outpatient(int id, String name, double consultationFee,
               double medicineFee) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
    }

    @Override
    double calculateTreatmentCharge() {
        return consultationFee + medicineFee;
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {

        Inpatient inpatient =
            new Inpatient(101, "Arun", 2000, 5000, 3);

        Outpatient outpatient =
            new Outpatient(102, "Priya", 500, 1000);

        System.out.println("INPATIENT DETAILS");
        inpatient.displayDetails();

        System.out.println();

        System.out.println("OUTPATIENT DETAILS");
        outpatient.displayDetails();
    }
}
