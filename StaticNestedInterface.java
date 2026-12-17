class Outer {
    interface Inner {
        void display();
    }
}

class Demo implements Outer.Inner {
    public void display() {
        System.out.println("This is Static Nested Interface");
    }
}

public class StaticNestedInterface {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.display();
    }
}