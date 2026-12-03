import java.util.Scanner;

public class Parameterized {

    public void series(int x, int n) {
        double sum = 1;

        for (int i = 1; i <= n; i++) {
            sum = sum + (1.0 / Math.pow(x, i));
        }

        System.out.println("Sum = " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Parameterized obj = new Parameterized();
        obj.series(x, n);
    }
}