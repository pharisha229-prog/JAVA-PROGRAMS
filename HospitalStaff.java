import java.util.*;

class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + (fee * patients);
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + 2000;
        else
            return salary;
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward: " + wardNumber);
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + (certifications * 1000);
    }

    void display() {
        super.display();
        System.out.println("Lab: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}

public class HospitalStaff {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(101, "Arun", 30000,
                "Cardiology", 500, 10));

        staffList.add(new Nurse(102, "Priya", 20000,
                "Night", 5));

        staffList.add(new Technician(103, "Kumar", 25000,
                "Blood Lab", 2));

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staffList) {
            s.display();
            System.out.println("Total Pay: " + s.calculatePay());
            System.out.println("-------------------");
        }
    }
}
