// Find sum of digits of a 3-digit number
public class SumOfDigits {
    public static void main(String[] args) {
        int n = 369;

        int hundreds = n / 100;
        int tens = (n / 10) % 10;
        int ones = n % 10;

        int sum = hundreds + tens + ones;
        System.out.println("Sum of digits = " + sum);
    }
}
