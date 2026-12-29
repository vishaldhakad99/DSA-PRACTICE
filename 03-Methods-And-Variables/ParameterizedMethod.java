// Parameterized method example
public class ParameterizedMethod {
    void add(int a, int b) {
        int sum = a + b;
        System.out.println(sum);
    }

    public static void main(String[] args) {
        System.out.println("We are in main method");
        ParameterizedMethod obj = new ParameterizedMethod();
        obj.add(10, 30);
    }
}
