
class Shift
{
    public static void main(String[] args)
    {
        int a = 10;
        int r = 2;

        int left = a << r;
        int right = a >> r;

        System.out.println("Left Shift = " + left);
        System.out.println("Right Shift = " + right);
    }
}
