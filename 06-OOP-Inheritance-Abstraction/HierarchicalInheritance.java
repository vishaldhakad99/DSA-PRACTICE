// Hierarchical inheritance example
class HierParent {
    int a = 20;

    void m1() {
        System.out.println("I am parent class m1()");
    }
}

class Child1 extends HierParent {
    void m2() {
        System.out.println("I am child1 method");
    }
}

class Child2 extends HierParent {
    void m3() {
        System.out.println("I am child2 method");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {
        Child1 obj1 = new Child1();
        Child2 obj2 = new Child2();

        obj1.m1();
        obj1.m2();
        System.out.println(obj1.a);

        obj2.m3();
        System.out.println(obj2.a);
        obj2.m1();
    }
}
