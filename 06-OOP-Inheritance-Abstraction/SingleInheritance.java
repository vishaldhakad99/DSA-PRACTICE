// Single inheritance example
class SingleParent {
    public int a = 10;

    private void m1() {
        System.out.println("This is private method of parent class");
    }

    void m2() {
        System.out.println("This is default method of parent class");
    }

    protected double d = 20.5;
}

public class SingleInheritance extends SingleParent {
    public static void main(String[] args) {
        SingleInheritance obj = new SingleInheritance();
        System.out.println(obj.a);
        System.out.println(obj.d);
        obj.m2();
        // obj.m1(); // Not accessible because m1() is private in parent class
    }
}
