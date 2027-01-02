import java.util.HashSet;

// Remove duplicate elements from an array using HashSet
public class RemoveDuplicatesHashSet {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 10, 40, 20, 50};
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println(set);
    }
}
