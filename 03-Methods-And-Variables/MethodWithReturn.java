// Method with return value
public class MethodWithReturn {
    int add() {
        int a = 10;
        int b = 20;
        int c = a + b;
        return c;
    }

    public static void main(String[] args) {
        System.out.println("We are in main method");
        MethodWithReturn obj = new MethodWithReturn();
        int result = obj.add();
        System.out.println(result);
    }
}
