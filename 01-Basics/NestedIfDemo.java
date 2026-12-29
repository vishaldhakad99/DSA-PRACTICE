// Nested if statement example
// Since a is 100 (not 10), nothing is printed
public class NestedIfDemo {
    public static void main(String[] args) {
        int a = 100;
        int b = 20;

        if (a == 10) {
            System.out.println("statement 1");
            System.out.println("statement 2");
            if (b == 20) {
                System.out.println("statement 3");
                System.out.println("statement 4");
            }
        }
    }
}
