
class Main
{
    public int a;

    void print()
    {
        System.out.println(a);
    }
}

class Example
{
    public static void main(String[] args)
    {
        Main obj = new Main();
        obj.a = 10;
        obj.print();
    }
}
