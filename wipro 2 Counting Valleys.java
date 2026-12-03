
class CountingValleys {

    public static void main(String[] args) {

        int n = 8;
        String path = "UDDDUDUU";

        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            if (path.charAt(i) == 'U') {
                level++;
            }
            else {
                level--;
            }

            if (level == 0 && path.charAt(i) == 'U') {
                valleys++;
            }
        }

        System.out.println("Number of Valleys: " + valleys);
    }
}
