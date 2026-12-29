// Find the smallest element in an array
public class SmallestElement {
    public static void main(String[] args) {
        int[] arr = {60, 20, 30, 70, 50, 34, 1, 56};
        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println("Smallest element in the array: " + smallest);
    }
}
