// Calling parent parameterized constructor using super()
class SuperParent {
    int b = 20;

    SuperParent(int a) {
        System.out.println("Parent constructor");
    }
}

public class SuperConstructorDemo extends SuperParent {
    int x = 50;

    SuperConstructorDemo() {
        super(10);
    }

    public static void main(String[] args) {
        SuperConstructorDemo obj = new SuperConstructorDemo();
        System.out.println(obj.b);
    }
}
