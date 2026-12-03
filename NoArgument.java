package CONSTRUCTOR;

import java.util.Scanner;

public class NoArgument {

    public void series() {
        Scanner sc = new Scanner(System.in);

        int x, n, power = 1;

        System.out.print("Enter x: ");
        x = sc.nextInt();

        System.out.print("Enter n: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            power = power * x;
            System.out.print(power + " ");
        }
    }

    public static void main(String[] args) {
        NoArgument obj = new NoArgument();
        obj.series();
    }
}