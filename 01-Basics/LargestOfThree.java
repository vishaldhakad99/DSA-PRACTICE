import java.util.Scanner;

// Find the largest of three numbers using nested if-else
public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number A: ");
        int a = sc.nextInt();
        System.out.print("Enter number B: ");
        int b = sc.nextInt();
        System.out.print("Enter number C: ");
        int c = sc.nextInt();

        if (a > b) {
            if (a > c) {
                System.out.println("A is the largest number");
            } else {
                System.out.println("C is the largest number");
            }
        } else {
            if (b > c) {
                System.out.println("B is the largest number");
            } else {
                System.out.println("C is the largest number");
            }
        }

        sc.close();
    }
}
