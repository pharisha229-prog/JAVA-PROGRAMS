
public class TypePromotionLab {

    static void printType(byte x) {
        System.out.println("Type: byte");
    }

    static void printType(int x) {
        System.out.println("Type: int");
    }

    static void printType(float x) {
        System.out.println("Type: float");
    }

    static void printType(double x) {
        System.out.println("Type: double");
    }

    public static void main(String[] args) {

        // 1. byte + byte
        byte a = 10, b = 20;
        System.out.println("1. Byte + Byte = " + (a + b));
        printType(a + b);

        // 2. char + int
        char ch = 'A';
        int num = 5;
        System.out.println("\n2. Char + Int = " + (ch + num));
        printType(ch + num);

        // 3. Compound Assignment
        int x = 3;
        x *= 2.5;
        System.out.println("\n3. Compound Assignment = " + x);
        printType(x);

        // 4. Integer Division
        int p = 5, q = 2;
        System.out.println("\n4. Integer Division = " + (p / q));
        printType(p / q);

        // Floating Point Division
        System.out.println("Floating Division = " + (5.0 / 2));
        printType(5.0 / 2);

        // 5. int to float precision loss
        int big = 16777217;
        float f = big;

        System.out.println("\n5. Original int = " + big);
        System.out.println("Converted float = " + f);
        printType(f);
    }
}
