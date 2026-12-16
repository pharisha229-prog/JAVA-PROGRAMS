
class Employee {
    int id;
    String name;
    double salary;

    Employee() {
        id = 0;
        name = "Not Given";
        salary = 0;
    }

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }
}

class Manager extends Employee {
    double bonus;
    int teamSize;

    Manager() {
        bonus = 0;
        teamSize = 0;
    }

    Manager(int i, String n, double s, double b, int t) {
        super(i, n, s);
        bonus = b;
        teamSize = t;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus + "%");
        System.out.println("Team Size: " + teamSize);

        double total = salary + (salary * bonus / 100);

        System.out.println("Total Salary: " + total);
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        Manager m1 = new Manager(101, "Arun", 30000, 10, 5);
        Manager m2 = new Manager();

        System.out.println("Manager 1 Details");
        m1.display();

        System.out.println("\nManager 2 Details");
        m2.display();
    }
}
