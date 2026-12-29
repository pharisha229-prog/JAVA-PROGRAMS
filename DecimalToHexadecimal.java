import java.util.Scanner;
public class DecimalToHexadecimal {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String hex="";
        while(n>0){
            int r=n%16;
            if(r<10){
                hex=r+hex;
            }
            else{
                hex=(char)(r-10+'A')+hex;
            
            }
             n = n / 16;
        }
        System.out.println(hex);
    }
    
}
