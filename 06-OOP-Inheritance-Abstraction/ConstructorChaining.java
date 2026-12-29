// Default parent constructor is called automatically in inheritance
class CtorParent {
    CtorParent(int a) {
        System.out.println("Parent class parameterized constructor");
    }

    CtorParent() {
        System.out.println("Parent class parameterless constructor");
    }
}

public class ConstructorChaining extends CtorParent {
    public static void main(String[] args) {
        ConstructorChaining obj = new ConstructorChaining();
    }
}
