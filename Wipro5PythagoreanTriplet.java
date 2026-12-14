public class Wipro5PythagoreanTriplet {
    public static void main(String[] args){
    int limit=20;
    for(int m=2;m*m<=limit;m++)
        {
            for(int n=1;n<m;n++)
                {
                 int a=m*m-n*n;
                 int b=2*m*n;
                 int c=m*m+n*n;
                 if (a*a+b*b==c*c) {
                    for(int k = 1; k*c <= limit; k++) {

                        System.out.println(
                            (a*k) + " " + (b*k) + " " + (c*k)
                        );

                     
                 }

                } 
    
}
        }
    }
}
