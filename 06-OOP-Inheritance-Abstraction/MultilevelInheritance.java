// Multilevel inheritance example
class GrandParent {
    int a = 20;

    public void m1() {
        System.out.println("I am GrandParent class");
    }
}

class MultiParent extends GrandParent {
    public int b = 2;

    protected void m2() {
        System.out.println("I am Parent class");
    }
}

public class MultilevelInheritance extends MultiParent {
    public void m3() {
        System.out.println("I am Child class");
    }

    public static void main(String[] args) {
        MultilevelInheritance obj = new MultilevelInheritance();
        obj.m1();
        obj.m2();
        obj.m3();
        System.out.println(obj.a);
        System.out.println(obj.b);
    }
}
