class Outer {

    static class Inner {

        void display() {
            System.out.println("This is Static Inner Class");
        }
    }
}

public class StaticInnerClass {
    public static void main(String[] args) {

        Outer.Inner obj = new Outer.Inner();

        obj.display();
    }
}