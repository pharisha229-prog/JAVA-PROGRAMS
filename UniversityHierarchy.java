class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location, String university, int departments) {
        super(name, location);
        this.university = university;
        this.departments = departments;
        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned");
        super.cleanup();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location, String university,
                int departments, String deptName, String hod) {

        super(name, location, university, departments);
        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Created");
    }

    void cleanup() {
        System.out.println("Department Cleaned");
        super.cleanup();
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {

        Department d = new Department(
            "ABC Institution",
            "Chennai",
            "Anna University",
            5,
            "Computer Science",
            "Dr. Kumar"
        );

        System.out.println("\nDepartment: " + d.deptName);
        System.out.println("HOD: " + d.hod);

        // Java does not have destructors.
        // Cleanup is called manually in reverse build order.
        // Child cleanup happens first because it may depend on parent resources.
        d.cleanup();
    }
}