// Default and static methods in an interface
interface Calculator {
    default void m1() {
        System.out.println("calculation");
    }

    static void m2() {
        System.out.println("This is interface static method");
    }
}

public class InterfaceDefaultStatic {
    public static void main(String[] args) {
        Calculator.m2();
    }
}
