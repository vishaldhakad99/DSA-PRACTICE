// Return a new array containing squares of all elements
public class SquareArrayElements {
    static int[] squareIt(int[] arr) {
        int[] square = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            square[i] = arr[i] * arr[i];
        }
        return square;
    }

    public static void main(String[] args) {
        int[] arr = {245, 23, 67, -34, 56, 78, 90};

        System.out.println("Before calling method:");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        int[] square = squareIt(arr);
        System.out.println();
        System.out.println("After squaring elements:");
        for (int i : square) {
            System.out.print(i + " ");
        }
    }
}
