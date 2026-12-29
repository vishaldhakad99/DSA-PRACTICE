// Non-parameterized method example
public class NonParameterizedMethod {
    void greet() {
        System.out.println("We are in greet method");
    }

    public static void main(String[] args) {
        System.out.println("We are in main method");
        NonParameterizedMethod obj = new NonParameterizedMethod();
        obj.greet();
        System.out.println("We are back in main method");
    }
}
