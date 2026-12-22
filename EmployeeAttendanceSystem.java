
class Employee {
    final String attendancePolicyCode;
    String name;
    int totalDays;
    int absentDays;
    double dailySalary;

    Employee(String attendancePolicyCode, String name,
             int totalDays, int absentDays, double dailySalary) {
        this.attendancePolicyCode = attendancePolicyCode;
        this.name = name;
        this.totalDays = totalDays;
        this.absentDays = absentDays;
        this.dailySalary = dailySalary;
    }

    void recordAttendance() {
        System.out.println("Attendance recorded for " + name);
    }

    double calculateDeduction() {
        return 0;
    }

    void generateReport() {
        System.out.println("Employee Name: " + name);
        System.out.println("Attendance Policy Code: " + attendancePolicyCode);
        System.out.println("Total Working Days: " + totalDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: Rs. " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String code, String name, int totalDays,
                      int absentDays, double dailySalary) {
        super(code, name, totalDays, absentDays, dailySalary);
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String code, String name, int totalDays,
                     int absentDays, double dailySalary) {
        super(code, name, totalDays, absentDays, dailySalary);
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary * 1.5;
    }
}

public class EmployeeAttendanceSystem {
    public static void main(String[] args) {

        PermanentEmployee permanent =
            new PermanentEmployee("POL101", "Arun", 30, 2, 1000);

        ContractEmployee contract =
            new ContractEmployee("POL102", "Priya", 30, 2, 800);

        System.out.println("PERMANENT EMPLOYEE REPORT");
        permanent.recordAttendance();
        permanent.generateReport();

        System.out.println();

        System.out.println("CONTRACT EMPLOYEE REPORT");
        contract.recordAttendance();
        contract.generateReport();
    }
}
