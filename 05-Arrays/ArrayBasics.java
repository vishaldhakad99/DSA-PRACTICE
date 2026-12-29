// Basic array creation and traversal
public class ArrayBasics {
    public static void main(String[] args) {
        int[] num = new int[5];

        for (int i = 0; i < num.length; i++) {
            num[i] = 10 + i;
        }

        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);
        }
    }
}
