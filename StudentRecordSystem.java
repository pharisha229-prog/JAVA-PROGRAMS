
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // Default values in exactly one place
    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // 1. Two parameters
    Student(int rollNo, String name) {
        this(rollNo, name, "General", 50000.0,
             rollNo + "@student.com");
    }

    // 2. Three parameters
    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0,
             rollNo + "@student.com");
    }

    // 3. Four parameters
    Student(int rollNo, String name, String course,
            double fees) {
        this(rollNo, name, course, fees,
             rollNo + "@student.com");
    }

    // 4. Five parameters
    Student(int rollNo, String name, String course,
            double fees, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Copy Constructor
    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    // Display method
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println("----------------------");
    }
}

public class StudentRecordSystem {

    public static void main(String[] args) {

        // Different constructors
        Student s1 = new Student(101, "Arun");

        Student s2 = new Student(102, "Bala", "Java");

        Student s3 = new Student(103, "Cathy",
                                 "Python", 60000);

        Student s4 = new Student(104, "David",
                                 "Cyber Security",
                                 70000, "david@gmail.com");

        Student s5 = new Student(105, "Emma");

        System.out.println("STUDENT RECORDS");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        // Copy constructor
        Student copy = new Student(s1);

        System.out.println("COPIED STUDENT");
        copy.display();

        // Change original student
        s1.name = "Arun Kumar";
        s1.fees = 80000;

        System.out.println("AFTER CHANGING ORIGINAL");

        System.out.println("Original Student:");
        s1.display();

        System.out.println("Copied Student:");
        copy.display();
    }
}
