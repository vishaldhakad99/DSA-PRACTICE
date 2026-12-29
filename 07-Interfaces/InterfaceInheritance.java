// One interface extending another interface
interface A {
    void m1();
}

interface B extends A {
    void m2();
}

public class InterfaceInheritance implements B {
    @Override
    public void m1() {
        System.out.println("m1 from interface A");
    }

    @Override
    public void m2() {
        System.out.println("m2 from interface B");
    }

    public static void main(String[] args) {
        InterfaceInheritance obj = new InterfaceInheritance();
        obj.m1();
        obj.m2();
    }
}
