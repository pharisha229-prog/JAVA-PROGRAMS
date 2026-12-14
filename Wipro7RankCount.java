import java.util.Scanner;



public class Wipro7RankCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int minRank = 10001;
        int count = 0;

        for (int i = 0; i < n; i++) {

            int rank = sc.nextInt();

            if (rank < minRank) {
                count++;
                minRank = rank;
            }
        }

        System.out.println(count - 1);
    }
}
