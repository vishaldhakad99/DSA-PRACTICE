// Find the largest and second largest element in an array
public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, -2, 8, 1, 4};
        int n = arr.length;
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }

        System.out.println("Largest element in the array: " + largest);
        System.out.println("Second largest element in the array: " + secondLargest);
    }
}
