public class BinaryAddition {
    public static void add(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int c=0;
        int b1,b2,sum;
        String res="";
        while(i>=0||j>=0||c!=0)
        {
            b1=(i>=0)?a.charAt(i)-'0':0;
            b2=(j>=0)?b.charAt(j)-'0':0;
            sum=b1+b2+c;
            res=(sum%2)+res;
            c=sum/2;
            i--;
            j--;
        }
        System.out.println(res);

    }
 public static void main(String[] args) {
        String a = "1010";
        String b = "111000";
        add(a, b);
    }
    
}
