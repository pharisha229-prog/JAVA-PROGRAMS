
class ThirdSmallest
{
    public static void main(String[] args)
    {
        int a[] = {10, 20, 30, 40, 50};

        int first = 999;
        int second = 999;
        int third = 999;

        for(int i = 0; i < 5; i++)
        {
            if(a[i] < first)
            {
                third = second;
                second = first;
                first = a[i];
            }
            else if(a[i] < second)
            {
                third = second;
                second = a[i];
            }
            else if(a[i] < third)
            {
                third = a[i];
            }
        }

        System.out.println("Third Smallest = " + third);
    }
}
