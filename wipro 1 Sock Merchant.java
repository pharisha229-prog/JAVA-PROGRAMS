
class SockMerchant {

    static int sockMerchant(int n, int[] ar) {

        int pairs = 0;
        boolean[] used = new boolean[n];

        for (int i = 0; i < n; i++) {

            if (used[i]) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {

                if (ar[i] == ar[j] && !used[j]) {

                    pairs++;
                    used[i] = true;
                    used[j] = true;
                    break;
                }
            }
        }

        return pairs;
    }

    public static void main(String[] args) {

        int n = 9;

        int[] ar = {
            10, 20, 20, 10, 10,
            30, 50, 10, 20
        };

        System.out.println(sockMerchant(n, ar));
    }
}
