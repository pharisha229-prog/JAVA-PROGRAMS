
import java.util.Scanner;

class NumberConversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n >= 0) {
            System.out.println("Decimal: " + n);
            System.out.println("Binary: " + Integer.toBinaryString(n));
            System.out.println("Octal: " + Integer.toOctalString(n));
            System.out.println("Hexadecimal: " + Integer.toHexString(n));
        }
        else {
            System.out.println("Invalid Number");
        }

        sc.close();
    }
}
