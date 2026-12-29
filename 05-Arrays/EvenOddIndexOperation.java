// Multiply odd-index elements by 2 and add 10 to even-index elements
public class EvenOddIndexOperation {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                arr[i] = arr[i] + 10;
            } else {
                arr[i] = arr[i] * 2;
            }
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
