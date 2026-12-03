
class BitTricks {

    // Swap using XOR
    static void swap() {
        int a = 10, b = 20;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap: " + a + " " + b);
    }

    // Check power of 2
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // Count set bits
    static int countSetBits(int n) {
        int count = 0;

        while (n > 0) {
            count = count + (n & 1);
            n = n >> 1;
        }

        return count;
    }

    // Check odd or even
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    // Multiply by 8
    static int multiplyBy8(int n) {
        return n << 3;
    }

    // Divide by 4
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap();

        int n = 8;

        System.out.println("Power of 2: " + isPowerOfTwo(n));
        System.out.println("Set Bits: " + countSetBits(n));
        System.out.println("Is Odd: " + isOdd(n));

        System.out.println("Multiply by 8: " + multiplyBy8(5));
        System.out.println("Divide by 4: " + divideBy4(20));

        int x = -8;

        System.out.println("Signed Shift: " + (x >> 1));
        System.out.println("Unsigned Shift: " + (x >>> 1));
    }
}
