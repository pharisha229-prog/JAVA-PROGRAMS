public class OctalToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int oct = sc.nextInt();
        int decimal = 0;
        int power = 0;
        
        while (oct > 0) {
            int digit = oct % 10;
            decimal += digit * Math.pow(8, power);
            oct /= 10;
            power++;
        }
        
        System.out.println(decimal);
    }
}
