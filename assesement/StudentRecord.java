import java.util.Scanner;
class StudentRecord {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Register Number: ");
        int regNo = sc.nextInt();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();
        System.out.println("\nSTUDENT RECORD");
        System.out.printf("Register Number: %d%n", regNo);
        System.out.printf("Age: %d%n", age);
        System.out.printf("CGPA: %.2f%n", cgpa);
        sc.close();
    }
}

