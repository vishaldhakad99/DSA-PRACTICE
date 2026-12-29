// Find the largest element in an array
public class LargestElement {
    public static void main(String[] args) {
        int[] arr = {60, 20, 30, 70, 50, 34, 56};
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println("Largest element in the array: " + largest);
    }
}
