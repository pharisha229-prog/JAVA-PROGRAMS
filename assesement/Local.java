class Local{
    int a=10;
    static int b=20;
    public static void main(String[] args) {
        Local obj1=new Local();
        Local obj2=new Local();
        
        obj1.a=30;
        obj2.b=40;
        System.out.println("object 1:");
        System.out.println("instance variable:" + obj1.a);
        System.out.println("static variable:" + obj1.b);
        System.out.println("object 2:");
        System.out.println("instance variable:" + obj2.a);
        System.out.println("static variable:" + obj2.b);
    }
}
        

    
