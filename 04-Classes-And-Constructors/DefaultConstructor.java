// Default (no-arg) constructor example
public class DefaultConstructor {
    DefaultConstructor() {
        System.out.println("Constructor called");
    }

    void show() {
        System.out.println("We are in show method");
    }

    public static void main(String[] args) {
        DefaultConstructor obj = new DefaultConstructor();
        obj.show();
    }
}
