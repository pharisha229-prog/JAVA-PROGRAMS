import java.util.Scanner;
class NumberSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        while (true) {
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            if (n == 1) {
                break;
            }
            if (n < 0) {
                continue;
            }
            sum += n;
        }
        System.out.println("Sum = " + sum);
        sc.close();
    }
}
